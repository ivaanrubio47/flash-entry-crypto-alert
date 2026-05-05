# Flash Entry Crypto Alert 🚀

Este proyecto es un monitor de precios de criptomonedas desarrollado en Java. El sistema se conecta a la API de Binance para vigilar activos en tiempo real y envía notificaciones automáticas a través de Telegram cuando se detectan variaciones de precio significativas.

## Features
- **Monitoreo en tiempo real**: Consulta precios de Binance cada 30 segundos.
- **Alertas Inteligentes**: Notificaciones inmediatas a Telegram basadas en un umbral de cambio porcentual configurable.
- **Arquitectura Limpia**: Separación de lógica en motores de alerta, clientes de API y configuración.

## Estructura del Proyecto
- `src/`: Código fuente organizado en paquetes (`com.crypto.alert`).
- `lib/`: Librerías externas necesarias (OkHttp, JSON, Kotlin stdlib).
- `Config.java`: Archivo centralizado para la configuración de tokens y parámetros.

## Requisitos e Instalación
1. Clona el repositorio.
2. Asegúrate de incluir todos los archivos `.jar` de la carpeta `lib/` en el **Classpath** de tu IDE.
3. Configura tus credenciales en `src/com/crypto/alert/Config.java`:
   - `TELEGRAM_TOKEN`: Tu token de BotFather.
   - `CHAT_ID`: Tu ID de chat de Telegram.

## Tecnologías Utilizadas
- Java 
- OkHttp 4.12.0 (Peticiones HTTP)
- JSON (Manejo de datos)