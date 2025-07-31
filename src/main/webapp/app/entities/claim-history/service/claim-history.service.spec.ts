import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IClaimHistory } from '../claim-history.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../claim-history.test-samples';

import { ClaimHistoryService, RestClaimHistory } from './claim-history.service';

const requireRestSample: RestClaimHistory = {
  ...sampleWithRequiredData,
  modificationDate: sampleWithRequiredData.modificationDate?.toJSON(),
};

describe('ClaimHistory Service', () => {
  let service: ClaimHistoryService;
  let httpMock: HttpTestingController;
  let expectedResult: IClaimHistory | IClaimHistory[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(ClaimHistoryService);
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

    it('should create a ClaimHistory', () => {
      const claimHistory = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(claimHistory).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a ClaimHistory', () => {
      const claimHistory = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(claimHistory).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a ClaimHistory', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of ClaimHistory', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a ClaimHistory', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addClaimHistoryToCollectionIfMissing', () => {
      it('should add a ClaimHistory to an empty array', () => {
        const claimHistory: IClaimHistory = sampleWithRequiredData;
        expectedResult = service.addClaimHistoryToCollectionIfMissing([], claimHistory);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(claimHistory);
      });

      it('should not add a ClaimHistory to an array that contains it', () => {
        const claimHistory: IClaimHistory = sampleWithRequiredData;
        const claimHistoryCollection: IClaimHistory[] = [
          {
            ...claimHistory,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addClaimHistoryToCollectionIfMissing(claimHistoryCollection, claimHistory);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a ClaimHistory to an array that doesn't contain it", () => {
        const claimHistory: IClaimHistory = sampleWithRequiredData;
        const claimHistoryCollection: IClaimHistory[] = [sampleWithPartialData];
        expectedResult = service.addClaimHistoryToCollectionIfMissing(claimHistoryCollection, claimHistory);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(claimHistory);
      });

      it('should add only unique ClaimHistory to an array', () => {
        const claimHistoryArray: IClaimHistory[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const claimHistoryCollection: IClaimHistory[] = [sampleWithRequiredData];
        expectedResult = service.addClaimHistoryToCollectionIfMissing(claimHistoryCollection, ...claimHistoryArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const claimHistory: IClaimHistory = sampleWithRequiredData;
        const claimHistory2: IClaimHistory = sampleWithPartialData;
        expectedResult = service.addClaimHistoryToCollectionIfMissing([], claimHistory, claimHistory2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(claimHistory);
        expect(expectedResult).toContain(claimHistory2);
      });

      it('should accept null and undefined values', () => {
        const claimHistory: IClaimHistory = sampleWithRequiredData;
        expectedResult = service.addClaimHistoryToCollectionIfMissing([], null, claimHistory, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(claimHistory);
      });

      it('should return initial array if no ClaimHistory is added', () => {
        const claimHistoryCollection: IClaimHistory[] = [sampleWithRequiredData];
        expectedResult = service.addClaimHistoryToCollectionIfMissing(claimHistoryCollection, undefined, null);
        expect(expectedResult).toEqual(claimHistoryCollection);
      });
    });

    describe('compareClaimHistory', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareClaimHistory(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 15108 };
        const entity2 = null;

        const compareResult1 = service.compareClaimHistory(entity1, entity2);
        const compareResult2 = service.compareClaimHistory(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 15108 };
        const entity2 = { id: 1351 };

        const compareResult1 = service.compareClaimHistory(entity1, entity2);
        const compareResult2 = service.compareClaimHistory(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 15108 };
        const entity2 = { id: 15108 };

        const compareResult1 = service.compareClaimHistory(entity1, entity2);
        const compareResult2 = service.compareClaimHistory(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
