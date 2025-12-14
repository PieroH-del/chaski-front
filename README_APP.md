# CHASKI - Aplicación de Delivery de Comida 🍕

Aplicación Android nativa desarrollada en Kotlin con Jetpack Compose que se conecta a la API REST de Spring Boot para un sistema de delivery de comida.

## 🚀 Características Implementadas

### ✅ Autenticación
- Login con email y contraseña
- Registro de nuevos usuarios
- Validaciones en tiempo real
- Almacenamiento seguro de sesión con SharedPreferences

### ✅ Pantalla Principal (Home)
- Lista de restaurantes disponibles
- Búsqueda de restaurantes en tiempo real
- Información de cada restaurante: calificación, tiempo de espera, costo de envío
- Badge de "Cerrado" para restaurantes no disponibles
- Indicador de carrito con cantidad de items

### ✅ Detalle de Restaurante
- Header con imagen y datos del restaurante
- Lista completa de productos del menú
- Información de precios y disponibilidad
- Navegación fluida

### ✅ Carrito de Compras
- Agregar productos con opciones personalizadas
- Editar cantidad de productos
- Eliminar items del carrito
- Cálculo automático de:
  - Subtotal de productos
  - Costo de envío
  - Impuestos (18% IGV)
  - Total final
- Validación: solo productos del mismo restaurante

### ✅ Mis Pedidos
- Historial completo de pedidos del usuario
- Estados con colores distintivos
- Información detallada de cada pedido
- Formato de fecha legible

## 🏗️ Arquitectura

El proyecto sigue el patrón **MVVM (Model-View-ViewModel)** con las siguientes capas:

```
app/src/main/java/com/example/chaski_front/
├── data/
│   ├── model/          # Modelos de datos (Usuario, Restaurante, Producto, etc.)
│   ├── remote/         # API Service y Retrofit Client
│   ├── local/          # UserPreferences (SharedPreferences)
│   └── repository/     # Repositorios para acceso a datos
├── ui/
│   ├── auth/           # Login y Registro
│   ├── home/           # Pantalla principal
│   ├── restaurant/     # Detalle de restaurante
│   ├── cart/           # Carrito de compras
│   ├── orders/         # Mis pedidos
│   ├── address/        # Gestión de direcciones
│   ├── navigation/     # Navegación
│   └── theme/          # Tema de la app
├── utils/              # Utilidades (Resource sealed class)
└── MainActivity.kt     # Activity principal
```

## 📦 Tecnologías Utilizadas

| Tecnología | Versión | Propósito |
|-----------|---------|-----------|
| Kotlin | Latest | Lenguaje principal |
| Jetpack Compose | Latest | UI moderna y declarativa |
| Retrofit | 2.9.0 | Cliente HTTP |
| Gson | 2.10.1 | Serialización JSON |
| Coil | 2.5.0 | Carga de imágenes |
| Navigation Compose | 2.7.6 | Navegación entre pantallas |
| ViewModel & LiveData | 2.7.0 | Gestión de estado |
| Coroutines | 1.7.3 | Programación asíncrona |
| Material 3 | Latest | Componentes de UI |

## 🔧 Configuración del Proyecto

### Prerrequisitos
- Android Studio Hedgehog o superior
- JDK 11 o superior
- Dispositivo Android o emulador con API 24+ (Android 7.0)

### Instalación

1. **Clonar el repositorio**
```bash
git clone [URL_DEL_REPOSITORIO]
cd CHASKI
```

2. **Abrir en Android Studio**
   - File → Open
   - Seleccionar la carpeta del proyecto
   - Esperar a que se sincronicen las dependencias

3. **Configurar la URL del Backend**
   
   El proyecto ya está configurado con la URL de producción:
   ```kotlin
   // RetrofitClient.kt
   private const val BASE_URL = "https://chaski-back-hcd4egb3epbpgxc9.chilecentral-01.azurewebsites.net/"
   ```

4. **Sincronizar Gradle**
   - Click en "Sync Now" cuando aparezca el banner
   - O: File → Sync Project with Gradle Files

