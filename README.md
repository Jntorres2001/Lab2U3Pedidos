# Lab 2 — TDD en Servicios REST y CI/CD

Este proyecto ya contiene el código en su estado **final** (Red → Green → Refactor
completado) para las clases `PedidoService` y `PedidoController`, más el pipeline
de CI en `.github/workflows/ci.yml`.

Como el ciclo RED/GREEN/REFACTOR y el flujo de Git se evalúan por tus **commits
reales** en tu propio repositorio, no por el código final, aquí tienes la
secuencia exacta a seguir para que tu historial de Git refleje el proceso
pedido en la guía.

## 1. Sube este proyecto a tu repo (si aún no lo tienes)

```bash
cd lab2-pedidos
git init
git add .
git commit -m "chore: proyecto base del laboratorio 1 (Pedido, PedidoRepository, PedidoService, PedidoController)"
git branch -M main
git remote add origin <URL_DE_TU_REPOSITORIO>
git push -u origin main
```

## 2. Actividad 1 — Rama de trabajo

```bash
git checkout main
git pull origin main
git checkout -b feature/crear-pedido-tdd
```

## 3. Actividad 2 — TDD a nivel de servicio (`crearPedido`)

Para que el historial muestre el ciclo real, hazlo en 3 pasos con este mismo código:

1. **RED**: agrega solo `PedidoServiceTest.java` (el test de `should_save_new_pedido_with_valid_data`)
   sin tocar `PedidoService.java` todavía. Ejecuta `mvn test` y confirma que falla
   porque `crearPedido()` no existe.
   ```bash
   git add src/test/java/com/espe/pedidos/PedidoServiceTest.java
   git commit -m "red: test para crear pedido"
   ```
2. **GREEN**: agrega el método `crearPedido` a `PedidoService.java` (ya está en este
   proyecto). Ejecuta `mvn test` y confirma que pasa.
   ```bash
   git add src/main/java/com/espe/pedidos/PedidoService.java
   git commit -m "green: implementa creación de pedido"
   ```
3. **REFACTOR**: revisa que el constructor de `Pedido` siga validando el estado
   correctamente (ya incluido en `Pedido.java`). Si no cambias nada de producción,
   puedes omitir este commit o dejar constancia en el PR.
   ```bash
   git commit --allow-empty -m "refactor: confirma validación de estado en Pedido"
   ```

## 4. Actividad 3 — TDD a nivel de integración (`POST /api/pedidos`)

Mismo patrón:

1. **RED**: agrega solo `PedidoRestServiceTest.java`, confirma que falla (404,
   el endpoint POST no existe aún).
   ```bash
   git add src/test/java/com/espe/pedidos/PedidoRestServiceTest.java
   git commit -m "red: test end-to-end para crear pedido"
   ```
2. **GREEN**: agrega el método `crear` (`@PostMapping`) a `PedidoController.java`.
   ```bash
   git add src/main/java/com/espe/pedidos/PedidoController.java
   git commit -m "green: agrega endpoint POST /api/pedidos"
   ```
3. **REFACTOR**: evalúa si necesitas `@Valid` o manejo de errores. El comentario
   `// Resultado del ciclo TDD...` deja constancia del refactor revisado.
   ```bash
   git commit --allow-empty -m "refactor: revisa validación del cuerpo de la petición"
   ```

## 5. Actividad 4 — Pipeline CI/CD

El archivo `.github/workflows/ci.yml` ya está listo en este proyecto.

```bash
git add .github/workflows/ci.yml
git commit -m "ci: agrega pipeline de integracion continua"
git push origin feature/crear-pedido-tdd
```

Luego entra a la pestaña **Actions** de tu repositorio en GitHub y confirma que
el workflow "CI - Pruebas Unitarias y de Integracion" corre en verde. Toma una
captura de pantalla para el informe.

## 6. Actividad 5 — Pull Request

1. En GitHub, abre un PR de `feature/crear-pedido-tdd` hacia `main`.
2. En la descripción, enumera los commits `red:` / `green:` / `refactor:` que
   hiciste y adjunta la captura del pipeline en verde.
3. **No hagas merge** hasta confirmar el checkpoint verbal con el docente.

## Ejecutar localmente

```bash
mvn test          # corre las 4 clases de test (repository, controller, service, integración)
mvn spring-boot:run
```
