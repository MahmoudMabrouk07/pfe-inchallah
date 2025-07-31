import { Injectable, inject } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { INotificationChannelTemplate, NewNotificationChannelTemplate } from '../notification-channel-template.model';

export type PartialUpdateNotificationChannelTemplate = Partial<INotificationChannelTemplate> & Pick<INotificationChannelTemplate, 'id'>;

export type EntityResponseType = HttpResponse<INotificationChannelTemplate>;
export type EntityArrayResponseType = HttpResponse<INotificationChannelTemplate[]>;

@Injectable({ providedIn: 'root' })
export class NotificationChannelTemplateService {
  protected readonly http = inject(HttpClient);
  protected readonly applicationConfigService = inject(ApplicationConfigService);

  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/notification-channel-templates');

  create(notificationChannelTemplate: NewNotificationChannelTemplate): Observable<EntityResponseType> {
    return this.http.post<INotificationChannelTemplate>(this.resourceUrl, notificationChannelTemplate, { observe: 'response' });
  }

  update(notificationChannelTemplate: INotificationChannelTemplate): Observable<EntityResponseType> {
    return this.http.put<INotificationChannelTemplate>(
      `${this.resourceUrl}/${this.getNotificationChannelTemplateIdentifier(notificationChannelTemplate)}`,
      notificationChannelTemplate,
      { observe: 'response' },
    );
  }

  partialUpdate(notificationChannelTemplate: PartialUpdateNotificationChannelTemplate): Observable<EntityResponseType> {
    return this.http.patch<INotificationChannelTemplate>(
      `${this.resourceUrl}/${this.getNotificationChannelTemplateIdentifier(notificationChannelTemplate)}`,
      notificationChannelTemplate,
      { observe: 'response' },
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<INotificationChannelTemplate>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<INotificationChannelTemplate[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getNotificationChannelTemplateIdentifier(notificationChannelTemplate: Pick<INotificationChannelTemplate, 'id'>): number {
    return notificationChannelTemplate.id;
  }

  compareNotificationChannelTemplate(
    o1: Pick<INotificationChannelTemplate, 'id'> | null,
    o2: Pick<INotificationChannelTemplate, 'id'> | null,
  ): boolean {
    return o1 && o2 ? this.getNotificationChannelTemplateIdentifier(o1) === this.getNotificationChannelTemplateIdentifier(o2) : o1 === o2;
  }

  addNotificationChannelTemplateToCollectionIfMissing<Type extends Pick<INotificationChannelTemplate, 'id'>>(
    notificationChannelTemplateCollection: Type[],
    ...notificationChannelTemplatesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const notificationChannelTemplates: Type[] = notificationChannelTemplatesToCheck.filter(isPresent);
    if (notificationChannelTemplates.length > 0) {
      const notificationChannelTemplateCollectionIdentifiers = notificationChannelTemplateCollection.map(notificationChannelTemplateItem =>
        this.getNotificationChannelTemplateIdentifier(notificationChannelTemplateItem),
      );
      const notificationChannelTemplatesToAdd = notificationChannelTemplates.filter(notificationChannelTemplateItem => {
        const notificationChannelTemplateIdentifier = this.getNotificationChannelTemplateIdentifier(notificationChannelTemplateItem);
        if (notificationChannelTemplateCollectionIdentifiers.includes(notificationChannelTemplateIdentifier)) {
          return false;
        }
        notificationChannelTemplateCollectionIdentifiers.push(notificationChannelTemplateIdentifier);
        return true;
      });
      return [...notificationChannelTemplatesToAdd, ...notificationChannelTemplateCollection];
    }
    return notificationChannelTemplateCollection;
  }
}
