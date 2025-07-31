import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import NotificationChannelResolve from './route/notification-channel-routing-resolve.service';

const notificationChannelRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/notification-channel.component').then(m => m.NotificationChannelComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/notification-channel-detail.component').then(m => m.NotificationChannelDetailComponent),
    resolve: {
      notificationChannel: NotificationChannelResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/notification-channel-update.component').then(m => m.NotificationChannelUpdateComponent),
    resolve: {
      notificationChannel: NotificationChannelResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/notification-channel-update.component').then(m => m.NotificationChannelUpdateComponent),
    resolve: {
      notificationChannel: NotificationChannelResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default notificationChannelRoute;
