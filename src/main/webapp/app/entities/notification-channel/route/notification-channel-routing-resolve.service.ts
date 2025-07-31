import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { INotificationChannel } from '../notification-channel.model';
import { NotificationChannelService } from '../service/notification-channel.service';

const notificationChannelResolve = (route: ActivatedRouteSnapshot): Observable<null | INotificationChannel> => {
  const id = route.params.id;
  if (id) {
    return inject(NotificationChannelService)
      .find(id)
      .pipe(
        mergeMap((notificationChannel: HttpResponse<INotificationChannel>) => {
          if (notificationChannel.body) {
            return of(notificationChannel.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default notificationChannelResolve;
