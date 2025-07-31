import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import ClaimHistoryResolve from './route/claim-history-routing-resolve.service';

const claimHistoryRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/claim-history.component').then(m => m.ClaimHistoryComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/claim-history-detail.component').then(m => m.ClaimHistoryDetailComponent),
    resolve: {
      claimHistory: ClaimHistoryResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/claim-history-update.component').then(m => m.ClaimHistoryUpdateComponent),
    resolve: {
      claimHistory: ClaimHistoryResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/claim-history-update.component').then(m => m.ClaimHistoryUpdateComponent),
    resolve: {
      claimHistory: ClaimHistoryResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default claimHistoryRoute;
