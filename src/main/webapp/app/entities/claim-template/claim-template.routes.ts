import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import ClaimTemplateResolve from './route/claim-template-routing-resolve.service';

const claimTemplateRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/claim-template.component').then(m => m.ClaimTemplateComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/claim-template-detail.component').then(m => m.ClaimTemplateDetailComponent),
    resolve: {
      claimTemplate: ClaimTemplateResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/claim-template-update.component').then(m => m.ClaimTemplateUpdateComponent),
    resolve: {
      claimTemplate: ClaimTemplateResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/claim-template-update.component').then(m => m.ClaimTemplateUpdateComponent),
    resolve: {
      claimTemplate: ClaimTemplateResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default claimTemplateRoute;
