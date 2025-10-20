package org.evm.security;

import org.springframework.stereotype.Component;

/**
 * Simple bean that exposes role names for use in SpEL (e.g. @PreAuthorize("hasAnyRole(@roles.Admin, @roles.DealerManager)"))
 * <p>
 * Usage in controller security annotations:
 *
 * @PreAuthorize("hasAnyRole(@roles.Admin, @roles.DealerManager)")
 * permitAll() public to everyone (including unauthenticated)
 * "isAuthenticated()" to require login.
 * <p>
 * Keep role values without the "ROLE_" prefix so they work with Spring Security's hasRole/hasAnyRole.
 */
@Component("roles")
public class Roles {

    // core roles used in the project
    public final String Admin = "ADMIN";
    public final String DealerManager = "DEALER_MANAGER";
    public final String DealerStaff = "DEALER_STAFF";
    public final String EvmStaff = "EVM_STAFF"; // referenced in some docs

    // you can add more roles here as needed

}

