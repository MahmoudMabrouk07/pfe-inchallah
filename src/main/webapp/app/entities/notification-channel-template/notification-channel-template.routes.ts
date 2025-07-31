import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import NotificationChannelTemplateResolve from './route/notification-channel-template-routing-resolve.service';

const notificationChannelTemplateRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/notification-channel-template.component').then(m => m.NotificationChannelTemplateComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () =>
      import('./detail/notification-channel-template-detail.component').then(m => m.NotificationChannelTemplateDetailComponent),
    resolve: {
      notificationChannelTemplate: NotificationChannelTemplateResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () =>
      import('./update/notification-channel-template-update.component').then(m => m.NotificationChannelTemplateUpdateComponent),
    resolve: {
      notificationChannelTemplate: NotificationChannelTemplateResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () =>
      import('./update/notification-channel-template-update.component').then(m => m.NotificationChannelTemplateUpdateComponent),
    resolve: {
      notificationChannelTemplate: NotificationChannelTemplateResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default notificationChannelTemplateRoute;
