# incidents-auth-service
Token-based auth with Redis sessions.
```bash
docker-compose up -d --build
./load.sh
open http://localhost:3000
```
## API
- POST /api/auth/login — {userId} → {token}
- GET /api/auth/validate — Authorization: Bearer TOKEN → {userId, valid}
- POST /api/auth/logout — revoke token
