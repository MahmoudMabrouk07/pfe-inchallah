import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IFieldTemplate } from '../field-template.model';
import { FieldTemplateService } from '../service/field-template.service';

const fieldTemplateResolve = (route: ActivatedRouteSnapshot): Observable<null | IFieldTemplate> => {
  const id = route.params.id;
  if (id) {
    return inject(FieldTemplateService)
      .find(id)
      .pipe(
        mergeMap((fieldTemplate: HttpResponse<IFieldTemplate>) => {
          if (fieldTemplate.body) {
            return of(fieldTemplate.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default fieldTemplateResolve;
