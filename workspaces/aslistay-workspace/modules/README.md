# AsliStay OSGi modules

Segregated Vulcan REST — see repo `.cursor/rules/aslistay-rest-modules.mdc`.

| Module | Job |
|--------|-----|
| `aslistay-rest-common` | Shared RoleKeys, Problem, AuthZ helpers (no JAX-RS app) |
| `aslistay-rest-*-api/impl` | One pair per service |
| `aslistay-site-setup-api` | Site RoleKeys for batches |

Public service Java packages use `com.aslistay.publicapi` (not `public`).
