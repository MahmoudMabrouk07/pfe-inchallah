import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable, map } from 'rxjs';

import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IClaimNotification, NewClaimNotification } from '../claim-notification.model';

export type PartialUpdateClaimNotification = Partial<IClaimNotification> & Pick<IClaimNotification, 'id'>;

type RestOf<T extends IClaimNotification | NewClaimNotification> = Omit<T, 'sentDate'> & {
  sentDate?: string | null;
};

export type RestClaimNotification = RestOf<IClaimNotification>;

export type NewRestClaimNotification = RestOf<NewClaimNotification>;

export type PartialUpdateRestClaimNotification = RestOf<PartialUpdateClaimNotification>;

export type EntityResponseType = HttpResponse<IClaimNotification>;
export type EntityArrayResponseType = HttpResponse<IClaimNotification[]>;

@Injectable({ providedIn: 'root' })
export class ClaimNotificationService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/claim-notifications');

  create(claimNotification: NewClaimNotification): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(claimNotification);
    return this.http
      .post<RestClaimNotification>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(claimNotification: IClaimNotification): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(claimNotification);
    return this.http
      .put<RestClaimNotification>(`${this.resourceUrl}/${this.getClaimNotificationIdentifier(claimNotification)}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(claimNotification: PartialUpdateClaimNotification): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(claimNotification);
    return this.http
      .patch<RestClaimNotification>(`${this.resourceUrl}/${this.getClaimNotificationIdentifier(claimNotification)}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestClaimNotification>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestClaimNotification[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getClaimNotificationIdentifier(claimNotification: Pick<IClaimNotification, 'id'>): number {
    return claimNotification.id;
  }

  compareClaimNotification(o1: Pick<IClaimNotification, 'id'> | null, o2: Pick<IClaimNotification, 'id'> | null): boolean {
    return o1 && o2 ? this.getClaimNotificationIdentifier(o1) === this.getClaimNotificationIdentifier(o2) : o1 === o2;
  }

  addClaimNotificationToCollectionIfMissing<Type extends Pick<IClaimNotification, 'id'>>(
    claimNotificationCollection: Type[],
    ...claimNotificationsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const claimNotifications: Type[] = claimNotificationsToCheck.filter(isPresent);
    if (claimNotifications.length > 0) {
      const claimNotificationCollectionIdentifiers = claimNotificationCollection.map(claimNotificationItem =>
        this.getClaimNotificationIdentifier(claimNotificationItem),
      );
      const claimNotificationsToAdd = claimNotifications.filter(claimNotificationItem => {
        const claimNotificationIdentifier = this.getClaimNotificationIdentifier(claimNotificationItem);
        if (claimNotificationCollectionIdentifiers.includes(claimNotificationIdentifier)) {
          return false;
        }
        claimNotificationCollectionIdentifiers.push(claimNotificationIdentifier);
        return true;
      });
      return [...claimNotificationsToAdd, ...claimNotificationCollection];
    }
    return claimNotificationCollection;
  }

  protected convertDateFromClient<T extends IClaimNotification | NewClaimNotification | PartialUpdateClaimNotification>(
    claimNotification: T,
  ): RestOf<T> {
    return {
      ...claimNotification,
      sentDate: claimNotification.sentDate?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restClaimNotification: RestClaimNotification): IClaimNotification {
    return {
      ...restClaimNotification,
      sentDate: restClaimNotification.sentDate ? dayjs(restClaimNotification.sentDate) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestClaimNotification>): HttpResponse<IClaimNotification> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestClaimNotification[]>): HttpResponse<IClaimNotification[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
