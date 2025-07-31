import dayjs from 'dayjs/esm';

import { IWorkflowInstance, NewWorkflowInstance } from './workflow-instance.model';

export const sampleWithRequiredData: IWorkflowInstance = {
  id: 29309,
  currentStep: 'rowdy stump',
  startDate: dayjs('2025-07-30T22:48'),
};

export const sampleWithPartialData: IWorkflowInstance = {
  id: 1287,
  currentStep: 'consistency except yowza',
  startDate: dayjs('2025-07-30T23:52'),
  description: 'technician',
};

export const sampleWithFullData: IWorkflowInstance = {
  id: 21005,
  currentStep: 'selfishly fixed',
  startDate: dayjs('2025-07-31T17:01'),
  endDate: dayjs('2025-07-31T12:20'),
  description: 'whup',
};

export const sampleWithNewData: NewWorkflowInstance = {
  currentStep: 'negligible severe ah',
  startDate: dayjs('2025-07-31T10:56'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
