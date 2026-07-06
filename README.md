# RateLimiter

A rate limiter in Java built as a low-level design exercise — an API gateway that throttles incoming requests using a **rolling-window** policy, with the policy chosen at runtime through a factory.

## Design

The design keeps *policy* (how to decide) separate from *mechanism* (where it's enforced), so new strategies drop in without touching the gateway.

| Class | Role |
|---|---|
| `Gateway` | Entry point; hands each `IncomingRequest` to the throttler |
| `Throttler` / `ThrottleService` | Applies the active policy and allows or rejects |
| `ThrottlePolicy` | Interface every rate-limiting strategy implements |
| `RollingWindowPolicy` | Rolling-window implementation (requests allowed per window) |
| `PolicyFactory` | Selects/constructs the policy at runtime |
| `IncomingRequest` | Request model (client id, timestamp) |
| `Driver` | Runnable demo |

## Run

```bash
javac *.java && java Driver
```

## Why rolling window

A fixed window lets a client burst at the boundary (2× the limit across the seam of two windows). A rolling window counts requests over the trailing interval, smoothing that burst out. `ThrottlePolicy` makes it trivial to add token-bucket or sliding-log variants next.

## Roadmap
- [ ] Token-bucket and sliding-log policies
- [ ] Per-client concurrent-safe counters
- [ ] Unit tests
