import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { INotificationChannelTemplate } from '../notification-channel-template.model';
import {
  sampleWithFullData,
  sampleWithNewData,
  sampleWithPartialData,
  sampleWithRequiredData,
} from '../notification-channel-template.test-samples';

import { NotificationChannelTemplateService } from './notification-channel-template.service';

const requireRestSample: INotificationChannelTemplate = {
  ...sampleWithRequiredData,
};

describe('NotificationChannelTemplate Service', () => {
  let service: NotificationChannelTemplateService;
  let httpMock: HttpTestingController;
  let expectedResult: INotificationChannelTemplate | INotificationChannelTemplate[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(NotificationChannelTemplateService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a NotificationChannelTemplate', () => {
      const notificationChannelTemplate = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(notificationChannelTemplate).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a NotificationChannelTemplate', () => {
      const notificationChannelTemplate = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(notificationChannelTemplate).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a NotificationChannelTemplate', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of NotificationChannelTemplate', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a NotificationChannelTemplate', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addNotificationChannelTemplateToCollectionIfMissing', () => {
      it('should add a NotificationChannelTemplate to an empty array', () => {
        const notificationChannelTemplate: INotificationChannelTemplate = sampleWithRequiredData;
        expectedResult = service.addNotificationChannelTemplateToCollectionIfMissing([], notificationChannelTemplate);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(notificationChannelTemplate);
      });

      it('should not add a NotificationChannelTemplate to an array that contains it', () => {
        const notificationChannelTemplate: INotificationChannelTemplate = sampleWithRequiredData;
        const notificationChannelTemplateCollection: INotificationChannelTemplate[] = [
          {
            ...notificationChannelTemplate,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addNotificationChannelTemplateToCollectionIfMissing(
          notificationChannelTemplateCollection,
          notificationChannelTemplate,
        );
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a NotificationChannelTemplate to an array that doesn't contain it", () => {
        const notificationChannelTemplate: INotificationChannelTemplate = sampleWithRequiredData;
        const notificationChannelTemplateCollection: INotificationChannelTemplate[] = [sampleWithPartialData];
        expectedResult = service.addNotificationChannelTemplateToCollectionIfMissing(
          notificationChannelTemplateCollection,
          notificationChannelTemplate,
        );
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(notificationChannelTemplate);
      });

      it('should add only unique NotificationChannelTemplate to an array', () => {
        const notificationChannelTemplateArray: INotificationChannelTemplate[] = [
          sampleWithRequiredData,
          sampleWithPartialData,
          sampleWithFullData,
        ];
        const notificationChannelTemplateCollection: INotificationChannelTemplate[] = [sampleWithRequiredData];
        expectedResult = service.addNotificationChannelTemplateToCollectionIfMissing(
          notificationChannelTemplateCollection,
          ...notificationChannelTemplateArray,
        );
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const notificationChannelTemplate: INotificationChannelTemplate = sampleWithRequiredData;
        const notificationChannelTemplate2: INotificationChannelTemplate = sampleWithPartialData;
        expectedResult = service.addNotificationChannelTemplateToCollectionIfMissing(
          [],
          notificationChannelTemplate,
          notificationChannelTemplate2,
        );
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(notificationChannelTemplate);
        expect(expectedResult).toContain(notificationChannelTemplate2);
      });

      it('should accept null and undefined values', () => {
        const notificationChannelTemplate: INotificationChannelTemplate = sampleWithRequiredData;
        expectedResult = service.addNotificationChannelTemplateToCollectionIfMissing([], null, notificationChannelTemplate, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(notificationChannelTemplate);
      });

      it('should return initial array if no NotificationChannelTemplate is added', () => {
        const notificationChannelTemplateCollection: INotificationChannelTemplate[] = [sampleWithRequiredData];
        expectedResult = service.addNotificationChannelTemplateToCollectionIfMissing(
          notificationChannelTemplateCollection,
          undefined,
          null,
        );
        expect(expectedResult).toEqual(notificationChannelTemplateCollection);
      });
    });

    describe('compareNotificationChannelTemplate', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareNotificationChannelTemplate(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 25957 };
        const entity2 = null;

        const compareResult1 = service.compareNotificationChannelTemplate(entity1, entity2);
        const compareResult2 = service.compareNotificationChannelTemplate(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 25957 };
        const entity2 = { id: 21338 };

        const compareResult1 = service.compareNotificationChannelTemplate(entity1, entity2);
        const compareResult2 = service.compareNotificationChannelTemplate(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 25957 };
        const entity2 = { id: 25957 };

        const compareResult1 = service.compareNotificationChannelTemplate(entity1, entity2);
        const compareResult2 = service.compareNotificationChannelTemplate(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
