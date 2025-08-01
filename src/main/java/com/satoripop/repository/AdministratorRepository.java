package com.satoripop.repository;

import com.satoripop.domain.Administrator;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Administrator entity.
 */
@Repository
public interface AdministratorRepository extends JpaRepository<Administrator, Long>, JpaSpecificationExecutor<Administrator> {
    boolean existsByEmail(String email);

    default Optional<Administrator> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Administrator> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Administrator> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select administrator from Administrator administrator left join fetch administrator.user",
        countQuery = "select count(administrator) from Administrator administrator"
    )
    Page<Administrator> findAllWithToOneRelationships(Pageable pageable);

    @Query("select administrator from Administrator administrator left join fetch administrator.user")
    List<Administrator> findAllWithToOneRelationships();

    @Query("select administrator from Administrator administrator left join fetch administrator.user where administrator.id =:id")
    Optional<Administrator> findOneWithToOneRelationships(@Param("id") Long id);
}
