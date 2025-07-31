import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { ITemplateNotification, NewTemplateNotification } from '../template-notification.model';

export type PartialUpdateTemplateNotification = Partial<ITemplateNotification> & Pick<ITemplateNotification, 'id'>;

export type EntityResponseType = HttpResponse<ITemplateNotification>;
export type EntityArrayResponseType = HttpResponse<ITemplateNotification[]>;

@Injectable({ providedIn: 'root' })
export class TemplateNotificationService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/template-notifications');

  create(templateNotification: NewTemplateNotification): Observable<EntityResponseType> {
    return this.http.post<ITemplateNotification>(this.resourceUrl, templateNotification, { observe: 'response' });
  }

  update(templateNotification: ITemplateNotification): Observable<EntityResponseType> {
    return this.http.put<ITemplateNotification>(
      `${this.resourceUrl}/${this.getTemplateNotificationIdentifier(templateNotification)}`,
      templateNotification,
      { observe: 'response' },
    );
  }

  partialUpdate(templateNotification: PartialUpdateTemplateNotification): Observable<EntityResponseType> {
    return this.http.patch<ITemplateNotification>(
      `${this.resourceUrl}/${this.getTemplateNotificationIdentifier(templateNotification)}`,
      templateNotification,
      { observe: 'response' },
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<ITemplateNotification>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<ITemplateNotification[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getTemplateNotificationIdentifier(templateNotification: Pick<ITemplateNotification, 'id'>): number {
    return templateNotification.id;
  }

  compareTemplateNotification(o1: Pick<ITemplateNotification, 'id'> | null, o2: Pick<ITemplateNotification, 'id'> | null): boolean {
    return o1 && o2 ? this.getTemplateNotificationIdentifier(o1) === this.getTemplateNotificationIdentifier(o2) : o1 === o2;
  }

  addTemplateNotificationToCollectionIfMissing<Type extends Pick<ITemplateNotification, 'id'>>(
    templateNotificationCollection: Type[],
    ...templateNotificationsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const templateNotifications: Type[] = templateNotificationsToCheck.filter(isPresent);
    if (templateNotifications.length > 0) {
      const templateNotificationCollectionIdentifiers = templateNotificationCollection.map(templateNotificationItem =>
        this.getTemplateNotificationIdentifier(templateNotificationItem),
      );
      const templateNotificationsToAdd = templateNotifications.filter(templateNotificationItem => {
        const templateNotificationIdentifier = this.getTemplateNotificationIdentifier(templateNotificationItem);
        if (templateNotificationCollectionIdentifiers.includes(templateNotificationIdentifier)) {
          return false;
        }
        templateNotificationCollectionIdentifiers.push(templateNotificationIdentifier);
        return true;
      });
      return [...templateNotificationsToAdd, ...templateNotificationCollection];
    }
    return templateNotificationCollection;
  }
}
