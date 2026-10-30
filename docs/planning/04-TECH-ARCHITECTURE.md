# 04 — Tech architecture (AsliStay × multi-REST)

## Locked direction

AsliStay runs on **Liferay DXP** using Peopleboards **patterns**, with one critical difference:

| Peopleboards | AsliStay |
|--------------|----------|
| One `/o/peopleboards-rest` + internal catalogs | **Many** `/o/aslistay-<service>` modules |
| Mega `peopleboards-rest-impl` | `aslistay-rest-<service>-api/impl` per domain |
| React CE portal-app | `aslistay-portal-app` |
| Objects folders `Peopleboards-*` | **`AsliStay-RENTALS`** |
| AuthZ on API; no browser `/o/c/*` | Same |
| Java 21 + OSGi + Page / Problem | Same |

Rule source: `.cursor/rules/aslistay-rest-modules.mdc`.

## Picture

```text
Seeker / Owner / TrustOps
   │  React CE + Flutter/PWA
   ▼
Liferay DXP
   ├── /o/aslistay-platform/v1.0
   ├── /o/aslistay-listings/v1.0
   ├── /o/aslistay-trust/v1.0
   ├── /o/aslistay-geo/v1.0
   ├── /o/aslistay-chat/v1.0
   ├── /o/aslistay-identity/v1.0
   ├── /o/aslistay-public/v1.0     (guest allowlist)
   ├── aslistay-rest-common        (no JAX-RS app)
   ├── aslistay-portal-app
   ├── Objects / DL / Kaleo
   └── OSM (tiles / Nominatim / OSRM)
```

## Service ownership

| Service | Owns |
|---------|------|
| platform | ready, access catalog, feature flags |
| listings | listing CRUD, auth search, favorites |
| trust | review, approve, reports, Kaleo bridge |
| geo | cities, localities, commute |
| chat | threads, messages |
| identity | /me, KYC |
| public | LIVE guest search, OTP start |

## Security

- UI hide ≠ security; 403 twin in **owning** module.  
- Trust approve **only** on trust module.  
- Guest **only** on public module.  

## Mobile

PWA first → Flutter on the **same multi-base** REST map.

## Repo layout

See product root `/Users/dox/Downloads/AsliStay/` and `10-LIFERAY-WORKSPACE-PLAN.md`.
