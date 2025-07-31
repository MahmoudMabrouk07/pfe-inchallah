import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { INotificationChannelTemplate } from '../notification-channel-template.model';
import { NotificationChannelTemplateService } from '../service/notification-channel-template.service';

const notificationChannelTemplateResolve = (route: ActivatedRouteSnapshot): Observable<null | INotificationChannelTemplate> => {
  const id = route.params.id;
  if (id) {
    return inject(NotificationChannelTemplateService)
      .find(id)
      .pipe(
        mergeMap((notificationChannelTemplate: HttpResponse<INotificationChannelTemplate>) => {
          if (notificationChannelTemplate.body) {
            return of(notificationChannelTemplate.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default notificationChannelTemplateResolve;
