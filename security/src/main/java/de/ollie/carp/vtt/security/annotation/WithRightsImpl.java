package de.ollie.carp.vtt.security.annotation;

import de.ollie.carp.vtt.security.exception.NotAuthorizedException;
import jakarta.annotation.PostConstruct;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

@Aspect
@Configuration
public class WithRightsImpl {

	@PostConstruct
	void postConstruct() {
		System.out.println("\n\nWithRights activated");
	}

	@Before("@annotation(withRights)")
	public void before(JoinPoint joinPoint, WithRights withRights) {
		for (String right : withRights.value()) {
			if (hasRight(right)) {
				return;
			}
		}
		throw new NotAuthorizedException("User is not authorized (code: 4711)");
	}

	private boolean hasRight(String right) {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		for (GrantedAuthority grantedtAuthority : auth.getAuthorities()) {
			if (right.equals(grantedtAuthority.getAuthority())) {
				return true;
			}
		}
		return false;
	}
}
