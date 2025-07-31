import { IOrganization, NewOrganization } from './organization.model';

export const sampleWithRequiredData: IOrganization = {
  id: 20534,
  name: 'flawed mockingly',
  type: 'relieve draft immediately',
};

export const sampleWithPartialData: IOrganization = {
  id: 13055,
  name: 'since',
  type: 'instead evenly now',
};

export const sampleWithFullData: IOrganization = {
  id: 12562,
  name: 'coarse',
  type: 'bonnet minus hm',
  address: 'incidentally fooey once',
  phoneNumber: 'tentacle',
};

export const sampleWithNewData: NewOrganization = {
  name: 'negative coolly and',
  type: 'indeed fiddle council',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
