# 08 — Stack & speed (AsliStay on Liferay)

## Goal

Ship **fast** while staying on the **Peopleboards Liferay architecture** (durable, AuthZ-safe, hireable for this team).

## Locked stack

| Layer | Choice | Speed | Future safety |
|-------|--------|-------|---------------|
| Runtime | **Liferay DXP** (local bundle / shared like IOCL `liferay-dxp`) | Reuse Peopleboards workspace skills | Identity, Objects, Kaleo, DL built-in |
| API | **Vulcan REST** `aslistay-rest-api` + `impl` (Java 21 OSGi) | Catalog peel = Peopleboards velocity | Typed-root / Page / Problem; no Spring |
| Web UI | **React CE** `aslistay-portal-app` | Copy SPA folder patterns | Feature segregation ≤ 8000 lines |
| Mobile | **PWA first** → **Flutter** on same REST | Fast web; native when needed | One AuthZ surface |
| Data | Liferay **Objects** + **DL** + **ListType** | Batch deploys | Custom PostGIS search later behind REST |
| Workflow | **Kaleo** listing review | No custom WF engine | Audit-friendly |
| Maps | **OSM** + MapLibre / `flutter_map` | No Google bill | Tile URL swappable |
| Geocode / routing | Nominatim/Photon + OSRM | Docker compose | Self-host |
| Auth | Liferay User + phone OTP module | India UX | DigiLocker KYC plugin |
| Batches | lists → objects → roles → users → workflows → seed | Idempotent | Same as Peopleboards |
| Quality | Spotless + Prettier + Semgrep-style gate | Catch debt early | Match Peopleboards discipline |

## Speed tactics (without breaking architecture)

1. **Clone workspace skeleton** from Peopleboards layout (empty product — no HRMS Objects).  
2. **One vertical slice first:** City seed → Listing Object → `GET /listings` LIVE Page → React map+list.  
3. **DEV SPEED process** allowed for docs/Postman deferral; **never** relax AuthZ / no `/o/c/*` / verify-then-publish.  
4. **Steal UI map patterns** from Dwellio/Lemming; wire to Vulcan, not their backends.  
5. **City feature flags** in config Object / OCD — don’t fork code per city.  
6. **Trust queue = Kaleo + `/trust` catalog** from week 2 — not a retrofit.  

## Rejected (for AsliStay)

| Option | Why |
|--------|-----|
| NestJS / FastAPI as core API | Diverges from locked Peopleboards Liferay plan |
| Spring Boot BFF | Peopleboards archived this; avoid reintroducing |
| Supabase-only | Skips Liferay identity/Objects/Kaleo reuse |
| Liferay `/o/c/*` from browser | Forbidden pattern |
| Copying Peopleboards product domains | Wrong product; brand collision |

## 90-day shape (Liferay)

| Weeks | Focus |
|-------|-------|
| 1–2 | Workspace skeleton, rest-api/impl stub, portal-app shell, OSM map spike |
| 3–4 | Objects + picklists batches, City/Locality/Listing, RoleKeys |
| 5–6 | Owner create + proof upload + Kaleo under-review → LIVE |
| 7–8 | Discover search + map, relocate wizard, public LIVE search |
| 9–10 | Chat v1, reports, trust-ops UI, freshness job |
| 11–12 | Soft launch city #1, Flutter shell optional, SEO pages on Liferay |

## Decision lock

- Brand **AsliStay**  
- Architecture **Peopleboards-shaped Liferay**  
- Maps **OSM**  
- Mobile **PWA → Flutter on same REST**  
