# LAboratorio Kubernetes

Aplicación Spring Boot (4.2, Java 21) para practicar los conceptos básicos de Kubernetes:
Deployments, Services, ConfigMaps, Secrets, probes, rolling updates, autoescalado (HPA) e Ingress.

Incluye además un laboratorio de **notificaciones push con Firebase Cloud Messaging (FCM)**:
el frontend web (`src/main/resources/static`) registra el navegador en Firebase y el backend
envía las notificaciones con **Firebase Admin SDK**, usando credenciales montadas desde un Secret.

## Endpoints

| Método | Ruta          | Para qué sirve en el curso                                                |
| ------ | ------------- | ------------------------------------------------------------------------- |
| GET    | `/api/saludo` | Mensaje leído del ConfigMap + nombre del pod                              |
| GET    | `/api/info`   | Pod, IP, nodo, namespace, configuración recibida, CPUs y memoria visibles |

## 1. Ejecutar en local

```bash
./mvnw spring-boot:run
curl localhost:8080/api/info
```

### Ejecutar con argumentos

```bash
APP_MENSAJE="hola desde terminal" APP_ENTORNO="dev" ./mvnw spring-boot:run
```
