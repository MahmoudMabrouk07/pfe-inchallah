import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IUser } from 'app/entities/user/user.model';
import { UserService } from 'app/entities/user/service/user.service';
import { IOrganization } from 'app/entities/organization/organization.model';
import { OrganizationService } from 'app/entities/organization/service/organization.service';
import { IAdministrator } from '../administrator.model';
import { AdministratorService } from '../service/administrator.service';
import { AdministratorFormService } from './administrator-form.service';

import { AdministratorUpdateComponent } from './administrator-update.component';

describe('Administrator Management Update Component', () => {
  let comp: AdministratorUpdateComponent;
  let fixture: ComponentFixture<AdministratorUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let administratorFormService: AdministratorFormService;
  let administratorService: AdministratorService;
  let userService: UserService;
  let organizationService: OrganizationService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [AdministratorUpdateComponent],
      providers: [
        provideHttpClient(),
        FormBuilder,
        {
          provide: ActivatedRoute,
          useValue: {
            params: from([{}]),
          },
        },
      ],
    })
      .overrideTemplate(AdministratorUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(AdministratorUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    administratorFormService = TestBed.inject(AdministratorFormService);
    administratorService = TestBed.inject(AdministratorService);
    userService = TestBed.inject(UserService);
    organizationService = TestBed.inject(OrganizationService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call User query and add missing value', () => {
      const administrator: IAdministrator = { id: 5842 };
      const user: IUser = { id: '1344246c-16a7-46d1-bb61-2043f965c8d5' };
      administrator.user = user;

      const userCollection: IUser[] = [{ id: '1344246c-16a7-46d1-bb61-2043f965c8d5' }];
      jest.spyOn(userService, 'query').mockReturnValue(of(new HttpResponse({ body: userCollection })));
      const additionalUsers = [user];
      const expectedCollection: IUser[] = [...additionalUsers, ...userCollection];
      jest.spyOn(userService, 'addUserToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ administrator });
      comp.ngOnInit();

      expect(userService.query).toHaveBeenCalled();
      expect(userService.addUserToCollectionIfMissing).toHaveBeenCalledWith(
        userCollection,
        ...additionalUsers.map(expect.objectContaining),
      );
      expect(comp.usersSharedCollection).toEqual(expectedCollection);
    });

    it('should call Organization query and add missing value', () => {
      const administrator: IAdministrator = { id: 5842 };
      const organization: IOrganization = { id: 15986 };
      administrator.organization = organization;

      const organizationCollection: IOrganization[] = [{ id: 15986 }];
      jest.spyOn(organizationService, 'query').mockReturnValue(of(new HttpResponse({ body: organizationCollection })));
      const additionalOrganizations = [organization];
      const expectedCollection: IOrganization[] = [...additionalOrganizations, ...organizationCollection];
      jest.spyOn(organizationService, 'addOrganizationToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ administrator });
      comp.ngOnInit();

      expect(organizationService.query).toHaveBeenCalled();
      expect(organizationService.addOrganizationToCollectionIfMissing).toHaveBeenCalledWith(
        organizationCollection,
        ...additionalOrganizations.map(expect.objectContaining),
      );
      expect(comp.organizationsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const administrator: IAdministrator = { id: 5842 };
      const user: IUser = { id: '1344246c-16a7-46d1-bb61-2043f965c8d5' };
      administrator.user = user;
      const organization: IOrganization = { id: 15986 };
      administrator.organization = organization;

      activatedRoute.data = of({ administrator });
      comp.ngOnInit();

      expect(comp.usersSharedCollection).toContainEqual(user);
      expect(comp.organizationsSharedCollection).toContainEqual(organization);
      expect(comp.administrator).toEqual(administrator);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAdministrator>>();
      const administrator = { id: 5636 };
      jest.spyOn(administratorFormService, 'getAdministrator').mockReturnValue(administrator);
      jest.spyOn(administratorService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ administrator });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: administrator }));
      saveSubject.complete();

      // THEN
      expect(administratorFormService.getAdministrator).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(administratorService.update).toHaveBeenCalledWith(expect.objectContaining(administrator));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAdministrator>>();
      const administrator = { id: 5636 };
      jest.spyOn(administratorFormService, 'getAdministrator').mockReturnValue({ id: null });
      jest.spyOn(administratorService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ administrator: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: administrator }));
      saveSubject.complete();

      // THEN
      expect(administratorFormService.getAdministrator).toHaveBeenCalled();
      expect(administratorService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IAdministrator>>();
      const administrator = { id: 5636 };
      jest.spyOn(administratorService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ administrator });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(administratorService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareUser', () => {
      it('should forward to userService', () => {
        const entity = { id: '1344246c-16a7-46d1-bb61-2043f965c8d5' };
        const entity2 = { id: '1e61df13-b2d3-459d-875e-5607a4ccdbdb' };
        jest.spyOn(userService, 'compareUser');
        comp.compareUser(entity, entity2);
        expect(userService.compareUser).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareOrganization', () => {
      it('should forward to organizationService', () => {
        const entity = { id: 15986 };
        const entity2 = { id: 21219 };
        jest.spyOn(organizationService, 'compareOrganization');
        comp.compareOrganization(entity, entity2);
        expect(organizationService.compareOrganization).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
