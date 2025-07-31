import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IClaimHistory, NewClaimHistory } from '../claim-history.model';

export type PartialUpdateClaimHistory = Partial<IClaimHistory> & Pick<IClaimHistory, 'id'>;

type RestOf<T extends IClaimHistory | NewClaimHistory> = Omit<T, 'modificationDate'> & {
  modificationDate?: string | null;
};

export type RestClaimHistory = RestOf<IClaimHistory>;

export type NewRestClaimHistory = RestOf<NewClaimHistory>;

export type PartialUpdateRestClaimHistory = RestOf<PartialUpdateClaimHistory>;

export type EntityResponseType = HttpResponse<IClaimHistory>;
export type EntityArrayResponseType = HttpResponse<IClaimHistory[]>;

@Injectable({ providedIn: 'root' })
export class ClaimHistoryService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/claim-histories');

  create(claimHistory: NewClaimHistory): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(claimHistory);
    return this.http
      .post<RestClaimHistory>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(claimHistory: IClaimHistory): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(claimHistory);
    return this.http
      .put<RestClaimHistory>(`${this.resourceUrl}/${this.getClaimHistoryIdentifier(claimHistory)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(claimHistory: PartialUpdateClaimHistory): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(claimHistory);
    return this.http
      .patch<RestClaimHistory>(`${this.resourceUrl}/${this.getClaimHistoryIdentifier(claimHistory)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestClaimHistory>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestClaimHistory[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getClaimHistoryIdentifier(claimHistory: Pick<IClaimHistory, 'id'>): number {
    return claimHistory.id;
  }

  compareClaimHistory(o1: Pick<IClaimHistory, 'id'> | null, o2: Pick<IClaimHistory, 'id'> | null): boolean {
    return o1 && o2 ? this.getClaimHistoryIdentifier(o1) === this.getClaimHistoryIdentifier(o2) : o1 === o2;
  }

  addClaimHistoryToCollectionIfMissing<Type extends Pick<IClaimHistory, 'id'>>(
    claimHistoryCollection: Type[],
    ...claimHistoriesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const claimHistories: Type[] = claimHistoriesToCheck.filter(isPresent);
    if (claimHistories.length > 0) {
      const claimHistoryCollectionIdentifiers = claimHistoryCollection.map(claimHistoryItem =>
        this.getClaimHistoryIdentifier(claimHistoryItem),
      );
      const claimHistoriesToAdd = claimHistories.filter(claimHistoryItem => {
        const claimHistoryIdentifier = this.getClaimHistoryIdentifier(claimHistoryItem);
        if (claimHistoryCollectionIdentifiers.includes(claimHistoryIdentifier)) {
          return false;
        }
        claimHistoryCollectionIdentifiers.push(claimHistoryIdentifier);
        return true;
      });
      return [...claimHistoriesToAdd, ...claimHistoryCollection];
    }
    return claimHistoryCollection;
  }

  protected convertDateFromClient<T extends IClaimHistory | NewClaimHistory | PartialUpdateClaimHistory>(claimHistory: T): RestOf<T> {
    return {
      ...claimHistory,
      modificationDate: claimHistory.modificationDate?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restClaimHistory: RestClaimHistory): IClaimHistory {
    return {
      ...restClaimHistory,
      modificationDate: restClaimHistory.modificationDate ? dayjs(restClaimHistory.modificationDate) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestClaimHistory>): HttpResponse<IClaimHistory> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestClaimHistory[]>): HttpResponse<IClaimHistory[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
