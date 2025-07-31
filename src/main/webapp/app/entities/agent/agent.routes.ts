import { Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ASC } from 'app/config/navigation.constants';
import AgentResolve from './route/agent-routing-resolve.service';

const agentRoute: Routes = [
  {
    path: '',
    loadComponent: () => import('./list/agent.component').then(m => m.AgentComponent),
    data: {
      defaultSort: `id,${ASC}`,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    loadComponent: () => import('./detail/agent-detail.component').then(m => m.AgentDetailComponent),
    resolve: {
      agent: AgentResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    loadComponent: () => import('./update/agent-update.component').then(m => m.AgentUpdateComponent),
    resolve: {
      agent: AgentResolve,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    loadComponent: () => import('./update/agent-update.component').then(m => m.AgentUpdateComponent),
    resolve: {
      agent: AgentResolve,
    },
    canActivate: [UserRouteAccessService],
  },
];

export default agentRoute;
