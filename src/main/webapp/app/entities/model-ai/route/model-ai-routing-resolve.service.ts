import { inject } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRouteSnapshot, Router } from '@angular/router';
import { EMPTY, Observable, of } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IModelAI } from '../model-ai.model';
import { ModelAIService } from '../service/model-ai.service';

const modelAIResolve = (route: ActivatedRouteSnapshot): Observable<null | IModelAI> => {
  const id = route.params.id;
  if (id) {
    return inject(ModelAIService)
      .find(id)
      .pipe(
        mergeMap((modelAI: HttpResponse<IModelAI>) => {
          if (modelAI.body) {
            return of(modelAI.body);
          }
          inject(Router).navigate(['404']);
          return EMPTY;
        }),
      );
  }
  return of(null);
};

export default modelAIResolve;
