import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpResponse, provideHttpClient } from '@angular/common/http';
import { FormBuilder } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { Subject, from, of } from 'rxjs';

import { IClaim } from 'app/entities/claim/claim.model';
import { ClaimService } from 'app/entities/claim/service/claim.service';
import { ICustomer } from 'app/entities/customer/customer.model';
import { CustomerService } from 'app/entities/customer/service/customer.service';
import { IAgent } from 'app/entities/agent/agent.model';
import { AgentService } from 'app/entities/agent/service/agent.service';
import { IAdministrator } from 'app/entities/administrator/administrator.model';
import { AdministratorService } from 'app/entities/administrator/service/administrator.service';
import { IClaimNotification } from '../claim-notification.model';
import { ClaimNotificationService } from '../service/claim-notification.service';
import { ClaimNotificationFormService } from './claim-notification-form.service';

import { ClaimNotificationUpdateComponent } from './claim-notification-update.component';

describe('ClaimNotification Management Update Component', () => {
  let comp: ClaimNotificationUpdateComponent;
  let fixture: ComponentFixture<ClaimNotificationUpdateComponent>;
  let activatedRoute: ActivatedRoute;
  let claimNotificationFormService: ClaimNotificationFormService;
  let claimNotificationService: ClaimNotificationService;
  let claimService: ClaimService;
  let customerService: CustomerService;
  let agentService: AgentService;
  let administratorService: AdministratorService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [ClaimNotificationUpdateComponent],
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
      .overrideTemplate(ClaimNotificationUpdateComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(ClaimNotificationUpdateComponent);
    activatedRoute = TestBed.inject(ActivatedRoute);
    claimNotificationFormService = TestBed.inject(ClaimNotificationFormService);
    claimNotificationService = TestBed.inject(ClaimNotificationService);
    claimService = TestBed.inject(ClaimService);
    customerService = TestBed.inject(CustomerService);
    agentService = TestBed.inject(AgentService);
    administratorService = TestBed.inject(AdministratorService);

    comp = fixture.componentInstance;
  });

  describe('ngOnInit', () => {
    it('should call Claim query and add missing value', () => {
      const claimNotification: IClaimNotification = { id: 26064 };
      const claim: IClaim = { id: 19124 };
      claimNotification.claim = claim;

      const claimCollection: IClaim[] = [{ id: 19124 }];
      jest.spyOn(claimService, 'query').mockReturnValue(of(new HttpResponse({ body: claimCollection })));
      const additionalClaims = [claim];
      const expectedCollection: IClaim[] = [...additionalClaims, ...claimCollection];
      jest.spyOn(claimService, 'addClaimToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ claimNotification });
      comp.ngOnInit();

      expect(claimService.query).toHaveBeenCalled();
      expect(claimService.addClaimToCollectionIfMissing).toHaveBeenCalledWith(
        claimCollection,
        ...additionalClaims.map(expect.objectContaining),
      );
      expect(comp.claimsSharedCollection).toEqual(expectedCollection);
    });

    it('should call Customer query and add missing value', () => {
      const claimNotification: IClaimNotification = { id: 26064 };
      const customer: ICustomer = { id: 26915 };
      claimNotification.customer = customer;

      const customerCollection: ICustomer[] = [{ id: 26915 }];
      jest.spyOn(customerService, 'query').mockReturnValue(of(new HttpResponse({ body: customerCollection })));
      const additionalCustomers = [customer];
      const expectedCollection: ICustomer[] = [...additionalCustomers, ...customerCollection];
      jest.spyOn(customerService, 'addCustomerToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ claimNotification });
      comp.ngOnInit();

      expect(customerService.query).toHaveBeenCalled();
      expect(customerService.addCustomerToCollectionIfMissing).toHaveBeenCalledWith(
        customerCollection,
        ...additionalCustomers.map(expect.objectContaining),
      );
      expect(comp.customersSharedCollection).toEqual(expectedCollection);
    });

    it('should call Agent query and add missing value', () => {
      const claimNotification: IClaimNotification = { id: 26064 };
      const agent: IAgent = { id: 25235 };
      claimNotification.agent = agent;

      const agentCollection: IAgent[] = [{ id: 25235 }];
      jest.spyOn(agentService, 'query').mockReturnValue(of(new HttpResponse({ body: agentCollection })));
      const additionalAgents = [agent];
      const expectedCollection: IAgent[] = [...additionalAgents, ...agentCollection];
      jest.spyOn(agentService, 'addAgentToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ claimNotification });
      comp.ngOnInit();

      expect(agentService.query).toHaveBeenCalled();
      expect(agentService.addAgentToCollectionIfMissing).toHaveBeenCalledWith(
        agentCollection,
        ...additionalAgents.map(expect.objectContaining),
      );
      expect(comp.agentsSharedCollection).toEqual(expectedCollection);
    });

    it('should call Administrator query and add missing value', () => {
      const claimNotification: IClaimNotification = { id: 26064 };
      const administrator: IAdministrator = { id: 5636 };
      claimNotification.administrator = administrator;

      const administratorCollection: IAdministrator[] = [{ id: 5636 }];
      jest.spyOn(administratorService, 'query').mockReturnValue(of(new HttpResponse({ body: administratorCollection })));
      const additionalAdministrators = [administrator];
      const expectedCollection: IAdministrator[] = [...additionalAdministrators, ...administratorCollection];
      jest.spyOn(administratorService, 'addAdministratorToCollectionIfMissing').mockReturnValue(expectedCollection);

      activatedRoute.data = of({ claimNotification });
      comp.ngOnInit();

      expect(administratorService.query).toHaveBeenCalled();
      expect(administratorService.addAdministratorToCollectionIfMissing).toHaveBeenCalledWith(
        administratorCollection,
        ...additionalAdministrators.map(expect.objectContaining),
      );
      expect(comp.administratorsSharedCollection).toEqual(expectedCollection);
    });

    it('should update editForm', () => {
      const claimNotification: IClaimNotification = { id: 26064 };
      const claim: IClaim = { id: 19124 };
      claimNotification.claim = claim;
      const customer: ICustomer = { id: 26915 };
      claimNotification.customer = customer;
      const agent: IAgent = { id: 25235 };
      claimNotification.agent = agent;
      const administrator: IAdministrator = { id: 5636 };
      claimNotification.administrator = administrator;

      activatedRoute.data = of({ claimNotification });
      comp.ngOnInit();

      expect(comp.claimsSharedCollection).toContainEqual(claim);
      expect(comp.customersSharedCollection).toContainEqual(customer);
      expect(comp.agentsSharedCollection).toContainEqual(agent);
      expect(comp.administratorsSharedCollection).toContainEqual(administrator);
      expect(comp.claimNotification).toEqual(claimNotification);
    });
  });

  describe('save', () => {
    it('should call update service on save for existing entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IClaimNotification>>();
      const claimNotification = { id: 13124 };
      jest.spyOn(claimNotificationFormService, 'getClaimNotification').mockReturnValue(claimNotification);
      jest.spyOn(claimNotificationService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ claimNotification });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: claimNotification }));
      saveSubject.complete();

      // THEN
      expect(claimNotificationFormService.getClaimNotification).toHaveBeenCalled();
      expect(comp.previousState).toHaveBeenCalled();
      expect(claimNotificationService.update).toHaveBeenCalledWith(expect.objectContaining(claimNotification));
      expect(comp.isSaving).toEqual(false);
    });

    it('should call create service on save for new entity', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IClaimNotification>>();
      const claimNotification = { id: 13124 };
      jest.spyOn(claimNotificationFormService, 'getClaimNotification').mockReturnValue({ id: null });
      jest.spyOn(claimNotificationService, 'create').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ claimNotification: null });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.next(new HttpResponse({ body: claimNotification }));
      saveSubject.complete();

      // THEN
      expect(claimNotificationFormService.getClaimNotification).toHaveBeenCalled();
      expect(claimNotificationService.create).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).toHaveBeenCalled();
    });

    it('should set isSaving to false on error', () => {
      // GIVEN
      const saveSubject = new Subject<HttpResponse<IClaimNotification>>();
      const claimNotification = { id: 13124 };
      jest.spyOn(claimNotificationService, 'update').mockReturnValue(saveSubject);
      jest.spyOn(comp, 'previousState');
      activatedRoute.data = of({ claimNotification });
      comp.ngOnInit();

      // WHEN
      comp.save();
      expect(comp.isSaving).toEqual(true);
      saveSubject.error('This is an error!');

      // THEN
      expect(claimNotificationService.update).toHaveBeenCalled();
      expect(comp.isSaving).toEqual(false);
      expect(comp.previousState).not.toHaveBeenCalled();
    });
  });

  describe('Compare relationships', () => {
    describe('compareClaim', () => {
      it('should forward to claimService', () => {
        const entity = { id: 19124 };
        const entity2 = { id: 9987 };
        jest.spyOn(claimService, 'compareClaim');
        comp.compareClaim(entity, entity2);
        expect(claimService.compareClaim).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareCustomer', () => {
      it('should forward to customerService', () => {
        const entity = { id: 26915 };
        const entity2 = { id: 21032 };
        jest.spyOn(customerService, 'compareCustomer');
        comp.compareCustomer(entity, entity2);
        expect(customerService.compareCustomer).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareAgent', () => {
      it('should forward to agentService', () => {
        const entity = { id: 25235 };
        const entity2 = { id: 18913 };
        jest.spyOn(agentService, 'compareAgent');
        comp.compareAgent(entity, entity2);
        expect(agentService.compareAgent).toHaveBeenCalledWith(entity, entity2);
      });
    });

    describe('compareAdministrator', () => {
      it('should forward to administratorService', () => {
        const entity = { id: 5636 };
        const entity2 = { id: 5842 };
        jest.spyOn(administratorService, 'compareAdministrator');
        comp.compareAdministrator(entity, entity2);
        expect(administratorService.compareAdministrator).toHaveBeenCalledWith(entity, entity2);
      });
    });
  });
});
