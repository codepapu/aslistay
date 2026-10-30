# 01 — Product vision (AsliStay)

## Brand

**AsliStay** — *Real homes. Verified owners.*  
Domains: `aslistay.com` · `aslistay.in` (confirm/buy on GoDaddy).

## One-line job

Help people moving into Indian metros find **genuine owner/resident-listed homes** for rent, with locality guidance for outsiders, on a **Peopleboards-shaped Liferay platform**, with **open maps** and mobile clients.

## Problem

| Pain | Who | Today |
|------|-----|-------|
| Fake / stale / broker-spam ads | Outstation tenants | MagicBricks / Housing mix agents + owners |
| Brokerage | Tenants | Still common |
| Don’t know city / commute | Newcomers | Search assumes local knowledge |
| Remote scam fear | Relocators | Weak identity |
| Society-only trust | Non-MyGate seekers | [MyGate Homes](https://mygate.com/homes/) closed RWA |

## Users

- **Primary:** Outstation seeker  
- **Secondary:** Owner / resident lister  
- **Internal:** Trust ops (`aslistay-trust-ops`)  

## Positioning

| Dimension | Choice |
|-----------|--------|
| Brand | **AsliStay** |
| Category | Trust-first rental marketplace |
| Inventory | Owner / authorised resident only |
| Platform | **Liferay DXP** + Vulcan REST (Peopleboards pattern) |
| Geography | Indian metros (Mumbai, Delhi NCR, Bhubaneswar first wave) |
| Maps | OpenStreetMap |
| Clients | React CE (web) + PWA → Flutter on same API |

## Competitor takeaways

| Source | Steal | Don’t copy |
|--------|-------|------------|
| NoBroker | Owner-direct, zero brokerage | Hostile paywalls before trust |
| MyGate Homes | Anti-broker, resident trust | Closed ecosystem |
| Housing / MagicBricks | Search UX depth | Mixed agent feed |

**Wedge:** Relocating-to-{City} wizard + zero-fake SLA + OSM commute — on a proper portal/AuthZ stack.

## Non-goals (MVP)

- Broker CRM, pan-India villages, builder primary sales  
- Scraping competitor inventory  
- Claiming legal title guarantee  
- Copying Peopleboards HRMS/Boards/Mail product  
