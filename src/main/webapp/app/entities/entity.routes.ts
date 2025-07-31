import { Routes } from '@angular/router';

const routes: Routes = [
  {
    path: 'authority',
    data: { pageTitle: 'claimtechApp.adminAuthority.home.title' },
    loadChildren: () => import('./admin/authority/authority.routes'),
  },
  {
    path: 'organization',
    data: { pageTitle: 'claimtechApp.organization.home.title' },
    loadChildren: () => import('./organization/organization.routes'),
  },
  {
    path: 'customer',
    data: { pageTitle: 'claimtechApp.customer.home.title' },
    loadChildren: () => import('./customer/customer.routes'),
  },
  {
    path: 'agent',
    data: { pageTitle: 'claimtechApp.agent.home.title' },
    loadChildren: () => import('./agent/agent.routes'),
  },
  {
    path: 'administrator',
    data: { pageTitle: 'claimtechApp.administrator.home.title' },
    loadChildren: () => import('./administrator/administrator.routes'),
  },
  {
    path: 'claim-notification',
    data: { pageTitle: 'claimtechApp.claimNotification.home.title' },
    loadChildren: () => import('./claim-notification/claim-notification.routes'),
  },
  {
    path: 'notification-channel-template',
    data: { pageTitle: 'claimtechApp.notificationChannelTemplate.home.title' },
    loadChildren: () => import('./notification-channel-template/notification-channel-template.routes'),
  },
  {
    path: 'notification-channel',
    data: { pageTitle: 'claimtechApp.notificationChannel.home.title' },
    loadChildren: () => import('./notification-channel/notification-channel.routes'),
  },
  {
    path: 'template-notification',
    data: { pageTitle: 'claimtechApp.templateNotification.home.title' },
    loadChildren: () => import('./template-notification/template-notification.routes'),
  },
  {
    path: 'claim',
    data: { pageTitle: 'claimtechApp.claim.home.title' },
    loadChildren: () => import('./claim/claim.routes'),
  },
  {
    path: 'document',
    data: { pageTitle: 'claimtechApp.document.home.title' },
    loadChildren: () => import('./document/document.routes'),
  },
  {
    path: 'claim-history',
    data: { pageTitle: 'claimtechApp.claimHistory.home.title' },
    loadChildren: () => import('./claim-history/claim-history.routes'),
  },
  {
    path: 'workflow-instance',
    data: { pageTitle: 'claimtechApp.workflowInstance.home.title' },
    loadChildren: () => import('./workflow-instance/workflow-instance.routes'),
  },
  {
    path: 'gate',
    data: { pageTitle: 'claimtechApp.gate.home.title' },
    loadChildren: () => import('./gate/gate.routes'),
  },
  {
    path: 'task',
    data: { pageTitle: 'claimtechApp.task.home.title' },
    loadChildren: () => import('./task/task.routes'),
  },
  {
    path: 'model-ai',
    data: { pageTitle: 'claimtechApp.modelAI.home.title' },
    loadChildren: () => import('./model-ai/model-ai.routes'),
  },
  {
    path: 'fraud-detection',
    data: { pageTitle: 'claimtechApp.fraudDetection.home.title' },
    loadChildren: () => import('./fraud-detection/fraud-detection.routes'),
  },
  {
    path: 'claim-template',
    data: { pageTitle: 'claimtechApp.claimTemplate.home.title' },
    loadChildren: () => import('./claim-template/claim-template.routes'),
  },
  {
    path: 'field-template',
    data: { pageTitle: 'claimtechApp.fieldTemplate.home.title' },
    loadChildren: () => import('./field-template/field-template.routes'),
  },
  /* jhipster-needle-add-entity-route - JHipster will add entity modules routes here */
];

export default routes;
