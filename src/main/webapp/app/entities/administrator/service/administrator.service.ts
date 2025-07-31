import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IAdministrator, NewAdministrator } from '../administrator.model';

export type PartialUpdateAdministrator = Partial<IAdministrator> & Pick<IAdministrator, 'id'>;

export type EntityResponseType = HttpResponse<IAdministrator>;
export type EntityArrayResponseType = HttpResponse<IAdministrator[]>;

@Injectable({ providedIn: 'root' })
export class AdministratorService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/administrators');

  create(administrator: NewAdministrator): Observable<EntityResponseType> {
    return this.http.post<IAdministrator>(this.resourceUrl, administrator, { observe: 'response' });
  }

  update(administrator: IAdministrator): Observable<EntityResponseType> {
    return this.http.put<IAdministrator>(`${this.resourceUrl}/${this.getAdministratorIdentifier(administrator)}`, administrator, {
      observe: 'response',
    });
  }

  partialUpdate(administrator: PartialUpdateAdministrator): Observable<EntityResponseType> {
    return this.http.patch<IAdministrator>(`${this.resourceUrl}/${this.getAdministratorIdentifier(administrator)}`, administrator, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IAdministrator>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IAdministrator[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getAdministratorIdentifier(administrator: Pick<IAdministrator, 'id'>): number {
    return administrator.id;
  }

  compareAdministrator(o1: Pick<IAdministrator, 'id'> | null, o2: Pick<IAdministrator, 'id'> | null): boolean {
    return o1 && o2 ? this.getAdministratorIdentifier(o1) === this.getAdministratorIdentifier(o2) : o1 === o2;
  }

  addAdministratorToCollectionIfMissing<Type extends Pick<IAdministrator, 'id'>>(
    administratorCollection: Type[],
    ...administratorsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const administrators: Type[] = administratorsToCheck.filter(isPresent);
    if (administrators.length > 0) {
      const administratorCollectionIdentifiers = administratorCollection.map(administratorItem =>
        this.getAdministratorIdentifier(administratorItem),
      );
      const administratorsToAdd = administrators.filter(administratorItem => {
        const administratorIdentifier = this.getAdministratorIdentifier(administratorItem);
        if (administratorCollectionIdentifiers.includes(administratorIdentifier)) {
          return false;
        }
        administratorCollectionIdentifiers.push(administratorIdentifier);
        return true;
      });
      return [...administratorsToAdd, ...administratorCollection];
    }
    return administratorCollection;
  }
}
