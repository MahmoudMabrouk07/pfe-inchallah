import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import GateResolve from './route/gate-routing-resolve.service';

const gateRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/gate.component').then(m => m.GateComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/gate-detail.component').then(m => m.GateDetailComponent),
    resolve: {
      gate: GateResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/gate-update.component').then(m => m.GateUpdateComponent),
    resolve: {
      gate: GateResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/gate-update.component').then(m => m.GateUpdateComponent),
    resolve: {
      gate: GateResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default gateRoute;
