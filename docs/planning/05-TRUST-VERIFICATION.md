# 05 — Trust & anti-fake system (AsliStay)

## Promise

**A listing is never public until identity + listing authority checks pass**, and it stays public only while freshness confirmation is alive.

This is the product. Maps and cities amplify it; they do not replace it.

**Platform:** Listing review uses **Kaleo** + `/trust/*` Vulcan catalog (Peopleboards-style workflow + AuthZ) — not a custom WF engine.

## Listing lifecycle

```text
DRAFT → UNDER_REVIEW → LIVE ⇄ PAUSED → RENTED
                 ↘ REJECTED
LIVE → EXPIRED (auto) → needs reconfirm → LIVE or UNPUBLISHED
Any state → TAKEN_DOWN (report / fraud)
```

**Hard rule:** Search/map APIs filter `status=LIVE` only. Admin and owner dashboards see the rest.

## Lister verification gates

| Gate | Required for LIVE | Notes |
|------|-------------------|-------|
| Phone OTP | Yes | Unique device/phone graph |
| Govt ID + liveness | Yes | DigiLocker / KYC vendor |
| Ownership or authority proof | Yes | Bill / society allotment / owner letter + owner KYC |
| ≥5 real photos | Yes | Reject obvious stock where detectable |
| Map pin inside city bbox | Yes | PostGIS |
| Human review (queue) | Yes at launch | Can automate low-risk later |

## Freshness

- Prompt owner every **7 days**: “Still available?”  
- Auto **unpublish at day 14** without confirm (config per city)  
- Show **Last confirmed** on every card  

## Anti-broker / anti-spam

- Ban patterns: brokerage language, “service charge”, serial multi-city spam  
- Cap active listings per verified identity  
- Same photo hash across accounts → flag  
- Contact reveal after mutual interest + daily limits  
- Undercover test listings quarterly  

## Tenant-side safety (for owners)

- Optional tenant soft-KYC before exact address share  
- In-app chat first; masked phone until both consent  

## Reporting

| Report type | SLA |
|-------------|-----|
| Fake / already rented | 24h |
| Broker posing as owner | 24h |
| Harassment / scam payment ask | 4h |

Every action writes **AuditLog** (who, why, before/after).

## Public badges (earned only)

- `ID verified`  
- `Owner proof`  
- `Recently confirmed`  
- `Society document`  

No paid “blue tick” that skips verification.

## Disclaimer language (legal)

Verification means we checked **identity and listing submission quality/freshness**, not that we certify **title, RERA, or dispute-free possession**. Full text in ToS + Trust page.

## Ops runbook (MVP)

1. New listing enters `UNDER_REVIEW`.  
2. Ops checks KYC match, proof, photos, pin vs address text.  
3. Approve → `LIVE` or reject with reason.  
4. Reports reopen review; fraud → `TAKEN_DOWN` + suspend user.  
5. Weekly sample audit of 20 live listings per city.  

## Difference vs typical classifieds / Lemming default

Those apps often allow publish-then-report.  
**AsliStay:** **verify-then-publish** via Kaleo + trust-ops role — backlog id `TRUST-001`.
