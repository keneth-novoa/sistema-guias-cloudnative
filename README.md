# Sistema de Gestion de Pedidos y Guias de Despacho

Proyecto base para actividad sumativa Semana 6 - Desarrollo Cloud Native.

## Tecnologias usadas

- Java 17
- Spring Boot
- Spring Web
- Spring Security
- OAuth2 Resource Server JWT
- AWS S3 SDK
- Docker
- API Gateway AWS
- Azure AD B2C

## Roles requeridos

- `ROLE_DESCARGA_GUIAS`: permite descargar guias.
- `ROLE_ADMIN_GUIAS`: permite crear, subir, modificar, eliminar y consultar guias.

## Endpoints

| Metodo | Endpoint | Rol |
|---|---|---|
| POST | `/api/guias` | ADMIN_GUIAS |
| POST | `/api/guias/{id}/upload` | ADMIN_GUIAS |
| GET | `/api/guias/{id}/download` | DESCARGA_GUIAS o ADMIN_GUIAS |
| PUT | `/api/guias/{id}` | ADMIN_GUIAS |
| DELETE | `/api/guias/{id}` | ADMIN_GUIAS |
| GET | `/api/guias/consulta?transportista=TransChile&fecha=2026-06-29` | ADMIN_GUIAS |

## Ejecutar local

```bash
mvn clean package
java -jar target/sistema-guias-1.0.0.jar
```

## Ejecutar con Docker

```bash
docker compose up --build
```

## Variables importantes

Cambiar en `docker-compose.yml` o en variables de entorno:

```text
AZURE_ISSUER_URI=https://TU_TENANT.b2clogin.com/TU_TENANT.onmicrosoft.com/B2C_1_signupsignin/v2.0/
AWS_REGION=us-east-1
AWS_S3_BUCKET=nombre-del-bucket
AWS_ACCESS_KEY_ID=access-key
AWS_SECRET_ACCESS_KEY=secret-key
```

## Pruebas en Postman

En cada request agregar header:

```text
Authorization: Bearer TOKEN_GENERADO_EN_AZURE_AD_B2C
```

## Despliegue en EC2

1. Subir el proyecto al servidor EC2.
2. Instalar Docker.
3. Ejecutar `docker compose up --build -d`.
4. Copiar la URL publica del EC2.
5. Usar esa URL como integracion en API Gateway.

## Modo rapido de prueba sin Azure

Por defecto el proyecto trae un perfil demo para probar permisos rapido usando headers.

Headers para probar en Postman:

```text
X-Role: ADMIN_GUIAS
```

o

```text
X-Role: DESCARGA_GUIAS
```

Para usar Azure AD B2C real, ejecutar con perfil `azure` y configurar `AZURE_ISSUER_URI`:

```bash
SPRING_PROFILES_ACTIVE=azure java -jar target/sistema-guias-1.0.0.jar
```

En Docker:

```text
SPRING_PROFILES_ACTIVE=azure
AZURE_ISSUER_URI=https://TU_TENANT.b2clogin.com/TU_TENANT.onmicrosoft.com/B2C_1_signupsignin/v2.0/
```

## Modo almacenamiento

El proyecto viene en modo `local` para que puedas probar subida y descarga sin AWS real.

```text
STORAGE_MODE=local
```

Para usar S3 real en AWS Academy:

```text
STORAGE_MODE=aws
AWS_S3_BUCKET=nombre-del-bucket
AWS_REGION=us-east-1
AWS_ACCESS_KEY_ID=...
AWS_SECRET_ACCESS_KEY=...
```
