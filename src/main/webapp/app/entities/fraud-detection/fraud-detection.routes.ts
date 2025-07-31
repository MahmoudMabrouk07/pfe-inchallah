import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import FraudDetectionResolve from './route/fraud-detection-routing-resolve.service';

const fraudDetectionRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/fraud-detection.component').then(m => m.FraudDetectionComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/fraud-detection-detail.component').then(m => m.FraudDetectionDetailComponent),
    resolve: {
      fraudDetection: FraudDetectionResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/fraud-detection-update.component').then(m => m.FraudDetectionUpdateComponent),
    resolve: {
      fraudDetection: FraudDetectionResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/fraud-detection-update.component').then(m => m.FraudDetectionUpdateComponent),
    resolve: {
      fraudDetection: FraudDetectionResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default fraudDetectionRoute;
