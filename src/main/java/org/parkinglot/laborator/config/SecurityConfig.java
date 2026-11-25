package org.parkinglot.laborator.config;

import jakarta.annotation.security.DeclareRoles;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.security.enterprise.authentication.mechanism.http.FormAuthenticationMechanismDefinition;
import jakarta.security.enterprise.authentication.mechanism.http.LoginToContinue;
import jakarta.security.enterprise.identitystore.DatabaseIdentityStoreDefinition;

@DatabaseIdentityStoreDefinition(
        dataSourceLookup = "java:app/jdbc/ParkingLot",
        callerQuery = "SELECT password FROM user WHERE username = ?",
        groupsQuery = "SELECT usergroup FROM usergroups WHERE username = ?",     // Group Table / Group Name Col
        hashAlgorithm = SHA256Hash.class
)
@FormAuthenticationMechanismDefinition(
        loginToContinue = @LoginToContinue(
                loginPage = "/Login",
                errorPage = "/Login?error=true"
        )
)
@DeclareRoles({"READ_CARS", "WRITE_CARS", "READ_USERS", "WRITE_USERS"}) // your roles/groups
@ApplicationScoped
public class SecurityConfig {
}
