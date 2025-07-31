import { IAgent, NewAgent } from './agent.model';

export const sampleWithRequiredData: IAgent = {
  id: 10819,
  firstName: 'Myah',
  lastName: 'Batz',
  email: 'Dewayne16@hotmail.com',
  password: 'whoa',
  role: 'as since',
};

export const sampleWithPartialData: IAgent = {
  id: 22691,
  firstName: 'Elise',
  lastName: 'Weimann',
  email: 'Howell.Trantow@gmail.com',
  password: 'teriyaki ugh',
  role: 'sand',
};

export const sampleWithFullData: IAgent = {
  id: 15180,
  firstName: 'Deborah',
  lastName: 'Considine',
  email: 'Tamia44@yahoo.com',
  password: 'actual',
  phoneNumber: 'now spectate',
  role: 'expense order',
};

export const sampleWithNewData: NewAgent = {
  firstName: 'Janiya',
  lastName: 'Rohan',
  email: 'Murray0@gmail.com',
  password: 'deduct taxicab broken',
  role: 'along whether',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
