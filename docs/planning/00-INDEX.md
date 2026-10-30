# AsliStay — Planning Pack

**Brand (locked):** **AsliStay** — *Real homes. Verified owners.*  
**Product root:** `/Users/dox/Downloads/AsliStay/` (IOCL-shaped)  
**Architecture (locked):** Liferay DXP + **segregated Vulcan REST modules** (Peopleboards *patterns*, not one mega-rest).  
**Workspace:** `workspaces/aslistay-workspace/`  
**Rules:** `../../.cursor/rules/aslistay-*.mdc`

## Documents

| # | Doc | Purpose |
|---|-----|---------|
| 01 | [Product vision](01-PRODUCT-VISION.md) | Problem, users, promise |
| 02 | [City expansion](02-CITY-EXPANSION.md) | Mumbai, Delhi NCR, Bhubaneswar |
| 03 | [Open-source reuse](03-OPEN-SOURCE-REUSE.md) | Peopleboards patterns + OSM |
| 04 | [Tech architecture](04-TECH-ARCHITECTURE.md) | Multi-REST + SPA + OSM + mobile |
| 05 | [Trust](05-TRUST-VERIFICATION.md) | Verify-then-publish |
| 06 | [Roadmap](06-ROADMAP-MVP.md) | Phases |
| 07 | [Open decisions](07-OPEN-DECISIONS.md) | Remaining choices |
| 08 | [Stack & speed](08-STACK-AND-SPEED.md) | Fast ship on Liferay |
| 09 | [Naming](09-NAMING-AND-DOMAINS.md) | AsliStay domains |
| 10 | [Workspace plan](10-LIFERAY-WORKSPACE-PLAN.md) | Modules / CX map |

## Hard rules

1. Live listing ⇒ verified.  
2. OSM for core maps.  
3. Clients → `/o/aslistay-<service>/v1.0/...` only — never `/o/c/*`.  
4. **One REST module pair per service** (`aslistay-rest-modules.mdc`).  
5. AuthZ on the owning API.  
6. Do not copy Peopleboards product Objects.  

## Next

1. Buy `aslistay.com` + `aslistay.in`.  
2. Open this folder as a Cursor workspace (or multi-root with IOCL).  
3. Compile/deploy platform ready endpoints.  
4. Scaffold `aslistay-portal-app` + OSM map.  
