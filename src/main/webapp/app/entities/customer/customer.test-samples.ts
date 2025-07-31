import { ICustomer, NewCustomer } from './customer.model';

export const sampleWithRequiredData: ICustomer = {
  id: 3366,
  firstName: 'Lenora',
  lastName: 'Little',
  email: 'John_Ullrich@gmail.com',
  password: 'incidentally dearest geez',
};

export const sampleWithPartialData: ICustomer = {
  id: 29642,
  firstName: 'Lyla',
  lastName: 'Gibson',
  email: 'Vivianne_OKeefe47@gmail.com',
  password: 'roughly sunny',
};

export const sampleWithFullData: ICustomer = {
  id: 4149,
  firstName: 'Lyla',
  lastName: 'Langosh',
  email: 'Conor_Powlowski15@hotmail.com',
  password: 'where',
  phoneNumber: 'fooey nerve best',
};

export const sampleWithNewData: NewCustomer = {
  firstName: 'Irma',
  lastName: 'Davis',
  email: 'Rosa71@yahoo.com',
  password: 'however aw incidentally',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
