import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IClaimNotification } from '../claim-notification.model';
import { ClaimNotificationService } from '../service/claim-notification.service';

const claimNotificationResolve = (route: ActivatedRouteSnapshot): Observable<null | IClaimNotification> => {
  const id = route.params.id;
  if (id) {
    return inject(ClaimNotificationService)
      .find(id)
      .pipe(
        mergeMap((claimNotification: HttpResponse<IClaimNotification>) => {
          if (claimNotification.body) {
            return of(claimNotification.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default claimNotificationResolve;
