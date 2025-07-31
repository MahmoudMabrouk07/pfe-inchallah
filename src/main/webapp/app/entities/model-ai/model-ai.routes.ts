import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import ModelAIResolve from './route/model-ai-routing-resolve.service';

const modelAIRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/model-ai.component').then(m => m.ModelAIComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/model-ai-detail.component').then(m => m.ModelAIDetailComponent),
    resolve: {
      modelAI: ModelAIResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/model-ai-update.component').then(m => m.ModelAIUpdateComponent),
    resolve: {
      modelAI: ModelAIResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/model-ai-update.component').then(m => m.ModelAIUpdateComponent),
    resolve: {
      modelAI: ModelAIResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default modelAIRoute;
