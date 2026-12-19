---
name: "NeuroBIN ALEPH-Σ — Consola Operativa"
description: "Sistema de diseño técnico de alta precisión en modo claro para monitoreo de telemetría de audio en vivo, configuración Swift y auditoría de logs."
---

## Overview

NeuroBIN ALEPH-Σ es una consola operativa de ingeniería y transmisión de audio en vivo diseñada para operadores técnicos y líderes de infraestructura. La interfaz prioriza la legibilidad inmediata, el escaneo rápido de métricas críticas (frecuencia de pulso, integridad SRT, latencia E2E y buffer L2) y la inspección confiable de configuración Swift y registros de auditoría.

El lenguaje visual adopta un estilo **Corporativo / Técnico Minimalista** en modo claro de alta densidad: superficies neutras frías con jerarquía tonal sutil, bordes finos de 1px inspirados en racks de audio profesionales, tipografía geométrica clara y cifras tabulares monoespaciadas.

## Colors

La paleta parte de una base neutra fría de papel técnico (`#F7FAF8` / `#FFFFFF`) con tinta pizarra profunda (`#181C1C`) para máxima legibilidad en sesiones prolongadas. El color primario **Verde Señal** (`#005C55` / `#0F766E`) comunica estado operativo nominal, sincronización de pulso a 97.050 GHz y acciones principales, mientras que el acento **Terracota Técnico** (`#7F4025`) se reserva para alertas o sellos de custodia destacados.

- **Primary:** Acciones principales, indicadores de pulso vivo y estados nominales.
- **Secondary:** Controles auxiliares, filtros de nivel `INFO` y etiquetas de metadatos.
- **Error:** Fallos críticos de enlace, pérdida de paquetes o errores de validación.

```yaml
colors:
  primary: "#005C55"
  on-primary: "#FFFFFF"
  primary-container: "#0F766E"
  on-primary-container: "#FFFFFF"
  secondary: "#466460"
  on-secondary: "#FFFFFF"
  secondary-container: "#D6F8F2"
  on-secondary-container: "#173532"
  tertiary: "#7F4025"
  on-tertiary: "#FFFFFF"
  tertiary-container: "#FFEDE7"
  on-tertiary-container: "#552007"
  error: "#BA1A1A"
  on-error: "#FFFFFF"
  error-container: "#FFDAD6"
  on-error-container: "#690005"
  success: "#005C55"
  on-success: "#FFFFFF"
  success-container: "#D6F8F2"
  on-success-container: "#003733"
  background: "#F7FAF8"
  on-background: "#181C1C"
  surface: "#F7FAF8"
  surface-dim: "#D7DBD9"
  surface-bright: "#FFFFFF"
  surface-container-lowest: "#FFFFFF"
  surface-container-low: "#F1F4F3"
  surface-container: "#EBEFED"
  surface-container-high: "#E5E9E7"
  surface-container-highest: "#E0E3E1"
  on-surface: "#181C1C"
  surface-variant: "#D9E5E2"
  on-surface-variant: "#3E4947"
  outline: "#56615F"
  outline-variant: "#BDC9C6"
  inverse-surface: "#2D3130"
  inverse-on-surface: "#EEF1F0"
```

## Typography

El sistema combina **Red Hat Text** para encabezados y métricas clave por su geometría técnica y precisión, **Lato** para texto operativo y descripciones de interfaz, y **Spline Sans Mono** para código Swift, marcas de tiempo, identificadores de nodo (`SQ-3000_G6`) y cifras tabulares.

```yaml
typography:
  display-md:
    fontFamily: "Red Hat Text"
    fontSize: 36px
    fontWeight: 700
    lineHeight: 42px
    letterSpacing: -0.5px
  display-md-mobile:
    fontFamily: "Red Hat Text"
    fontSize: 28px
    fontWeight: 700
    lineHeight: 34px
    letterSpacing: -0.25px
  headline-lg:
    fontFamily: "Red Hat Text"
    fontSize: 24px
    fontWeight: 700
    lineHeight: 30px
    letterSpacing: -0.25px
  headline-md:
    fontFamily: "Red Hat Text"
    fontSize: 18px
    fontWeight: 600
    lineHeight: 24px
    letterSpacing: 0px
  title-md:
    fontFamily: "Red Hat Text"
    fontSize: 15px
    fontWeight: 600
    lineHeight: 20px
    letterSpacing: 0px
  body-md:
    fontFamily: "Lato"
    fontSize: 14px
    fontWeight: 400
    lineHeight: 20px
    letterSpacing: 0px
  body-sm:
    fontFamily: "Lato"
    fontSize: 13px
    fontWeight: 400
    lineHeight: 18px
    letterSpacing: 0px
  label-lg:
    fontFamily: "Red Hat Text"
    fontSize: 13px
    fontWeight: 600
    lineHeight: 18px
    letterSpacing: 0.1px
  label-sm:
    fontFamily: "Red Hat Text"
    fontSize: 11px
    fontWeight: 600
    lineHeight: 16px
    letterSpacing: 0.4px
  mono-md:
    fontFamily: "Spline Sans Mono"
    fontSize: 13px
    fontWeight: 500
    lineHeight: 20px
    letterSpacing: 0px
  mono-sm:
    fontFamily: "Spline Sans Mono"
    fontSize: 12px
    fontWeight: 400
    lineHeight: 18px
    letterSpacing: 0px
```

