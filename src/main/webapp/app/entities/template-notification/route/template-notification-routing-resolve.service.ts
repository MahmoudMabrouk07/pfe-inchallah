import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { ITemplateNotification } from '../template-notification.model';
import { TemplateNotificationService } from '../service/template-notification.service';

const templateNotificationResolve = (route: ActivatedRouteSnapshot): Observable<null | ITemplateNotification> => {
  const id = route.params.id;
  if (id) {
    return inject(TemplateNotificationService)
      .find(id)
      .pipe(
        mergeMap((templateNotification: HttpResponse<ITemplateNotification>) => {
          if (templateNotification.body) {
            return of(templateNotification.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default templateNotificationResolve;
