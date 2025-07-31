import { TestBed } from '@angular/core/testing';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideHttpClient } from '@angular/common/http';

import { IAdministrator } from '../administrator.model';
import { sampleWithFullData, sampleWithNewData, sampleWithPartialData, sampleWithRequiredData } from '../administrator.test-samples';

import { AdministratorService } from './administrator.service';

const requireRestSample: IAdministrator = {
  ...sampleWithRequiredData,
};

describe('Administrator Service', () => {
  let service: AdministratorService;
  let httpMock: HttpTestingController;
  let expectedResult: IAdministrator | IAdministrator[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    expectedResult = null;
    service = TestBed.inject(AdministratorService);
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

    it('should create a Administrator', () => {
      const administrator = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(administrator).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a Administrator', () => {
      const administrator = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(administrator).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a Administrator', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of Administrator', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a Administrator', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addAdministratorToCollectionIfMissing', () => {
      it('should add a Administrator to an empty array', () => {
        const administrator: IAdministrator = sampleWithRequiredData;
        expectedResult = service.addAdministratorToCollectionIfMissing([], administrator);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(administrator);
      });

      it('should not add a Administrator to an array that contains it', () => {
        const administrator: IAdministrator = sampleWithRequiredData;
        const administratorCollection: IAdministrator[] = [
          {
            ...administrator,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addAdministratorToCollectionIfMissing(administratorCollection, administrator);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a Administrator to an array that doesn't contain it", () => {
        const administrator: IAdministrator = sampleWithRequiredData;
        const administratorCollection: IAdministrator[] = [sampleWithPartialData];
        expectedResult = service.addAdministratorToCollectionIfMissing(administratorCollection, administrator);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(administrator);
      });

      it('should add only unique Administrator to an array', () => {
        const administratorArray: IAdministrator[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const administratorCollection: IAdministrator[] = [sampleWithRequiredData];
        expectedResult = service.addAdministratorToCollectionIfMissing(administratorCollection, ...administratorArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const administrator: IAdministrator = sampleWithRequiredData;
        const administrator2: IAdministrator = sampleWithPartialData;
        expectedResult = service.addAdministratorToCollectionIfMissing([], administrator, administrator2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(administrator);
        expect(expectedResult).toContain(administrator2);
      });

      it('should accept null and undefined values', () => {
        const administrator: IAdministrator = sampleWithRequiredData;
        expectedResult = service.addAdministratorToCollectionIfMissing([], null, administrator, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(administrator);
      });

      it('should return initial array if no Administrator is added', () => {
        const administratorCollection: IAdministrator[] = [sampleWithRequiredData];
        expectedResult = service.addAdministratorToCollectionIfMissing(administratorCollection, undefined, null);
        expect(expectedResult).toEqual(administratorCollection);
      });
    });

    describe('compareAdministrator', () => {
      it('should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareAdministrator(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('should return false if one entity is null', () => {
        const entity1 = { id: 5636 };
        const entity2 = null;

        const compareResult1 = service.compareAdministrator(entity1, entity2);
        const compareResult2 = service.compareAdministrator(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey differs', () => {
        const entity1 = { id: 5636 };
        const entity2 = { id: 5842 };

        const compareResult1 = service.compareAdministrator(entity1, entity2);
        const compareResult2 = service.compareAdministrator(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('should return false if primaryKey matches', () => {
        const entity1 = { id: 5636 };
        const entity2 = { id: 5636 };

        const compareResult1 = service.compareAdministrator(entity1, entity2);
        const compareResult2 = service.compareAdministrator(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
