import { IWorkflowInstance } from 'app/entities/workflow-instance/workflow-instance.model';

export interface IGate {
  id: number;
  condition?: string | null;
  actionSiVrai?: string | null;
  actionSiFaux?: string | null;
  workflowInstance?: Pick<IWorkflowInstance, 'id'> | null;
}

export type NewGate = Omit<IGate, 'id'> & { id: null };
