# 02 — Multi-city metro plan (AsliStay)

## Principle

**One product, many cities** — `City` / `Locality` Objects + `/geo/*` Vulcan (not hardcoded Mumbai screens).  
Launch **supply density** city-by-city; never open a city with empty/fake LIVE inventory.  
Feature flags per city in platform config (Peopleboards-style config/OCD).

## City tiers

### Tier A — Launch corridor (Phase 1–2)

| City | Why | Outsider demand drivers | Seed focus localities |
|------|-----|-------------------------|------------------------|
| **Mumbai (MMR)** | Highest rent pain + brokerage pain | Jobs, transfers | Andheri, Powai, BKC fringe, Thane, Navi Mumbai, Mira Road |
| **Delhi NCR** | Huge inbound + PG/flat share | Jobs, govt, startups | Gurgaon, Noida, Dwarka, South Delhi, Ghaziabad |
| **Bhubaneswar** | Growing metro / IT / education; less saturated than top-4 | Infosys/TCS corridors, students | Infocity, Patia, Chandrasekharpur, Saheed Nagar, Khandagiri |

### Tier B — Wave 2 (after trust playbook works)

| City | Why |
|------|-----|
| Bengaluru | Highest NoBroker-style demand; fierce competition |
| Hyderabad | Strong IT inbound (founder familiarity) |
| Pune | Student + IT corridor |
| Chennai | Stable rental market |
| Kolkata | Large metro; lower CAC possible |

### Tier C — Later

Ahmedabad, Jaipur, Kochi, Indore, Chandigarh, Coimbatore, Vizag — only when ops + KYC SLAs scale.

## Per-city launch checklist (gate)

Do **not** flip city to `PUBLIC` until:

- [ ] ≥150 verified live listings OR ≥30-day concierge pipeline with clear growth
- [ ] Locality taxonomy seeded (areas, aliases, metro/rail anchors)
- [ ] Commute anchors: major IT parks, universities, airports, metro stations (OSM)
- [ ] “Relocating to {City}” wizard copy + scam checklist localised
- [ ] Trust ops coverage in IST business hours for that city’s reports
- [ ] Rent/deposit norms content (even a short guide)
- [ ] Zero seeded fake demos in production

## Data model (city-ready)

```text
Country
  └── City (slug: mumbai, delhi-ncr, bhubaneswar)
        ├── Locality (aliases, bbox, centroid)
        ├── Landmark / TransitStop (OSM id, name, lat/lon)
        ├── CommuteAnchor (office parks, campuses)
        └── Listing (city_id, locality_id, geom)
```

- Search always scoped by `city_id` (with optional “nearby cities” later for NCR/MMR).
- SEO: `/rent/{city}/{locality}` and app deep links `verifiedhomes://city/mumbai`.

## Metro / transit as discovery (not just map pins)

For each Tier A city, maintain OSM-backed transit layers:

| Layer | Examples |
|-------|----------|
| Metro / suburban rail | Mumbai Metro + locals; Delhi Metro; Bhubaneswar (bus + upcoming metro awareness) |
| Job hubs | BKC, Cyber City, Infocity |
| Airports | BOM, DEL, BBI — “near airport” for transfers |

**UX:** Relocate wizard asks work/college pin → ranks localities by **OSRM / Valhalla** drive or transit time estimate (open routing), not vibes alone.

## Supply playbook by city type

| City type | Supply tactic |
|-----------|---------------|
| Dense metros (Mumbai/Delhi) | Society WhatsApp, LinkedIn, owner Facebook groups, HR relocation desks |
| Growing metros (Bhubaneswar) | Concierge door-to-door / campus + IT park weekends; partnership with local packers |

## Sequencing recommendation

1. **Build multi-city platform once** (schema + admin city switcher).  
2. Soft-launch **Bhubaneswar or Hyderabad** for ops learning if Mumbai supply is too expensive — *or* Mumbai first if brand story needs max pain.  
3. Recommended default: **Mumbai soft launch** (pain) + **Bhubaneswar** as second city within 60 days (easier density, founder-accessible ops) + **Delhi NCR** third.

Exact order is an open decision — see `07-OPEN-DECISIONS.md`.
