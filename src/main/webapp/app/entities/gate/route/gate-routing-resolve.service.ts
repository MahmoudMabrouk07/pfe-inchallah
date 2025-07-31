import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IGate } from '../gate.model';
import { GateService } from '../service/gate.service';

const gateResolve = (route: ActivatedRouteSnapshot): Observable<null | IGate> => {
  const id = route.params.id;
  if (id) {
    return inject(GateService)
      .find(id)
      .pipe(
        mergeMap((gate: HttpResponse<IGate>) => {
          if (gate.body) {
            return of(gate.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default gateResolve;
