package com.personnel_finance.platform.persistence.repository;

import com.personnel_finance.platform.persistence.entity.BaseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.NoRepositoryBean;

/**
 * Base repository for all persistent entities.
 *
 * @param <T> entity type
 */
@NoRepositoryBean
public interface BaseRepository<T extends BaseEntity>
        extends JpaRepository<T, Long>,
        JpaSpecificationExecutor<T> {

}