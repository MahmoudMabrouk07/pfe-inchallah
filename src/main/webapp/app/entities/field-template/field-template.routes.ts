import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import FieldTemplateResolve from './route/field-template-routing-resolve.service';

const fieldTemplateRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/field-template.component').then(m => m.FieldTemplateComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/field-template-detail.component').then(m => m.FieldTemplateDetailComponent),
    resolve: {
      fieldTemplate: FieldTemplateResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/field-template-update.component').then(m => m.FieldTemplateUpdateComponent),
    resolve: {
      fieldTemplate: FieldTemplateResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/field-template-update.component').then(m => m.FieldTemplateUpdateComponent),
    resolve: {
      fieldTemplate: FieldTemplateResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default fieldTemplateRoute;
