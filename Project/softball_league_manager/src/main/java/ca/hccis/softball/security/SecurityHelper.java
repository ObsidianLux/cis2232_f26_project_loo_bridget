package ca.hccis.softball.security;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

@Component("securityHelper")
public class SecurityHelper {
    public boolean hasAllowedEmail(Jwt jwt) {
        String email = jwt.getClaimAsString("email");
        return email != null && email.endsWith(".com");
    }
}
