# 🚀 Guía de Inicio Rápido - CHASKI

## ✅ Lo que ya está listo

He creado una aplicación Android completa de delivery de comida con las siguientes características:

### 📱 Funcionalidades Implementadas

1. **Autenticación Completa**
   - ✅ Pantalla de Login con validaciones
   - ✅ Pantalla de Registro con validaciones
   - ✅ Almacenamiento de sesión con SharedPreferences

2. **Navegación**
   - ✅ Navigation Compose configurado
   - ✅ Rutas de navegación definidas
   - ✅ Transiciones entre pantallas

3. **Pantalla Home**
   - ✅ Lista de restaurantes desde API
   - ✅ Búsqueda en tiempo real
   - ✅ Badge del carrito con contador
   - ✅ Cards con información completa

4. **Detalle de Restaurante**
   - ✅ Header con información del restaurante
   - ✅ Lista de productos del menú
   - ✅ Navegación fluida

5. **Carrito de Compras**
   - ✅ Agregar/editar/eliminar productos
   - ✅ Cálculo automático de totales
   - ✅ Validación por restaurante

6. **Mis Pedidos**
   - ✅ Historial de pedidos
   - ✅ Estados con colores
   - ✅ Formato de fecha

### 🏗️ Arquitectura

```
✅ MVVM Pattern
✅ Repository Pattern
✅ Retrofit para API REST
✅ LiveData & StateFlow
✅ Jetpack Compose UI
✅ Material Design 3
✅ Coil para imágenes
```

## 📦 Estructura del Proyecto

```
CHASKI/
├── app/
│   ├── src/main/java/com/example/chaski_front/
│   │   ├── data/
│   │   │   ├── model/          ✅ 8 modelos creados
│   │   │   ├── remote/         ✅ ApiService + RetrofitClient
│   │   │   ├── local/          ✅ UserPreferences
│   │   │   └── repository/     ✅ 5 repositorios
│   │   ├── ui/
│   │   │   ├── auth/           ✅ Login + Registro
│   │   │   ├── home/           ✅ HomeScreen + ViewModel
│   │   │   ├── restaurant/     ✅ RestauranteScreen + ViewModel
│   │   │   ├── cart/           ✅ CarritoScreen + ViewModel
│   │   │   ├── orders/         ✅ MisPedidosScreen + ViewModel
│   │   │   └── navigation/     ✅ Rutas definidas
│   │   ├── utils/              ✅ Resource sealed class
│   │   └── MainActivity.kt     ✅ Configurado
│   └── build.gradle.kts        ✅ Dependencias configuradas
└── README_APP.md               ✅ Documentación completa
```

## 🔧 Cómo Ejecutar

### Opción 1: Android Studio (Recomendado)

1. **Abrir Android Studio**
   ```
   File → Open → Seleccionar carpeta CHASKI
   ```

2. **Esperar Sync de Gradle**
   - Android Studio sincronizará automáticamente
   - Si no, click en "Sync Now"

3. **Conectar Dispositivo**
   - Conecta un teléfono Android con USB Debug habilitado
   - O inicia un emulador desde AVD Manager

4. **Ejecutar**
   - Click en el botón "Run" (▶️)
   - O presiona `Shift + F10`

### Opción 2: Script de Instalación

```cmd
cd C:\Users\HARRYSON\Documents\IDAT\Lunes\CHASKI
install.bat
```

Este script:
- Limpia el proyecto
- Descarga dependencias
- Compila la app

## 🌐 Conexión con Backend

La app ya está configurada para conectarse al backend:

```kotlin
BASE_URL = "https://chaski-back-hcd4egb3epbpgxc9.chilecentral-01.azurewebsites.net/"
```

### Endpoints Implementados

✅ `POST /api/usuarios/registro`
✅ `POST /api/usuarios/login`
✅ `GET /api/restaurantes`
✅ `GET /api/restaurantes/{id}`
✅ `GET /api/productos/restaurante/{id}`
✅ `POST /api/pedidos`
✅ `GET /api/pedidos/usuario/{id}`

