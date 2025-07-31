import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IClaimTemplate } from '../claim-template.model';
import { ClaimTemplateService } from '../service/claim-template.service';

const claimTemplateResolve = (route: ActivatedRouteSnapshot): Observable<null | IClaimTemplate> => {
  const id = route.params.id;
  if (id) {
    return inject(ClaimTemplateService)
      .find(id)
      .pipe(
        mergeMap((claimTemplate: HttpResponse<IClaimTemplate>) => {
          if (claimTemplate.body) {
            return of(claimTemplate.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default claimTemplateResolve;
