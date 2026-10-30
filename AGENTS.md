# AsliStay agent instructions (mandatory)

**Source of truth:** `.cursor/rules/*.mdc`  
Agents **must Read the listed files before the first edit.** If a listed file cannot be read, **stop**.

Do not invent a parallel rule tree. When you add a constraint, add it under
`.cursor/rules/` and wire this loader in the same change.

**Brand:** AsliStay — *Real homes. Verified owners.*  
**Architecture:** Liferay DXP with **segregated Vulcan REST modules** (not one mega `peopleboards-rest`).  
**Product heart:** verify-then-publish (`aslistay-trust-publish.mdc`) + OSM maps.  
**Pattern reference:** `resource/peopleboards` — patterns only, never product Objects.

## Product workspace

| Path | Job |
|------|-----|
| `workspaces/aslistay-workspace/` | All AsliStay product code |
| `docs/planning/` | Planning pack |
| `docs/product/` | Product truth (fill as we build) |
| `docs/technical/` | Architecture / data-model |
| `resource/peopleboards` | Pattern reference only |
| `liferay-dxp` | Shared local DXP bundle (symlink) |

## Mandatory — read now (always-on)

1. `.cursor/rules/aslistay-rules-strict.mdc`
2. `.cursor/rules/aslistay-engineering-standard.mdc`
3. `.cursor/rules/aslistay-rest-modules.mdc`
4. `.cursor/rules/aslistay-trust-publish.mdc`
5. `.cursor/rules/aslistay-security-authz.mdc`
6. `.cursor/rules/aslistay-security-performance.mdc`
7. `.cursor/rules/aslistay-no-hardcoded-authz.mdc`
8. `.cursor/rules/aslistay-wire-constants.mdc`
9. `.cursor/rules/aslistay-liferay-reuse.mdc`
10. `.cursor/rules/aslistay-code-style.mdc`
11. `.cursor/rules/aslistay-java21.mdc`
12. `.cursor/rules/aslistay-semgrep.mdc`
13. `.cursor/rules/aslistay-reference-resources.mdc`
14. `.cursor/rules/aslistay-liferay-dxp-reference.mdc`
15. `.cursor/rules/aslistay-dev-speed.mdc` (TEMP — process relax only; Off = `alwaysApply: false`)

Every `.mdc` is a **hard constraint**. Stricter rule wins — except DEV SPEED may
defer listed **process** items. Planning/product docs win on *what*; rules win on *how*.

## Read when those paths are in the change

| Surface | Also read |
|---------|-----------|
| `**/aslistay-rest-*-*/**`, OpenAPI, SPA `features/**/api/**`, `postman/**` | `aslistay-vulcan-rest.mdc` + `aslistay-postman-api.mdc` + `aslistay-rest-modules.mdc` |
| `**/aslistay-portal-app/**` | `aslistay-frontend-architecture.mdc` + `aslistay-ui-ux.mdc` |
| Map / geo / discover / public LIVE search | `aslistay-maps-osm.mdc` |
| `resource/peopleboards/**` | That repo’s `AGENTS.md` + rules (read-only patterns) |

## Hard locks

```text
✅ AuthZ on the API (per owning REST module)
✅ Verify-then-publish — LIVE only via trust + Kaleo
✅ Browser/mobile → /o/aslistay-<service>/v1.0/... only (not /o/c/*)
✅ One domain per aslistay-rest-<service>-api/impl pair
✅ OSM maps; Object folder AsliStay-RENTALS only
✅ Java 21 + Liferay/OSGi; hand-written ≤ 8000 lines
✅ Wire tokens via RoleKeys / *Wire / *Fields; fail-closed LIVE
❌ Single mega aslistay-rest / /o/aslistay-rest
❌ Nest/Spring product API; Google Maps as default; Peabo
❌ Copy Peopleboards HRMS/Boards/Mail product
❌ Put AsliStay code in IOCL iocl-*-workspace
❌ UI-only AuthZ; secrets in SPA; publish-then-report
```

## Git

Commit only when the user asks. Do not push unless asked. Do not skip format /
Semgrep hooks when they are wired.
