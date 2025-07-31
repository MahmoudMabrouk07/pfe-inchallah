import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { INotificationChannel } from '../notification-channel.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../notification-channel.test-samples';

import { NotificationChannelService } from './notification-channel.service';

const requireRestSample: INotificationChannel = {
  ...sampleWithRequiredData,
};

describe('NotificationChannel Service', () => {
  let service: NotificationChannelService;
  let httpMock: HttpTestingController;
  let expectedResult: INotificationChannel | INotificationChannel[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(NotificationChannelService);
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

    it('should create a NotificationChannel', () => {
      const notificationChannel = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(notificationChannel).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a NotificationChannel', () => {
      const notificationChannel = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(notificationChannel).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a NotificationChannel', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of NotificationChannel', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a NotificationChannel', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addNotificationChannelToCollectionIfMissing', () => {
      it('should add a NotificationChannel to an empty array', () => {
        const notificationChannel: INotificationChannel = sampleWithRequiredData;
        expectedResult = service.addNotificationChannelToCollectionIfMissing([], notificationChannel);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(notificationChannel);
      });

      it('should not add a NotificationChannel to an array that contains it', () => {
        const notificationChannel: INotificationChannel = sampleWithRequiredData;
        const notificationChannelCollection: INotificationChannel[] = [
          {
            ...notificationChannel,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addNotificationChannelToCollectionIfMissing(notificationChannelCollection, notificationChannel);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a NotificationChannel to an array that doesn't contain it", () => {
        const notificationChannel: INotificationChannel = sampleWithRequiredData;
        const notificationChannelCollection: INotificationChannel[] = [sampleWithPartialData];
        expectedResult = service.addNotificationChannelToCollectionIfMissing(notificationChannelCollection, notificationChannel);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(notificationChannel);
      });

      it('should add only unique NotificationChannel to an array', () => {
        const notificationChannelArray: INotificationChannel[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const notificationChannelCollection: INotificationChannel[] = [sampleWithRequiredData];
        expectedResult = service.addNotificationChannelToCollectionIfMissing(notificationChannelCollection, ...notificationChannelArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const notificationChannel: INotificationChannel = sampleWithRequiredData;
        const notificationChannel2: INotificationChannel = sampleWithPartialData;
        expectedResult = service.addNotificationChannelToCollectionIfMissing([], notificationChannel, notificationChannel2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(notificationChannel);
        expect(expectedResult).toContain(notificationChannel2);
      });

      it('should accept null and undefined values', () => {
        const notificationChannel: INotificationChannel = sampleWithRequiredData;
        expectedResult = service.addNotificationChannelToCollectionIfMissing([], null, notificationChannel, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(notificationChannel);
      });

      it('should return initial array if no NotificationChannel is added', () => {
        const notificationChannelCollection: INotificationChannel[] = [sampleWithRequiredData];
        expectedResult = service.addNotificationChannelToCollectionIfMissing(notificationChannelCollection, undefined, null);
        expect(expectedResult).toEqual(notificationChannelCollection);
      });
    });

    describe('compareNotificationChannel', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareNotificationChannel(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 11605 };
        const entity2 = null;

        const compareResult1 = service.compareNotificationChannel(entity1, entity2);
        const compareResult2 = service.compareNotificationChannel(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 11605 };
        const entity2 = { id: 4406 };

        const compareResult1 = service.compareNotificationChannel(entity1, entity2);
        const compareResult2 = service.compareNotificationChannel(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 11605 };
        const entity2 = { id: 11605 };

        const compareResult1 = service.compareNotificationChannel(entity1, entity2);
        const compareResult2 = service.compareNotificationChannel(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
