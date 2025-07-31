import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IClaimNotification } from '../claim-notification.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../claim-notification.test-samples';

import { ClaimNotificationService, RestClaimNotification } from './claim-notification.service';

const requireRestSample: RestClaimNotification = {
  ...sampleWithRequiredData,
  sentDate: sampleWithRequiredData.sentDate?.toJSON(),
};

describe('ClaimNotification Service', () => {
  let service: ClaimNotificationService;
  let httpMock: HttpTestingController;
  let expectedResult: IClaimNotification | IClaimNotification[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(ClaimNotificationService);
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

    it('should create a ClaimNotification', () => {
      const claimNotification = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(claimNotification).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a ClaimNotification', () => {
      const claimNotification = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(claimNotification).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a ClaimNotification', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of ClaimNotification', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a ClaimNotification', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addClaimNotificationToCollectionIfMissing', () => {
      it('should add a ClaimNotification to an empty array', () => {
        const claimNotification: IClaimNotification = sampleWithRequiredData;
        expectedResult = service.addClaimNotificationToCollectionIfMissing([], claimNotification);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(claimNotification);
      });

      it('should not add a ClaimNotification to an array that contains it', () => {
        const claimNotification: IClaimNotification = sampleWithRequiredData;
        const claimNotificationCollection: IClaimNotification[] = [
          {
            ...claimNotification,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addClaimNotificationToCollectionIfMissing(claimNotificationCollection, claimNotification);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a ClaimNotification to an array that doesn't contain it", () => {
        const claimNotification: IClaimNotification = sampleWithRequiredData;
        const claimNotificationCollection: IClaimNotification[] = [sampleWithPartialData];
        expectedResult = service.addClaimNotificationToCollectionIfMissing(claimNotificationCollection, claimNotification);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(claimNotification);
      });

      it('should add only unique ClaimNotification to an array', () => {
        const claimNotificationArray: IClaimNotification[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const claimNotificationCollection: IClaimNotification[] = [sampleWithRequiredData];
        expectedResult = service.addClaimNotificationToCollectionIfMissing(claimNotificationCollection, ...claimNotificationArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const claimNotification: IClaimNotification = sampleWithRequiredData;
        const claimNotification2: IClaimNotification = sampleWithPartialData;
        expectedResult = service.addClaimNotificationToCollectionIfMissing([], claimNotification, claimNotification2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(claimNotification);
        expect(expectedResult).toContain(claimNotification2);
      });

      it('should accept null and undefined values', () => {
        const claimNotification: IClaimNotification = sampleWithRequiredData;
        expectedResult = service.addClaimNotificationToCollectionIfMissing([], null, claimNotification, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(claimNotification);
      });

      it('should return initial array if no ClaimNotification is added', () => {
        const claimNotificationCollection: IClaimNotification[] = [sampleWithRequiredData];
        expectedResult = service.addClaimNotificationToCollectionIfMissing(claimNotificationCollection, undefined, null);
        expect(expectedResult).toEqual(claimNotificationCollection);
      });
    });

    describe('compareClaimNotification', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareClaimNotification(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 13124 };
        const entity2 = null;

        const compareResult1 = service.compareClaimNotification(entity1, entity2);
        const compareResult2 = service.compareClaimNotification(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 13124 };
        const entity2 = { id: 26064 };

        const compareResult1 = service.compareClaimNotification(entity1, entity2);
        const compareResult2 = service.compareClaimNotification(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 13124 };
        const entity2 = { id: 13124 };

        const compareResult1 = service.compareClaimNotification(entity1, entity2);
        const compareResult2 = service.compareClaimNotification(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
