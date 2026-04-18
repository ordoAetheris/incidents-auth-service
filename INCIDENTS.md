# Auth Service — Production Incidents

| # | Ветка | Симптом | Сложность |
|---|-------|---------|-----------|
| 01 | `incident/01-regex-dos` | Login with crafted email → 30s hang, CPU 100% | ★★☆ |
| 02 | `incident/02-dns-cache-stale` | After Redis migration: connection to old IP | ★★★ |
| 03 | `incident/03-classloader-leak` | Metaspace OOM after hot-reload of validation rules | ★★★ |
| 04 | `incident/04-serialization-oom` | Crafted token → deserialization bomb → OOM | ★★★ |
