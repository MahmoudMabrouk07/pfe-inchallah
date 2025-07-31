import dayjs from 'dayjs/esm';
import { IWorkflowInstance } from 'app/entities/workflow-instance/workflow-instance.model';

export interface ITask {
  id: number;
  name?: string | null;
  dueDate?: dayjs.Dayjs | null;
  description?: string | null;
  status?: string | null;
  workflowInstance?: Pick<IWorkflowInstance, 'id'> | null;
}

export type NewTask = Omit<ITask, 'id'> & { id: null };
