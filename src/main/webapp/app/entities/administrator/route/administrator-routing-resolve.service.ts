import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IAdministrator } from '../administrator.model';
import { AdministratorService } from '../service/administrator.service';

const administratorResolve = (route: ActivatedRouteSnapshot): Observable<null | IAdministrator> => {
  const id = route.params.id;
  if (id) {
    return inject(AdministratorService)
      .find(id)
      .pipe(
        mergeMap((administrator: HttpResponse<IAdministrator>) => {
          if (administrator.body) {
            return of(administrator.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default administratorResolve;
