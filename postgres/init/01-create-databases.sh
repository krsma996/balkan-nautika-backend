#!/bin/bash
set -euo pipefail

# Pokreće se SAMO pri prvom startu, kad je volume baze prazan.
psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname postgres <<EOSQL
  CREATE USER ${KC_DB_USERNAME} WITH PASSWORD '${KC_DB_PASSWORD}';
  CREATE DATABASE ${KC_DB_NAME} OWNER ${KC_DB_USERNAME};

  CREATE USER ${DB_USERNAME} WITH PASSWORD '${DB_PASSWORD}';
  CREATE DATABASE ${DB_NAME} OWNER ${DB_USERNAME};
EOSQL