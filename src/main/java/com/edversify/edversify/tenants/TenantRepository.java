package com.edversify.edversify.tenants;

import com.edversify.edversify.domain.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TenantRepository extends JpaRepository<Tenant, String> {}
