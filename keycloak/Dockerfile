# ===== 1) Build faza: optimizovan Keycloak sa temom =====
FROM quay.io/keycloak/keycloak:26.8.2 AS builder

# Build-time opcije (moraju biti poznate pri "kc.sh build")
ENV KC_DB=postgres
ENV KC_HEALTH_ENABLED=true
ENV KC_METRICS_ENABLED=true

WORKDIR /opt/keycloak
COPY themes/my-theme /opt/keycloak/themes/my-theme
RUN /opt/keycloak/bin/kc.sh build

# ===== 2) Runtime faza =====
FROM quay.io/keycloak/keycloak:26.8.2
COPY --from=builder /opt/keycloak/ /opt/keycloak/

# Realm koji se učitava pri prvom startu (ako već ne postoji u bazi)
COPY import/ /opt/keycloak/data/import/

ENTRYPOINT ["/opt/keycloak/bin/kc.sh"]
CMD ["start", "--optimized", "--import-realm"]