# 03 — Open-source / pattern reuse (AsliStay)

## Verdict

| Source | Role for AsliStay |
|--------|-------------------|
| **Peopleboards** (`resource/peopleboards`) | **Primary architecture pattern** — Liferay workspace, Vulcan REST, React CE, batches, AuthZ, Java 21 OSGi |
| **liferay-cx-lab** | Sample CX types when needed |
| **codepapu** public repos | seo-sitemap ideas, ops console UX inspiration |
| **Lyfre / Peopleboards private** | Chat UX patterns if readable |
| **Lemming / Dwellio** | Map↔list UX only — **not** their backends |
| **OSM stack** | Tiles, geocode, routing |

## Peopleboards → AsliStay mapping

| Peopleboards piece | AsliStay piece |
|--------------------|----------------|
| `peopleboards-rest-*` | `aslistay-rest-*` |
| `peopleboards-portal-app` | `aslistay-portal-app` |
| `peopleboards-batch-*` | `aslistay-batch-*` |
| `Peopleboards-HRMS` etc. folders | **`AsliStay-RENTALS` only** |
| `/o/peopleboards-rest` | `/o/aslistay-<service>/v1.0` (multi) |
| HRMS/Boards/Mail catalogs | **New** `listings` / `trust` / `geo` / `chat` catalogs |
| Peabo | Out of scope |

```text
✅ Copy workspace shape, Vulcan envelope, AuthZ discipline, SPA folder rules
❌ Copy Objects, roles, demo users, branding, or Peabo
```

## codepapu GitHub (public)

| Repo | Reuse |
|------|-------|
| liferay-cx-lab | CX patterns |
| seo-sitemap | Locality SEO sitemap ideas |
| camunda-dxp | Optional inspiration only — prefer **Kaleo** for listing review |
| morphix / ops-console | Not core |

## External map / mobile UX

| Project | Use |
|---------|-----|
| Dwellio / Lemming marketplace | OSM map clustering, list sync UX |
| OpenFreeMap / Protomaps | Tiles |
| OSRM / Nominatim / Photon | Routing / geocode |

## Do not

- Scrape MagicBricks / Housing / NoBroker into LIVE inventory  
- Use Nest/FastAPI as the product API (architecture locked to Liferay/Vulcan)  
- Put product code in IOCL `iocl-*-workspace`  
