# ADR-0001: Adoption of Monorepo Architecture

- Status: Accepted
- Date: 2026-12-08

## Context

The Payments Platform will be developed using a distributed
architecture composed of independent services.

A repository organization strategy is required to manage
services, shared contracts, infrastructure, machine learning
components, documentation and automation.

## Decision

Adopt the Monorepo strategy.

All platform components will be maintained in a single
Git repository, organized into dedicated directories.

### Repository Structure

- `services/`: independent application services.
- `contracts/`: shared API contracts, event definitions and schemas.
- `infra/`: infrastructure and deployment configurations.
- `ml/`: machine learning model training and artifacts.
- `docs/`: architecture documentation, ADRs and assets.
- `scripts/`: automation, database seeding and load testing.
- `.github/`: CI/CD workflows and Dependabot configuration.

## Consequences

### Positive

- Centralized codebase and documentation.
- Simplified cross-service integration.
- Shared infrastructure and development standards.
- Easier local environment orchestration.
- Improved visibility of changes across services.

### Negative

- Repository size may increase over time.
- CI/CD pipelines must be scoped to affected components.
- Changes to shared contracts may impact multiple services.
- Access control is less granular than in separate repositories.

## Alternatives Considered

### Polyrepo

Each service would be maintained in a separate repository.

This approach was rejected initially due to the additional
complexity of repository management and cross-service integration.
