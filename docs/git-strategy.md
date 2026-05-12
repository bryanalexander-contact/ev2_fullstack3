# Estrategia de Branching - Git Flow

Esta guía detalla el modelo de ramificación y flujo de trabajo que se seguirá para el desarrollo de la Plataforma de Monitoreo Inteligente.

## Ramas Principales

| Rama | Propósito | Fuente | Destino |
| :--- | :--- | :--- | :--- |
| `main` | Producción. Código estable y desplegado. | `release/*`, `hotfix/*` | N/A |
| `develop` | Integración. Rama principal de desarrollo. | `main` | `release/*`, `feature/*` |
| `feature/*` | Nuevas funcionalidades o mejoras. | `develop` | `develop` |
| `release/*` | Preparación para producción (QA/Staging). | `develop` | `main`, `develop` |
| `hotfix/*` | Parches críticos para producción. | `main` | `main`, `develop` |

## Flujo de Trabajo y Comandos

### 1. Iniciar una Nueva Funcionalidad
Cada nueva tarea comienza desde `develop`.
```bash
git checkout develop
git pull origin develop
git checkout -b feature/nombre-funcionalidad
```

### 2. Guardar Cambios (Commits)
Usamos **Conventional Commits** para mantener el historial limpio.
```bash
git add .
git commit -m "feat: implementar lógica de cálculo de KPIs"
```

### 3. Finalizar Funcionalidad
Una vez completada y probada localmente, se integra en `develop`.
```bash
git checkout develop
git merge --no-ff feature/nombre-funcionalidad
git branch -d feature/nombre-funcionalidad
git push origin develop
```

### 4. Creación de una Versión (Release)
Cuando `develop` está listo para producción.
```bash
git checkout develop
git checkout -b release/v1.0.0
# Realizar ajustes finales de versión/documentación
git checkout main
git merge --no-ff release/v1.0.0
git tag -a v1.0.0 -m "Release version 1.0.0"
git checkout develop
git merge --no-ff release/v1.0.0
git branch -d release/v1.0.0
```

### 5. Hotfix Crítico
Para errores encontrados directamente en producción.
```bash
git checkout main
git checkout -b hotfix/arreglo-seguridad
# Corregir error
git checkout main
git merge --no-ff hotfix/arreglo-seguridad
git checkout develop
git merge --no-ff hotfix/arreglo-seguridad
git branch -d hotfix/arreglo-seguridad
```

## Resolución de Conflictos
Si ocurren conflictos durante un `merge`:
1. Git marcará los archivos con problemas.
2. Abre el archivo y busca los delimitadores `<<<<<<<`, `=======`, `>>>>>>>`.
3. Selecciona el código correcto y elimina las marcas de conflicto.
4. Ejecuta `git add <archivo-corregido>`.
5. Finaliza el merge con `git commit`.

---
*Nota: Siempre realice un `git pull` antes de comenzar a trabajar para evitar desfases.*
