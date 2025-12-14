@echo off
echo =====================================
echo  CHASKI - Instalacion y Construccion
echo =====================================
echo.

echo [1/3] Limpiando proyecto...
call gradlew.bat clean

echo.
echo [2/3] Sincronizando dependencias...
call gradlew.bat build --refresh-dependencies

echo.
echo [3/3] Construyendo aplicacion...
call gradlew.bat assembleDebug

echo.
echo =====================================
echo  Instalacion completada!
echo =====================================
echo.
echo Para ejecutar la app:
echo 1. Abre Android Studio
echo 2. File -^> Open -^> Selecciona esta carpeta
echo 3. Conecta un dispositivo o inicia un emulador
echo 4. Click en Run (boton verde de Play)
echo.
pause

