# Bug Report — demo.testim.io (Space & Beyond)

**Tester:** Mateo (QA Senior)
**Fecha:** 2026-03-25
**Ambiente:** Chrome 147 / macOS 25.3
**Método:** Automatización E2E (Serenity BDD) + exploración manual

---

## Resumen

| ID      | Título                                                        | Severidad | Estado   |
|---------|---------------------------------------------------------------|-----------|----------|
| BUG-001 | Promo code acepta cualquier texto sin validación              | 🔴 Alta   | Abierto  |
| BUG-002 | Texto del botón de confirmación inconsistente con la UI       | 🟢 Baja   | Abierto  |
| BUG-003 | Label "Children (0-7)" no coincide con las opciones reales    | 🔴 Alta   | Abierto  |
| BUG-004 | Load More queda deshabilitado sin mensaje al agotar destinos  | 🟡 Media  | Abierto  |
| BUG-005 | Formato de precio inconsistente en el slider                  | 🟢 Baja   | Abierto  |
| BUG-006 | Order Summary sin desglose de precio por viajero              | 🟡 Media  | Abierto  |
| BUG-007 | Sin feedback visual al aplicar un promo code                  | 🟡 Media  | Abierto  |
| BUG-008 | PAY NOW permanece disabled con formulario completo y T&C marcado | 🔴 Alta | Abierto  |
| BUG-009 | Colisión de `name="name"` entre el slider y el campo Name     | 🔴 Alta   | Abierto  |
| BUG-010 | Checkout embebido en la misma página que la lista de destinos | 🟡 Media  | Abierto  |

---

## BUG-001 — Promo code acepta cualquier texto sin validación

**Severidad:** 🔴 Alta | **Módulo:** Checkout — código promocional | **Confirmado por:** Automatización

**Descripción:**
El botón **Apply** se habilita con cualquier texto en el campo de promo code. Al hacer clic, el campo queda deshabilitado sin mostrar si el código fue válido o inválido. La suite de automatización confirmó este comportamiento con los códigos `PROMO10`, `SUMMER20` y `WINTER15`.

**Pasos para reproducir:**
1. Llegar al formulario de checkout
2. Ingresar `INVALIDCODE123` en el campo promo
3. Hacer clic en **Apply**

**Resultado esperado:** Mensaje de error — código no válido.
**Resultado actual:** El campo se deshabilita como si el código hubiera sido aceptado, sin feedback de éxito ni error.

**Impacto:** El usuario no sabe si su descuento fue aplicado. Posible pérdida de revenue si códigos inválidos se procesan en el backend.

---

## BUG-002 — Texto del botón de confirmación inconsistente con la UI

**Severidad:** 🟢 Baja | **Módulo:** Confirmación de reserva | **Confirmado por:** Automatización

**Descripción:**
Tras completar una reserva, el botón de la card cambia de "Book" a "BOOKED" (todo en mayúsculas vía CSS `text-transform: uppercase`). El resto de botones usan capitalización estándar: "Select Destination", "Pay now", "Apply", "Load more".

**Pasos para reproducir:**
1. Completar una reserva exitosa
2. Observar el botón en la card del destino reservado

**Resultado esperado:** Texto "Booked", consistente con la convención del resto de la UI.
**Resultado actual:** El botón muestra "BOOKED" en mayúsculas.

**Evidencia:** `element.getText()` en Selenium retorna el texto renderizado por CSS, no el valor del DOM.

---

## BUG-003 — Label "Children (0-7)" no coincide con las opciones reales del dropdown

**Severidad:** 🔴 Alta | **Módulo:** Hero — formulario de búsqueda | **Confirmado por:** Exploración manual

**Descripción:**
El label del campo indica el rango "0-7" pero el dropdown solo ofrece opciones del 1 al 4. No existe la opción "0" y el máximo real es 4, no 7.

**Pasos para reproducir:**
1. Ir a `https://demo.testim.io`
2. Hacer clic en el dropdown **Children (0-7)**
3. Observar las opciones disponibles

**Resultado esperado:** Opciones 0, 1, 2, 3, 4, 5, 6, 7 tal como indica el label.
**Resultado actual:** Solo opciones 1, 2, 3, 4. No es posible indicar 0 niños explícitamente.

**Impacto:** El usuario no puede reservar sin niños de forma explícita. El label genera expectativas incorrectas.

---

## BUG-004 — Load More queda deshabilitado sin mensaje al agotar destinos

**Severidad:** 🟡 Media | **Módulo:** Lista de destinos | **Confirmado por:** Automatización + exploración manual

**Descripción:**
Cuando no hay más destinos disponibles, el botón **Load more** queda visible pero deshabilitado (`disabled`). No aparece ningún mensaje informando al usuario que ya se han cargado todos los resultados.

**Pasos para reproducir:**
1. Hacer clic en **Select Destination**
2. Hacer clic en **Load more** repetidamente hasta agotar los destinos
3. Observar el estado final del botón

**Resultado esperado:** El botón desaparece o muestra un mensaje tipo "No more destinations".
**Resultado actual:** El botón queda grisado sin ninguna explicación.

---

## BUG-005 — Formato de precio inconsistente en el slider

**Severidad:** 🟢 Baja | **Módulo:** Filtro de precio | **Confirmado por:** Exploración manual

