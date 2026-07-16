#!/bin/bash
curl -X POST http://localhost:8080/v1/stock/reserve \
    -H "Content-Type: application/json" \
    -d '{"itemName": "LECITHIN", "qty": 1}' \
    | jq