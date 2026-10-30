package com.aslistay.chat.rest.internal.jaxrs.application;

import jakarta.ws.rs.core.Application;

import org.osgi.service.component.annotations.Component;

/**
 * JAX-RS application for AsliStay chat.
 *
 * @author code.papu
 */
@Component(
	property = {
		"auth.verifier.auth.verifier.BasicAuthHeaderAuthVerifier.urls.includes=*",
		"auth.verifier.auth.verifier.PortalSessionAuthVerifier.check.csrf.token=false",
		"auth.verifier.auth.verifier.PortalSessionAuthVerifier.urls.includes=*",
		"auth.verifier.guest.allowed=false",
		"liferay.jackson=false",
		"oauth2.scopechecker.type=none",
		"osgi.jaxrs.application.base=/aslistay-chat",
		"osgi.jaxrs.extension.select=(osgi.jaxrs.name=Liferay.Vulcan)",
		"osgi.jaxrs.name=Liferay.AsliStay.Chat.REST"
	},
	service = Application.class
)
public class AsliStayChatRESTApplication extends Application {
}
