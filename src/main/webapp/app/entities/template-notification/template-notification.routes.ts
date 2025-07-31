import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import TemplateNotificationResolve from './route/template-notification-routing-resolve.service';

const templateNotificationRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/template-notification.component').then(m => m.TemplateNotificationComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/template-notification-detail.component').then(m => m.TemplateNotificationDetailComponent),
    resolve: {
      templateNotification: TemplateNotificationResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/template-notification-update.component').then(m => m.TemplateNotificationUpdateComponent),
    resolve: {
      templateNotification: TemplateNotificationResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/template-notification-update.component').then(m => m.TemplateNotificationUpdateComponent),
    resolve: {
      templateNotification: TemplateNotificationResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default templateNotificationRoute;
