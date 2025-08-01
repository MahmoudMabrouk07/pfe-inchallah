package com.satoripop.service.impl;

import com.satoripop.domain.Administrator;
import com.satoripop.domain.Organization;
import com.satoripop.repository.AdministratorRepository;
import com.satoripop.repository.OrganizationRepository;
import com.satoripop.service.AdministratorService;
import com.satoripop.service.dto.AdministratorDTO;
import com.satoripop.service.mapper.AdministratorMapper;
import com.satoripop.web.rest.errors.BadRequestAlertException;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.satoripop.domain.Administrator}.
 */
@Service
@Transactional
public class AdministratorServiceImpl implements AdministratorService {

    private static final Logger LOG = LoggerFactory.getLogger(AdministratorServiceImpl.class);

    private final AdministratorRepository administratorRepository;

    private final AdministratorMapper administratorMapper;

    private final OrganizationRepository organizationRepository;

    public AdministratorServiceImpl(
        AdministratorRepository administratorRepository,
        AdministratorMapper administratorMapper,
        OrganizationRepository organizationRepository
    ) {
        this.administratorRepository = administratorRepository;
        this.administratorMapper = administratorMapper;
        this.organizationRepository = organizationRepository;
    }

    @Override
    public AdministratorDTO save(AdministratorDTO administratorDTO) {
        LOG.debug("Request to save Administrator : {}", administratorDTO);

        // Vérifier si un administrateur existe déjà par e-mail
        if (administratorRepository.existsByEmail(administratorDTO.getEmail())) {
            throw new BadRequestAlertException("An administrator with this email already exists", "administrator", "emailexists");
        }

        // Extraire le domaine du courriel pour déterminer le nom de l'organisation
        String domainName = extractDomainName(administratorDTO.getEmail());

        // Vérifier si une organisation existe déjà avec ce domaine
        Optional<Organization> existingOrganization = organizationRepository.findByName(domainName);
        if (existingOrganization.isPresent()) {
            // Si une organisation existe déjà, retourner une erreur
            throw new BadRequestAlertException("An organization with this name already exists", "organization", "organizationexists");
        }

        // Créer une nouvelle organisation si elle n'existe pas dans la base
        Organization newOrganization = new Organization();
        newOrganization.setName(domainName);
        newOrganization.setType("Default Type");
        newOrganization.setAddress("Default Address");
        newOrganization.setPhoneNumber("Default Phone");
        Organization savedOrganization = organizationRepository.save(newOrganization);

        // Associer l'organisation à l'administrateur
        Administrator administrator = administratorMapper.toEntity(administratorDTO);
        administrator.setOrganization(savedOrganization);

        // Sauvegarder l'administrateur dans la base
        administrator = administratorRepository.save(administrator);

        // Retourner l'objet DTO
        return administratorMapper.toDto(administrator);
    }

    // Méthode pour extraire le domaine du courriel
    private String extractDomainName(String email) {
        if (email == null || !email.contains("@")) {
            throw new BadRequestAlertException("Invalid email format", "administrator", "invalidemail");
        }
        String domain = email.split("@")[1].split("\\.")[0]; // Extrait "michelin" de "admin@michelin.com"
        return capitalizeFirstLetter(domain);
    }

    // Méthode utilitaire pour capitaliser la première lettre
    private String capitalizeFirstLetter(String text) {
        if (text == null || text.isEmpty()) return text;
        return text.substring(0, 1).toUpperCase() + text.substring(1).toLowerCase();
    }

    @Override
    public AdministratorDTO update(AdministratorDTO administratorDTO) {
        LOG.debug("Request to update Administrator : {}", administratorDTO);
        Administrator administrator = administratorMapper.toEntity(administratorDTO);
        administrator = administratorRepository.save(administrator);
        return administratorMapper.toDto(administrator);
    }

    @Override
    public Optional<AdministratorDTO> partialUpdate(AdministratorDTO administratorDTO) {
        LOG.debug("Request to partially update Administrator : {}", administratorDTO);

        return administratorRepository
            .findById(administratorDTO.getId())
            .map(existingAdministrator -> {
                administratorMapper.partialUpdate(existingAdministrator, administratorDTO);

                return existingAdministrator;
            })
            .map(administratorRepository::save)
            .map(administratorMapper::toDto);
    }

    public Page<AdministratorDTO> findAllWithEagerRelationships(Pageable pageable) {
        return administratorRepository.findAllWithEagerRelationships(pageable).map(administratorMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AdministratorDTO> findOne(Long id) {
        LOG.debug("Request to get Administrator : {}", id);
        return administratorRepository.findOneWithEagerRelationships(id).map(administratorMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Administrator : {}", id);
        administratorRepository.deleteById(id);
    }
}
