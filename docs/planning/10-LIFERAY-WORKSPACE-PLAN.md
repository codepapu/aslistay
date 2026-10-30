# 10 — Liferay workspace plan (multi-REST)

## Root

`/Users/dox/Downloads/AsliStay/` — IOCL-shaped product home.

## Workspace tree (created)

```text
workspaces/aslistay-workspace/
├── modules/
│   ├── aslistay-rest-common/
│   ├── aslistay-rest-platform-api/ + -impl/
│   ├── aslistay-rest-listings-api/ + -impl/
│   ├── aslistay-rest-trust-api/ + -impl/
│   ├── aslistay-rest-geo-api/ + -impl/
│   ├── aslistay-rest-chat-api/ + -impl/
│   ├── aslistay-rest-identity-api/ + -impl/
│   ├── aslistay-rest-public-api/ + -impl/   # Java pkg: publicapi
│   └── aslistay-site-setup-api/
└── client-extensions/
    ├── aslistay-batch-lists|objects|roles|users|workflows|seed/
    ├── aslistay-portal-app/
    └── aslistay-theme-favicon/
```

Each `*-impl` ships a `*RESTApplication` + `/ready` stub.

## Batch order

lists → objects → roles → users → workflows → seed

## Object folder

**AsliStay-RENTALS** only.

## Ready URLs (after deploy)

- `GET /o/aslistay-platform/v1.0/ready`
- `GET /o/aslistay-listings/v1.0/ready`
- `GET /o/aslistay-trust/v1.0/ready`
- `GET /o/aslistay-geo/v1.0/ready`
- `GET /o/aslistay-chat/v1.0/ready`
- `GET /o/aslistay-identity/v1.0/ready`
- `GET /o/aslistay-public/v1.0/ready`
