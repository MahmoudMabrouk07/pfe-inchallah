import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { INotificationChannel, NewNotificationChannel } from '../notification-channel.model';

export type PartialUpdateNotificationChannel = Partial<INotificationChannel> & Pick<INotificationChannel, 'id'>;

export type EntityResponseType = HttpResponse<INotificationChannel>;
export type EntityArrayResponseType = HttpResponse<INotificationChannel[]>;

@Injectable({ providedIn: 'root' })
export class NotificationChannelService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/notification-channels');

  create(notificationChannel: NewNotificationChannel): Observable<EntityResponseType> {
    return this.http.post<INotificationChannel>(this.resourceUrl, notificationChannel, { observe: 'response' });
  }

  update(notificationChannel: INotificationChannel): Observable<EntityResponseType> {
    return this.http.put<INotificationChannel>(
      `${this.resourceUrl}/${this.getNotificationChannelIdentifier(notificationChannel)}`,
      notificationChannel,
      { observe: 'response' },
    );
  }

  partialUpdate(notificationChannel: PartialUpdateNotificationChannel): Observable<EntityResponseType> {
    return this.http.patch<INotificationChannel>(
      `${this.resourceUrl}/${this.getNotificationChannelIdentifier(notificationChannel)}`,
      notificationChannel,
      { observe: 'response' },
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<INotificationChannel>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<INotificationChannel[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getNotificationChannelIdentifier(notificationChannel: Pick<INotificationChannel, 'id'>): number {
    return notificationChannel.id;
  }

  compareNotificationChannel(o1: Pick<INotificationChannel, 'id'> | null, o2: Pick<INotificationChannel, 'id'> | null): boolean {
    return o1 && o2 ? this.getNotificationChannelIdentifier(o1) === this.getNotificationChannelIdentifier(o2) : o1 === o2;
  }

  addNotificationChannelToCollectionIfMissing<Type extends Pick<INotificationChannel, 'id'>>(
    notificationChannelCollection: Type[],
    ...notificationChannelsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const notificationChannels: Type[] = notificationChannelsToCheck.filter(isPresent);
    if (notificationChannels.length > 0) {
      const notificationChannelCollectionIdentifiers = notificationChannelCollection.map(notificationChannelItem =>
        this.getNotificationChannelIdentifier(notificationChannelItem),
      );
      const notificationChannelsToAdd = notificationChannels.filter(notificationChannelItem => {
        const notificationChannelIdentifier = this.getNotificationChannelIdentifier(notificationChannelItem);
        if (notificationChannelCollectionIdentifiers.includes(notificationChannelIdentifier)) {
          return false;
        }
        notificationChannelCollectionIdentifiers.push(notificationChannelIdentifier);
        return true;
      });
      return [...notificationChannelsToAdd, ...notificationChannelCollection];
    }
    return notificationChannelCollection;
  }
}
