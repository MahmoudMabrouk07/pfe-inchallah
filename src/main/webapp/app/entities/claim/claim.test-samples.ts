import dayjs from 'dayjs/esm';

import { IClaim, NewClaim } from './claim.model';

export const sampleWithRequiredData: IClaim = {
  id: 11821,
  title: 'pave',
  description: 'tall yowza',
  priority: 'CRITICAL',
  status: 'REJECTED',
  submissionDate: dayjs('2025-07-30T22:54'),
};

export const sampleWithPartialData: IClaim = {
  id: 6176,
  title: 'until woot modulo',
  description: 'encode',
  priority: 'HIGH',
  status: 'RESOLVED',
  type: 'randomize',
  submissionDate: dayjs('2025-07-31T19:11'),
};

export const sampleWithFullData: IClaim = {
  id: 9845,
  title: 'lyre',
  description: 'with shameless victoriously',
  priority: 'HIGH',
  status: 'COMPLETED',
  type: 'wallaby',
  submissionDate: dayjs('2025-07-31T10:50'),
  resolutionDate: dayjs('2025-07-31T06:38'),
  fraudConfirmed: true,
};

export const sampleWithNewData: NewClaim = {
  title: 'above',
  description: 'when hammock',
  priority: 'CRITICAL',
  status: 'RESOLVED',
  submissionDate: dayjs('2025-07-31T19:51'),
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
