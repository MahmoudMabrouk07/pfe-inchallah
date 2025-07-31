import dayjs from 'dayjs/esm';

import { IDocument, NewDocument } from './document.model';

export const sampleWithRequiredData: IDocument = {
  id: 26644,
  fileName: 'incidentally before',
  type: 'pish thankfully',
  link: 'quirkily above and',
  dateUpload: dayjs('2025-07-31T08:52'),
  uploadedBy: 'ack able promptly',
};

export const sampleWithPartialData: IDocument = {
  id: 18481,
  fileName: 'boohoo',
  type: 'afterwards',
  link: 'when dereference',
  dateUpload: dayjs('2025-07-31T08:25'),
  uploadedBy: 'on',
};

export const sampleWithFullData: IDocument = {
  id: 31599,
  fileName: 'chasuble',
  type: 'happy-go-lucky mallard forenenst',
  link: 'an ugh our',
  dateUpload: dayjs('2025-07-31T11:18'),
  uploadedBy: 'uh-huh mostly',
};

export const sampleWithNewData: NewDocument = {
  fileName: 'vain',
  type: 'geez furthermore',
  link: 'jumbo consequently',
  dateUpload: dayjs('2025-07-31T09:18'),
  uploadedBy: 'circular ouch',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
