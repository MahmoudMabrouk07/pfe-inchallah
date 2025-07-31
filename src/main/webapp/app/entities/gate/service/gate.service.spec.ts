import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IGate } from '../gate.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../gate.test-samples';

import { GateService } from './gate.service';

const requireRestSample: IGate = {
  ...sampleWithRequiredData,
};

describe('Gate Service', () => {
  let service: GateService;
  let httpMock: HttpTestingController;
  let expectedResult: IGate | IGate[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(GateService);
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

    it('should create a Gate', () => {
      const gate = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(gate).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Gate', () => {
      const gate = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(gate).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Gate', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Gate', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Gate', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addGateToCollectionIfMissing', () => {
      it('should add a Gate to an empty array', () => {
        const gate: IGate = sampleWithRequiredData;
        expectedResult = service.addGateToCollectionIfMissing([], gate);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(gate);
      });

      it('should not add a Gate to an array that contains it', () => {
        const gate: IGate = sampleWithRequiredData;
        const gateCollection: IGate[] = [
          {
            ...gate,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addGateToCollectionIfMissing(gateCollection, gate);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Gate to an array that doesn't contain it", () => {
        const gate: IGate = sampleWithRequiredData;
        const gateCollection: IGate[] = [sampleWithPartialData];
        expectedResult = service.addGateToCollectionIfMissing(gateCollection, gate);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(gate);
      });

      it('should add only unique Gate to an array', () => {
        const gateArray: IGate[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const gateCollection: IGate[] = [sampleWithRequiredData];
        expectedResult = service.addGateToCollectionIfMissing(gateCollection, ...gateArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const gate: IGate = sampleWithRequiredData;
        const gate2: IGate = sampleWithPartialData;
        expectedResult = service.addGateToCollectionIfMissing([], gate, gate2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(gate);
        expect(expectedResult).toContain(gate2);
      });

      it('should accept null and undefined values', () => {
        const gate: IGate = sampleWithRequiredData;
        expectedResult = service.addGateToCollectionIfMissing([], null, gate, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(gate);
      });

      it('should return initial array if no Gate is added', () => {
        const gateCollection: IGate[] = [sampleWithRequiredData];
        expectedResult = service.addGateToCollectionIfMissing(gateCollection, undefined, null);
        expect(expectedResult).toEqual(gateCollection);
      });
    });

    describe('compareGate', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareGate(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 30952 };
        const entity2 = null;

        const compareResult1 = service.compareGate(entity1, entity2);
        const compareResult2 = service.compareGate(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 30952 };
        const entity2 = { id: 29499 };

        const compareResult1 = service.compareGate(entity1, entity2);
        const compareResult2 = service.compareGate(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 30952 };
        const entity2 = { id: 30952 };

        const compareResult1 = service.compareGate(entity1, entity2);
        const compareResult2 = service.compareGate(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
