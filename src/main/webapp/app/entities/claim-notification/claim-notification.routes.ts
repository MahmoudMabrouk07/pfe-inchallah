import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import ClaimNotificationResolve from './route/claim-notification-routing-resolve.service';

const claimNotificationRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/claim-notification.component').then(m => m.ClaimNotificationComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/claim-notification-detail.component').then(m => m.ClaimNotificationDetailComponent),
    resolve: {
      claimNotification: ClaimNotificationResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/claim-notification-update.component').then(m => m.ClaimNotificationUpdateComponent),
    resolve: {
      claimNotification: ClaimNotificationResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/claim-notification-update.component').then(m => m.ClaimNotificationUpdateComponent),
    resolve: {
      claimNotification: ClaimNotificationResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default claimNotificationRoute;
