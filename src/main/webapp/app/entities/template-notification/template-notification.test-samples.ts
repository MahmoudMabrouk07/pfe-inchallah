import { ITemplateNotification, NewTemplateNotification } from './template-notification.model';

export const sampleWithRequiredData: ITemplateNotification = {
  id: 22860,
  name: 'yet extract idle',
  type: 'ah please captain',
};

export const sampleWithPartialData: ITemplateNotification = {
  id: 23897,
  name: 'plus',
  type: 'as',
};

export const sampleWithFullData: ITemplateNotification = {
  id: 921,
  name: 'plus',
  type: 'bah ugh that',
};

export const sampleWithNewData: NewTemplateNotification = {
  name: 'milky concerning colonialism',
  type: 'yippee hm',
  id: null,
};

Object.freeze(sampleWithNewData);
Object.freeze(sampleWithRequiredData);
Object.freeze(sampleWithPartialData);
Object.freeze(sampleWithFullData);
