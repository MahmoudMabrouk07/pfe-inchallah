import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IFraudDetection } from '../fraud-detection.model';
import { FraudDetectionService } from '../service/fraud-detection.service';

const fraudDetectionResolve = (route: ActivatedRouteSnapshot): Observable<null | IFraudDetection> => {
  const id = route.params.id;
  if (id) {
    return inject(FraudDetectionService)
      .find(id)
      .pipe(
        mergeMap((fraudDetection: HttpResponse<IFraudDetection>) => {
          if (fraudDetection.body) {
            return of(fraudDetection.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default fraudDetectionResolve;
