# AsliStay

**Real homes. Verified owners.**

Multi-metro verified rental marketplace on **Liferay DXP**, with **service-segregated Vulcan REST** modules, React client extension, OpenStreetMap, and mobile clients on the same APIs.

## Layout (IOCL-shaped)

```text
AsliStay/
├── AGENTS.md
├── .cursor/rules/          # mandatory agent rules
├── docs/planning/          # product planning pack
├── docs/product/           # shipping product truth
├── docs/technical/
├── workspaces/
│   └── aslistay-workspace/ # Liferay Gradle workspace
├── resource/
│   ├── peopleboards →      # pattern reference (symlink)
│   └── liferay-cx-lab →
├── liferay-dxp →           # shared DXP bundle (symlink)
└── postman/
```

## REST services

| Service | URL prefix |
|---------|------------|
| platform | `/o/aslistay-platform/v1.0` |
| listings | `/o/aslistay-listings/v1.0` |
| trust | `/o/aslistay-trust/v1.0` |
| geo | `/o/aslistay-geo/v1.0` |
| chat | `/o/aslistay-chat/v1.0` |
| identity | `/o/aslistay-identity/v1.0` |
| public (guest) | `/o/aslistay-public/v1.0` |

Shared: `aslistay-rest-common` (no JAX-RS app).

## Quick start

```bash
cd workspaces/aslistay-workspace
./gradlew :modules:aslistay-rest-common:compileJava \
  :modules:aslistay-rest-platform-api:compileJava \
  :modules:aslistay-rest-platform-impl:compileJava
```

Plans: [docs/planning/00-INDEX.md](docs/planning/00-INDEX.md)
