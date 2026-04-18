#!/bin/bash
BASE_URL=${1:-http://localhost:8080}
echo "Auth service load test"
for i in $(seq 1 100); do
  TOKEN=$(curl -s -X POST "$BASE_URL/api/auth/login" -H "Content-Type: application/json" -d "{\"userId\":\"user-$i\"}" | grep -o '"token":"[^"]*"' | cut -d'"' -f4)
  curl -s -H "Authorization: Bearer $TOKEN" "$BASE_URL/api/auth/validate" -o /dev/null
  [ $((i % 20)) -eq 0 ] && echo "[$i] tokens created and validated"
done
echo "Done"
