import { IAdministrator, NewAdministrator } from './administrator.model';

export const sampleWithRequiredData: IAdministrator = {
  id: 29423,
  firstName: 'Patricia',
  lastName: 'Abbott',
  email: 'Alexa57@gmail.com',
  password: 'violently at',
  department: 'scratchy once retention',
};

export const sampleWithPartialData: IAdministrator = {
  id: 30771,
  firstName: 'Edwardo',
  lastName: 'Hodkiewicz',
  email: 'Roberto.Ledner@hotmail.com',
  password: 'of',
  department: 'window upliftingly uh-huh',
};

export const sampleWithFullData: IAdministrator = {
  id: 7987,
  firstName: 'Bret',
  lastName: 'Lang',
  email: 'Wyatt_Collier7@yahoo.com',
  password: 'cone',
  phoneNumber: 'svelte',
  department: 'than',
};

export const sampleWithNewData: NewAdministrator = {
  firstName: 'Rylan',
  lastName: 'Runte',
  email: 'Tania.Boyer38@yahoo.com',
  password: 'by hence sonnet',
  department: 'so embossing',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
