# 🎶 OPPs i did it again 🎶

**Universidad:** Universidad de Buenos Aires

**Facultad:** Facultad de Ingeniería (FIUBA)

**Carrera:** Ingeniería en Informática

**Materia:** Paradigmas de la Programación

**Docente/Corrector:** Diego Essaya

**Integrantes:**
- Facundo Vila: 113308
- Maria Carolina Pizzul: 113244

---

# 📸 Image Filter 📸

Image Filter es una aplicación para procesamiento de imágenes. Permite cargar una imagen, armar una secuencia de filtros, aplicarlos en orden y finalmente guardar el resultado. La lógica de procesamiento está implementada en Clojure mientras que la interfaz gráfica usa Java con JavaFX. El procesamiento se ejecuta en un hilo separado para no bloquear la UI.

## Uso

1. **Abrir** una imagen desde *Archivo → Abrir*.
2. Seleccionar un filtro del selector y presionar **Agregar**.
3. Repetir para armar el pipeline.
4. Presionar **Aplicar** — mientras que los filtros se están aplicando la UI se deshabilita.
5. **Reset** limpia el pipeline y restaura la imagen original.
6. Guardar el resultado con *Archivo → Guardar* o *Guardar como*.

## Filtros disponibles

- Desaturar (por píxel).
- Invertir (por píxel).
- Brillo (por píxel) (se pide un entero entre -100 y 100).
- Difuminado (convolución).
- Realce (convolución).
- Bordes (convolución).

## Instrucciones de ejecución

1. Clonar el repositorio.
2. Abrir el proyecto en IntelliJ IDEA.
3. Asegurarse de tener configurado Java 17+ y Leiningen.
4. Ejecutar `lein run` desde la terminal integrada de IntelliJ.

Si se quiere correr directamente desde la terminal:

1. Instalar Leiningen:
    - Linux: `sudo apt install leiningen`

2. Correr el comando: ` lein run `

---

## Videos:
- Facundo Vila: https://youtu.be/2MbeLV_9uwo
- Maria Carolina Pizzul: https: https://youtu.be/7RrbxPLf0U0
