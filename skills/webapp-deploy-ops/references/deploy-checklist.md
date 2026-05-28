# Deploy Checklist

## Package

- artifact name includes version
- build command documented
- frontend static assets included or separately deployed
- external config path documented

## Config

- secrets are placeholders
- environment-specific values are listed
- config precedence is documented

## Runtime

- start command
- stop command
- status command
- log paths
- JVM/Python process options where relevant

## Smoke

- health endpoint
- login/auth check
- one core workflow
- logs checked after workflow

## Rollback

- previous package path
- rollback command
- migration limitations
- config compatibility
