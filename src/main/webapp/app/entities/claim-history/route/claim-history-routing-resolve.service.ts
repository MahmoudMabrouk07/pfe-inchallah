import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IClaimHistory } from '../claim-history.model';
import { ClaimHistoryService } from '../service/claim-history.service';

const claimHistoryResolve = (route: ActivatedRouteSnapshot): Observable<null | IClaimHistory> => {
  const id = route.params.id;
  if (id) {
    return inject(ClaimHistoryService)
      .find(id)
      .pipe(
        mergeMap((claimHistory: HttpResponse<IClaimHistory>) => {
          if (claimHistory.body) {
            return of(claimHistory.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default claimHistoryResolve;