## 🎨 Flujo de la Aplicación

```
1. INICIO
   ↓
2. LOGIN/REGISTRO
   ↓
3. HOME (Lista de Restaurantes)
   ↓
4. DETALLE RESTAURANTE (Menú)
   ↓
5. CARRITO
   ↓
6. [PENDIENTE] DIRECCIONES
   ↓
7. [PENDIENTE] PAGO
   ↓
8. [PENDIENTE] CONFIRMACIÓN
   ↓
9. MIS PEDIDOS
```

## ⚠️ Posibles Problemas y Soluciones

### Error: "Unresolved reference 'kapt'"
✅ **SOLUCIONADO** - Cambiado a KSP

### Error: "Unresolved reference 'observeAsState'"
✅ **SOLUCIONADO** - Agregada dependencia `runtime-livedata`

### Error: Build Failed
```cmd
# Solución:
cd C:\Users\HARRYSON\Documents\IDAT\Lunes\CHASKI
gradlew.bat clean
gradlew.bat build
```

### Error: Cannot resolve symbol
- File → Invalidate Caches → Invalidate and Restart

### La app no se conecta al backend
1. Verifica conexión a Internet
2. Comprueba que el backend esté activo
3. Revisa logs en Logcat

## 📝 Próximos Pasos (TODO)

Las siguientes funcionalidades están pendientes de implementación:

### Alta Prioridad
- [ ] Bottom Sheet de personalización de productos
- [ ] Pantalla de Direcciones
- [ ] Integración con Google Maps
- [ ] Pantalla de Pago
- [ ] Integración con Stripe

### Media Prioridad
- [ ] Pantalla de Confirmación de Pedido
- [ ] Pantalla de Detalle de Pedido con Timeline
- [ ] Pantalla de Perfil
- [ ] Bottom Navigation Bar
- [ ] Notificaciones Push

### Baja Prioridad
- [ ] Sistema de Favoritos
- [ ] Filtros Avanzados
- [ ] Modo Oscuro
- [ ] Animaciones con Lottie
- [ ] Caché con Room

## 📚 Documentación Adicional

- `README_APP.md` - Documentación completa del proyecto
- `API_Documentation.md` - Documentación del backend
- Cada archivo de código tiene comentarios explicativos

## 🧪 Testing

### Credenciales de Prueba
(Deberás registrarte o usar credenciales del backend)

```
Email: test@chaski.com
Password: test123
```

### Flujo de Prueba Recomendado

1. **Registrar nuevo usuario**
2. **Iniciar sesión**
3. **Explorar restaurantes**
4. **Buscar restaurantes**
5. **Ver menú de restaurante**
6. **Agregar productos al carrito**
7. **Revisar carrito**
8. **Ver historial de pedidos**

## 💡 Consejos

### Para Desarrollo

1. **Usa el Logcat**: Filtra por "chaski" para ver logs relevantes
2. **Network Inspector**: Android Studio → View → Tool Windows → App Inspection
3. **Layout Inspector**: Para inspeccionar la UI en tiempo real

### Para Debugging

```kotlin
// Los logs están habilitados en RetrofitClient
// Verás todas las peticiones HTTP en Logcat
```

## 🎯 Estado del Proyecto

| Componente | Estado |
|------------|--------|
| Modelos de Datos | ✅ 100% |
| API Service | ✅ 100% |
| Repositorios | ✅ 100% |
| ViewModels | ✅ 80% |
| Pantallas UI | ✅ 60% |
| Navegación | ✅ 100% |
| Testing | ⏳ 0% |

## 🚀 Listo para Ejecutar

Todo está configurado y listo. Simplemente:

1. Abre Android Studio
2. Abre el proyecto
3. Espera el sync de Gradle
4. Conecta un dispositivo
5. Click en Run

¡La app debería compilar y ejecutarse sin problemas!

---

**Creado por:** GitHub Copilot  
**Fecha:** Diciembre 2025  
**Versión:** 1.0.0

