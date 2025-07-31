import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IFieldTemplate, NewFieldTemplate } from '../field-template.model';

export type PartialUpdateFieldTemplate = Partial<IFieldTemplate> & Pick<IFieldTemplate, 'id'>;

export type EntityResponseType = HttpResponse<IFieldTemplate>;
export type EntityArrayResponseType = HttpResponse<IFieldTemplate[]>;

@Injectable({ providedIn: 'root' })
export class FieldTemplateService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/field-templates');

  create(fieldTemplate: NewFieldTemplate): Observable<EntityResponseType> {
    return this.http.post<IFieldTemplate>(this.resourceUrl, fieldTemplate, { observe: 'response' });
  }

  update(fieldTemplate: IFieldTemplate): Observable<EntityResponseType> {
    return this.http.put<IFieldTemplate>(`${this.resourceUrl}/${this.getFieldTemplateIdentifier(fieldTemplate)}`, fieldTemplate, {
      observe: 'response',
    });
  }

  partialUpdate(fieldTemplate: PartialUpdateFieldTemplate): Observable<EntityResponseType> {
    return this.http.patch<IFieldTemplate>(`${this.resourceUrl}/${this.getFieldTemplateIdentifier(fieldTemplate)}`, fieldTemplate, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IFieldTemplate>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IFieldTemplate[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getFieldTemplateIdentifier(fieldTemplate: Pick<IFieldTemplate, 'id'>): number {
    return fieldTemplate.id;
  }

  compareFieldTemplate(o1: Pick<IFieldTemplate, 'id'> | null, o2: Pick<IFieldTemplate, 'id'> | null): boolean {
    return o1 && o2 ? this.getFieldTemplateIdentifier(o1) === this.getFieldTemplateIdentifier(o2) : o1 === o2;
  }

  addFieldTemplateToCollectionIfMissing<Type extends Pick<IFieldTemplate, 'id'>>(
    fieldTemplateCollection: Type[],
    ...fieldTemplatesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const fieldTemplates: Type[] = fieldTemplatesToCheck.filter(isPresent);
    if (fieldTemplates.length > 0) {
      const fieldTemplateCollectionIdentifiers = fieldTemplateCollection.map(fieldTemplateItem =>
        this.getFieldTemplateIdentifier(fieldTemplateItem),
      );
      const fieldTemplatesToAdd = fieldTemplates.filter(fieldTemplateItem => {
        const fieldTemplateIdentifier = this.getFieldTemplateIdentifier(fieldTemplateItem);
        if (fieldTemplateCollectionIdentifiers.includes(fieldTemplateIdentifier)) {
          return false;
        }
        fieldTemplateCollectionIdentifiers.push(fieldTemplateIdentifier);
        return true;
      });
      return [...fieldTemplatesToAdd, ...fieldTemplateCollection];
    }
    return fieldTemplateCollection;
  }
}