## Layout & Spacing

La consola utiliza una retícula fluida de **12 columnas** con márgenes laterales de 24px y canaletas de 16px, optimizada para pantallas de escritorio a partir de 1280px. En la vista principal, una barra superior de identidad y estado precede a una franja de telemetría de 4 métricas, seguida de una división asimétrica 7/5 entre el flujo de eventos y el inspector de configuración Swift. La escala de espaciado parte de una base estricta de **4px**.

```yaml
spacing:
  xs: 4px
  sm: 8px
  md: 12px
  lg: 16px
  xl: 24px
  section: 32px
  page-margin: 24px
```

## Elevation & Depth

La profundidad se resuelve mediante **capas tonales y bordes finos de bajo contraste** (`outline-variant` de 1px), evitando sombras pesadas o efectos de desenfoque. El lienzo base (`surface`) sostiene tarjetas limpias (`surface-container-lowest`) y bloques de código o metadatos hundidos (`surface-container-low`), emulando instrumentación de laboratorio sin ruido visual.

## Shapes

Las esquinas son contenidas y técnicas (6px–8px en tarjetas y paneles; 4px en insignias de estado y bloques internos) para reforzar la sensación de consola de ingeniería. Las píldoras (`full`) se reservan exclusivamente para chips de filtro de nivel de log e indicadores de estado en vivo.

```yaml
rounded:
  sm: 4px
  DEFAULT: 6px
  md: 8px
  lg: 12px
  full: 9999px
```

## Motion & Micro-interaction

El movimiento es seco, mecánico y contenido. Los cambios de estado en botones, filtros y copias al portapapeles responden en 100ms, mientras que los paneles o notificaciones de confirmación entran con desaceleración suave en 200ms. No existen animaciones decorativas continuas; cualquier indicador de pulso vivo se mantiene discreto.

```yaml
motion:
  state-change:
    duration: 100ms
    delay: 0ms
    timingFunction: ease-out
  surface-enter:
    duration: 200ms
    delay: 0ms
    timingFunction: cubic-bezier(0.2, 0, 0, 1)
  surface-exit:
    duration: 150ms
    delay: 0ms
    timingFunction: cubic-bezier(0.3, 0, 1, 1)
```

## Voice & Content Strategy

El tono es **técnico, preciso y directo** en español, conservando intactos los identificadores del sistema (`SQ-3000_G6`, `CALF8712186T5`, `AEA-LOCKED-512-CANTOR-V25`, `cantoriano-leyvajf`, `97.050 GHz`). Se utiliza mayúscula inicial en títulos y acciones con verbo explícito ("Copiar código Swift", "Iniciar sesión en vivo"). Los valores numéricos, latencias y marcas de tiempo ISO siempre emplean `tabular-nums` y unidades explícitas (`ms`, `GHz`, `MB`, `%`).

## Components

Component implementations live as individual HTML sticker sheet files in
`components/`. Each file contains the canonical, styled HTML components with
`<!-- COMPONENT: name -->` comment markers. Read each file before use.

- **Badge** → `@components/badge.html` — `badge-numeric`, `badge-dot`
- **Button** → `@components/button.html` — `button-primary`, `button-icon`, `button-with-icon`
- **Card** → `@components/card.html` — `card-elevated`, `card-action`, `card-interactive`, `card-interactive-2`
- **Chip** → `@components/chip.html` — `chip-action`, `chip-input`, `chip-with-icon`
- **Typography** → `@components/typography.html` — `typography-display`, `typography-body`, `typography-label`