5. **Ejecutar la aplicación**
   - Conectar un dispositivo Android o iniciar un emulador
   - Click en el botón "Run" (▶️) o presionar Shift+F10

## 📱 Uso de la Aplicación

### 1. Registro e Inicio de Sesión
- Al abrir la app, verás la pantalla de Login
- Si no tienes cuenta, haz click en "¿No tienes cuenta? Regístrate"
- Completa el formulario de registro con tus datos
- Inicia sesión con tu email y contraseña

### 2. Explorar Restaurantes
- Navega por la lista de restaurantes disponibles
- Usa la barra de búsqueda para encontrar restaurantes específicos
- Haz click en un restaurante para ver su menú

### 3. Agregar al Carrito
- En el detalle del restaurante, haz click en un producto
- Selecciona las opciones deseadas (próximamente)
- El producto se agregará al carrito
- El badge del carrito mostrará la cantidad de items

### 4. Realizar Pedido
- Haz click en el ícono del carrito
- Revisa tu pedido
- Ajusta cantidades si es necesario
- Haz click en "Continuar" para proceder al pago

### 5. Ver Historial
- Accede a "Mis Pedidos" desde el menú
- Revisa todos tus pedidos anteriores
- Haz click en un pedido para ver los detalles

## 🔐 Seguridad

- Las contraseñas son hasheadas en el backend con BCrypt
- Los datos de sesión se almacenan localmente con SharedPreferences
- Todas las comunicaciones con el backend usan HTTPS

## 🌐 API Backend

La aplicación se conecta a la API REST documentada en `API_Documentation.md`.

**URL Base:** `https://chaski-back-hcd4egb3epbpgxc9.chilecentral-01.azurewebsites.net/`

### Endpoints Principales
- `POST /api/usuarios/registro` - Registrar usuario
- `POST /api/usuarios/login` - Iniciar sesión
- `GET /api/restaurantes` - Listar restaurantes
- `GET /api/productos/restaurante/{id}` - Productos de restaurante
- `POST /api/pedidos` - Crear pedido
- `GET /api/pedidos/usuario/{id}` - Historial de pedidos

## 📋 Funcionalidades Pendientes (TODO)

- [ ] Bottom Sheet de personalización de productos
- [ ] Pantalla de gestión de direcciones
- [ ] Integración con Google Maps
- [ ] Pantalla de pago con Stripe
- [ ] Pantalla de confirmación de pedido
- [ ] Pantalla de detalle de pedido con timeline
- [ ] Pantalla de perfil de usuario
- [ ] Bottom Navigation Bar
- [ ] Notificaciones push para estado del pedido
- [ ] Sistema de favoritos
- [ ] Filtros avanzados (categorías, calificación, tiempo)
- [ ] Soporte para modo oscuro
- [ ] Animaciones con Lottie

## 🐛 Solución de Problemas

### Error de compilación
```bash
# Limpiar y reconstruir
./gradlew clean
./gradlew build
```

### Error de conexión con el backend
- Verifica que tengas conexión a Internet
- Comprueba que la URL del backend sea correcta
- Revisa los logs en Logcat para más detalles

### La app se cierra inesperadamente
- Revisa los logs en Logcat
- Asegúrate de tener permisos de Internet en el Manifest
- Verifica que el backend esté disponible

## 📝 Notas Técnicas

### Gestión de Estado
- **LiveData** para observar cambios en ViewModels
- **StateFlow** para el carrito de compras
- **Resource sealed class** para manejar estados de carga

### Validaciones
- Validaciones en tiempo real en formularios
- Mensajes de error específicos y amigables
- Deshabilitación de botones durante carga

### Manejo de Errores
- Try-catch en todas las llamadas de red
- Mensajes de error personalizados
- Botones de "Reintentar" cuando fallan las peticiones

## 👥 Contribuidores

- [Tu nombre aquí]

## 📄 Licencia

Este proyecto es parte de un ejercicio académico.

---

**Última actualización:** Enero 2025

