package com.satoripop.service.impl;

import com.satoripop.domain.Customer;
import com.satoripop.repository.CustomerRepository;
import com.satoripop.repository.OrganizationRepository;
import com.satoripop.service.CustomerService;
import com.satoripop.service.dto.CustomerDTO;
import com.satoripop.service.mapper.CustomerMapper;
import jakarta.persistence.EntityNotFoundException;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.satoripop.domain.Customer}.
 */
@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private static final Logger LOG = LoggerFactory.getLogger(CustomerServiceImpl.class);

    private final CustomerRepository customerRepository;

    private final CustomerMapper customerMapper;

    private final OrganizationRepository organizationRepository;

    public CustomerServiceImpl(
        CustomerRepository customerRepository,
        CustomerMapper customerMapper,
        OrganizationRepository organizationRepository
    ) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
        this.organizationRepository = organizationRepository;
    }

    @Override
    public CustomerDTO save(CustomerDTO customerDTO) {
        LOG.debug("Request to save Customer : {}", customerDTO);
        Customer customer = customerMapper.toEntity(customerDTO);
        if (customerDTO.getOrganization() != null && customerDTO.getOrganization().getId() != null) {
            customer.setOrganization(
                organizationRepository
                    .findById(customerDTO.getOrganization().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Organization not found"))
            );
        }
        customer = customerRepository.save(customer);
        return customerMapper.toDto(customer);
    }

    @Override
    public CustomerDTO update(CustomerDTO customerDTO) {
        LOG.debug("Request to update Customer : {}", customerDTO);
        Customer customer = customerMapper.toEntity(customerDTO);
        customer = customerRepository.save(customer);
        return customerMapper.toDto(customer);
    }

    @Override
    public Optional<CustomerDTO> partialUpdate(CustomerDTO customerDTO) {
        LOG.debug("Request to partially update Customer : {}", customerDTO);

        return customerRepository
            .findById(customerDTO.getId())
            .map(existingCustomer -> {
                customerMapper.partialUpdate(existingCustomer, customerDTO);

                return existingCustomer;
            })
            .map(customerRepository::save)
            .map(customerMapper::toDto);
    }

    public Page<CustomerDTO> findAllWithEagerRelationships(Pageable pageable) {
        return customerRepository.findAllWithEagerRelationships(pageable).map(customerMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CustomerDTO> findOne(Long id) {
        LOG.debug("Request to get Customer : {}", id);
        return customerRepository.findOneWithEagerRelationships(id).map(customerMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Customer : {}", id);
        customerRepository.deleteById(id);
    }

    @Override
    public Optional<CustomerDTO> findByUserLogin(String login) {
        return customerRepository.findOneByUser_Login(login).map(customerMapper::toDto);
    }
}
