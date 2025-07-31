import dayjs from 'dayjs/esm';

import { ITask, NewTask } from './task.model';

export const sampleWithRequiredData: ITask = {
  id: 9181,
  name: 'or consequently',
  dueDate: dayjs('2025-07-31T13:52'),
  status: 'unnaturally amongst supposing',
};

export const sampleWithPartialData: ITask = {
  id: 20483,
  name: 'positively really whoa',
  dueDate: dayjs('2025-07-31T04:21'),
  description: 'pish whose dependent',
  status: 'loyally oddly',
};

export const sampleWithFullData: ITask = {
  id: 13396,
  name: 'where wherever',
  dueDate: dayjs('2025-07-31T07:01'),
  description: 'deselect ack condense',
  status: 'conceal',
};

export const sampleWithNewData: NewTask = {
  name: 'expostulate',
  dueDate: dayjs('2025-07-31T06:09'),
  status: 'seemingly between',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
