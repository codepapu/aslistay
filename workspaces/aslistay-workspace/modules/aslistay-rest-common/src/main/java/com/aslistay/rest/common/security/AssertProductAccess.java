package com.aslistay.rest.common.security;

import com.aslistay.rest.common.problem.LocalApiException;

import com.liferay.portal.kernel.model.User;

/**
 * Shared AuthZ helpers — each REST service still owns its gates.
 *
 * @author code.papu
 */
public final class AssertProductAccess {

	public static void requireSignedIn(User user) {
		if ((user == null) || user.isGuestUser()) {
			throw new LocalApiException(
				401, "Unauthorized", "Sign in required.");
		}
	}

	private AssertProductAccess() {
	}

}
