import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IClaimTemplate, NewClaimTemplate } from '../claim-template.model';

export type PartialUpdateClaimTemplate = Partial<IClaimTemplate> & Pick<IClaimTemplate, 'id'>;

export type EntityResponseType = HttpResponse<IClaimTemplate>;
export type EntityArrayResponseType = HttpResponse<IClaimTemplate[]>;

@Injectable({ providedIn: 'root' })
export class ClaimTemplateService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/claim-templates');

  create(claimTemplate: NewClaimTemplate): Observable<EntityResponseType> {
    return this.http.post<IClaimTemplate>(this.resourceUrl, claimTemplate, { observe: 'response' });
  }

  update(claimTemplate: IClaimTemplate): Observable<EntityResponseType> {
    return this.http.put<IClaimTemplate>(`${this.resourceUrl}/${this.getClaimTemplateIdentifier(claimTemplate)}`, claimTemplate, {
      observe: 'response',
    });
  }

  partialUpdate(claimTemplate: PartialUpdateClaimTemplate): Observable<EntityResponseType> {
    return this.http.patch<IClaimTemplate>(`${this.resourceUrl}/${this.getClaimTemplateIdentifier(claimTemplate)}`, claimTemplate, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IClaimTemplate>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IClaimTemplate[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getClaimTemplateIdentifier(claimTemplate: Pick<IClaimTemplate, 'id'>): number {
    return claimTemplate.id;
  }

  compareClaimTemplate(o1: Pick<IClaimTemplate, 'id'> | null, o2: Pick<IClaimTemplate, 'id'> | null): boolean {
    return o1 && o2 ? this.getClaimTemplateIdentifier(o1) === this.getClaimTemplateIdentifier(o2) : o1 === o2;
  }

  addClaimTemplateToCollectionIfMissing<Type extends Pick<IClaimTemplate, 'id'>>(
    claimTemplateCollection: Type[],
    ...claimTemplatesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const claimTemplates: Type[] = claimTemplatesToCheck.filter(isPresent);
    if (claimTemplates.length > 0) {
      const claimTemplateCollectionIdentifiers = claimTemplateCollection.map(claimTemplateItem =>
        this.getClaimTemplateIdentifier(claimTemplateItem),
      );
      const claimTemplatesToAdd = claimTemplates.filter(claimTemplateItem => {
        const claimTemplateIdentifier = this.getClaimTemplateIdentifier(claimTemplateItem);
        if (claimTemplateCollectionIdentifiers.includes(claimTemplateIdentifier)) {
          return false;
        }
        claimTemplateCollectionIdentifiers.push(claimTemplateIdentifier);
        return true;
      });
      return [...claimTemplatesToAdd, ...claimTemplateCollection];
    }
    return claimTemplateCollection;
  }
}
