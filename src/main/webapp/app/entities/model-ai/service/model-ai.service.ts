import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IModelAI, NewModelAI } from '../model-ai.model';

export type PartialUpdateModelAI = Partial<IModelAI> & Pick<IModelAI, 'id'>;

export type EntityResponseType = HttpResponse<IModelAI>;
export type EntityArrayResponseType = HttpResponse<IModelAI[]>;

@Injectable({ providedIn: 'root' })
export class ModelAIService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/model-ais');

  create(modelAI: NewModelAI): Observable<EntityResponseType> {
    return this.http.post<IModelAI>(this.resourceUrl, modelAI, { observe: 'response' });
  }

  update(modelAI: IModelAI): Observable<EntityResponseType> {
    return this.http.put<IModelAI>(`${this.resourceUrl}/${this.getModelAIIdentifier(modelAI)}`, modelAI, { observe: 'response' });
  }

  partialUpdate(modelAI: PartialUpdateModelAI): Observable<EntityResponseType> {
    return this.http.patch<IModelAI>(`${this.resourceUrl}/${this.getModelAIIdentifier(modelAI)}`, modelAI, { observe: 'response' });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IModelAI>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IModelAI[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getModelAIIdentifier(modelAI: Pick<IModelAI, 'id'>): number {
    return modelAI.id;
  }

  compareModelAI(o1: Pick<IModelAI, 'id'> | null, o2: Pick<IModelAI, 'id'> | null): boolean {
    return o1 && o2 ? this.getModelAIIdentifier(o1) === this.getModelAIIdentifier(o2) : o1 === o2;
  }

  addModelAIToCollectionIfMissing<Type extends Pick<IModelAI, 'id'>>(
    modelAICollection: Type[],
    ...modelAISToCheck: (Type | null | undefined)[]
  ): Type[] {
    const modelAIS: Type[] = modelAISToCheck.filter(isPresent);
    if (modelAIS.length > 0) {
      const modelAICollectionIdentifiers = modelAICollection.map(modelAIItem => this.getModelAIIdentifier(modelAIItem));
      const modelAISToAdd = modelAIS.filter(modelAIItem => {
        const modelAIIdentifier = this.getModelAIIdentifier(modelAIItem);
        if (modelAICollectionIdentifiers.includes(modelAIIdentifier)) {
          return false;
        }
        modelAICollectionIdentifiers.push(modelAIIdentifier);
        return true;
      });
      return [...modelAISToAdd, ...modelAICollection];
    }
    return modelAICollection;
  }
}