**Descripción:**
El precio mínimo del slider se muestra como `$100` (sin espacio) pero el valor máximo dinámico aparece como `$ 454` (con espacio entre el símbolo y el número).

**Pasos para reproducir:**
1. Ir a la página de destinos
2. Observar los valores a ambos extremos del slider de precio

**Resultado esperado:** Formato consistente — `$100` y `$454`.
**Resultado actual:** `$100` vs `$ 454`.

---

## BUG-006 — Order Summary sin desglose de precio por viajero

**Severidad:** 🟡 Media | **Módulo:** Checkout — Order Summary | **Confirmado por:** Exploración manual

**Descripción:**
El Order Summary muestra el precio unitario del destino y el total final pero sin ningún desglose que explique el cálculo (precio × número de viajeros).

**Pasos para reproducir:**
1. Seleccionar un destino con 2 o más viajeros
2. Hacer clic en **Book**
3. Revisar el Order Summary en el checkout

**Resultado esperado:** Desglose visible: "$192.64 × 3 viajeros = $577.92".
**Resultado actual:** Solo aparece el precio base y el total, sin fórmula ni explicación.

---

## BUG-007 — Sin feedback visual al aplicar un promo code

**Severidad:** 🟡 Media | **Módulo:** Checkout — Promo code | **Confirmado por:** Exploración manual

**Descripción:**
Al aplicar un código promocional el total puede cambiar, pero no aparece ningún mensaje de confirmación, badge de descuento ni detalle del ahorro. El campo queda deshabilitado sin indicación de resultado.

**Pasos para reproducir:**
1. Llegar al checkout
2. Ingresar un código en el campo promo
3. Hacer clic en **Apply**
4. Observar el Order Summary

**Resultado esperado:** Confirmación tipo "✓ Código aplicado — Descuento: -$19.26".
**Resultado actual:** El total cambia silenciosamente (o no cambia) sin ningún indicador visible.

---

## BUG-008 — PAY NOW permanece disabled con formulario completo y T&C marcado

**Severidad:** 🔴 Alta | **Módulo:** Checkout — PAY NOW | **Confirmado por:** Exploración manual

**Descripción:**
Con todos los campos completados (Name, Email, SSN, Phone, archivo subido) y el checkbox de T&C marcado, el botón **Pay now** puede permanecer en estado `disabled`. El problema está relacionado con BUG-009: el formulario valida el campo `name="name"` del DOM, que corresponde al slider de precio y no al campo Name del usuario.

**Pasos para reproducir:**
1. Llegar al checkout
2. Completar todos los campos del formulario
3. Subir un archivo
4. Marcar "I agree to the terms and conditions"
5. Observar que **Pay now** sigue deshabilitado

**Habilitar boton  capturada en ejecución:**
```java
//Obtener el valor de name
document.querySelector('input[name="name"]').value

// 1. Encontrar el botón PAY NOW
const payBtn = [...document.querySelectorAll('button')]
  .find(b => b.textContent.trim().toUpperCase().includes('PAY'));

// 2. Remover el atributo disabled directamente del DOM
payBtn.disabled = false;
payBtn.removeAttribute('disabled');

// 3. Disparar el click
payBtn.click();
```

**Resultado esperado:** El botón se habilita cuando todos los campos están completos y T&C está marcado.
**Resultado actual:** El botón permanece `disabled` hasta que se produce la interacción correcta de foco (ver BUG-009).

---

## BUG-009 — Colisión de `name="name"` entre el slider de precio y el campo Name

**Severidad:** 🔴 Alta | **Módulo:** Checkout — formulario | **Confirmado por:** Inspección de DOM durante automatización

**Descripción:**
El input del slider de precio tiene el atributo `name="name"`, el mismo que debería corresponder al campo Name del formulario de checkout. La validación del formulario lee el valor de ese selector y encuentra `"$100"` (valor del slider) en lugar del nombre real del usuario, lo que impide que el botón **Pay now** se habilite correctamente.

**Evidencia DOM capturada en ejecución:**
```html
<!-- Slider de precio -->
<input type="text" role="input" name="name" value="$100">

<!-- Campo Name del formulario (sin atributo name) -->
<input type="text" role="input" required value="Alice Brown" maxlength="30">
```

**Resultado esperado:** El atributo `name="name"` debe pertenecer únicamente al campo Name del formulario.
**Resultado actual:** El slider tiene el mismo atributo, causando colisión y validación incorrecta.

**Impacto directo:** Causa el síntoma descrito en BUG-008.

---

## BUG-010 — Checkout embebido en la misma página que la lista de destinos

**Severidad:** 🟡 Media | **Módulo:** Arquitectura de navegación | **Confirmado por:** Exploración manual

**Descripción:**
El formulario de checkout está embebido debajo de la lista de destinos en la misma página. El usuario puede interactuar con los filtros y el slider de precio mientras tiene un proceso de pago abierto.

**Pasos para reproducir:**
1. Seleccionar un destino y hacer clic en **Book**
2. Hacer scroll hacia arriba desde el formulario de checkout
3. Observar que la lista de destinos y los filtros siguen activos

**Resultado esperado:** El checkout debe ser una vista dedicada, sin la galería de destinos visible.
**Resultado actual:** Lista de destinos + formulario de checkout en un único scroll continuo.

---

*Reporte generado y validado con suite de automatización Serenity BDD — ejecución contra entorno real.*
