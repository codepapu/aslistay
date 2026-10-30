# 06 — Roadmap & MVP (AsliStay × Liferay)

## Phases

| Phase | Weeks | Outcome |
|-------|-------|---------|
| 0 Lock & repo | 1–2 | Brand bought; `codepapu/aslistay` workspace skeleton; docs moved |
| 1 Platform slice | 3–8 | Vulcan + Objects + Kaleo review + React map discover |
| 2 Trust & chat | 9–14 | Proofs, reports, chat, relocate wizard, city #1 soft launch |
| 3 Mobile & cities | 15–22 | Flutter client; Delhi/Bhubaneswar flags; agreements |
| 4 Growth | 23+ | More metros, services, B2B relocation |

## Phase 0

- [x] Brand **AsliStay**  
- [x] Architecture → Peopleboards Liferay  
- [ ] Buy domains `aslistay.com` + `aslistay.in`  
- [ ] Create GitHub Liferay workspace  
- [ ] Copy planning pack into `aslistay/docs/`  
- [x] Adapt `.cursor/rules` from Peopleboards (AsliStay-named)  

## Phase 1 — MVP must-have

**Liferay / API**

- `aslistay-rest-api` + `impl` ready endpoint  
- Objects in `AsliStay-RENTALS`: City, Locality, Listing  
- Roles + Kaleo listing review  
- Catalog: listings search (city-scoped), owner create, trust approve  
- Public LIVE search allowlist  

**SPA**

- Discover: OSM map + list  
- Listing detail + trust panel  
- Owner create + proof upload  
- Trust-ops review queue  
- Relocate wizard v1  

**Out of MVP**

- Flutter store release (PWA OK)  
- Full DigiLocker  
- Buy/sale  
- Broker accounts  
- Nest/Spring API  

## Milestone DoD

1. Trust-ops approves listing → LIVE on OSM map via Vulcan Page.  
2. Guest sees only LIVE; draft/review never public.  
3. Owner/seeker AuthZ enforced on API (403).  
4. No browser `/o/c/*` for product data.  
5. At least one real city soft-launched with non-fake supply process.  

## Team

| Role | FTE |
|------|-----|
| Product/design | 0.5–1 |
| Liferay Java (Vulcan) | 1 |
| React CE | 1 |
| Trust ops | 0.5–1 |
| Legal | retain |
