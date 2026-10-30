package com.aslistay.publicapi.rest.internal.jaxrs.application;

import jakarta.ws.rs.core.Application;

import org.osgi.service.component.annotations.Component;

/**
 * Guest allowlist JAX-RS application for AsliStay public APIs.
 *
 * @author code.papu
 */
@Component(
	property = {
		"auth.verifier.auth.verifier.BasicAuthHeaderAuthVerifier.urls.includes=*",
		"auth.verifier.auth.verifier.PortalSessionAuthVerifier.check.csrf.token=false",
		"auth.verifier.auth.verifier.PortalSessionAuthVerifier.urls.includes=*",
		"auth.verifier.guest.allowed=true",
		"liferay.jackson=false",
		"oauth2.scopechecker.type=none",
		"osgi.jaxrs.application.base=/aslistay-public",
		"osgi.jaxrs.extension.select=(osgi.jaxrs.name=Liferay.Vulcan)",
		"osgi.jaxrs.name=Liferay.AsliStay.Public.REST"
	},
	service = Application.class
)
public class AsliStayPublicRESTApplication extends Application {
}
