import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import AdministratorResolve from './route/administrator-routing-resolve.service';

const administratorRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/administrator.component').then(m => m.AdministratorComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/administrator-detail.component').then(m => m.AdministratorDetailComponent),
    resolve: {
      administrator: AdministratorResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/administrator-update.component').then(m => m.AdministratorUpdateComponent),
    resolve: {
      administrator: AdministratorResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/administrator-update.component').then(m => m.AdministratorUpdateComponent),
    resolve: {
      administrator: AdministratorResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default administratorRoute;
