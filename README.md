# LlanquihueTourApp - Evaluación Sumativa Final (Semana 8)

## Descripción del Proyecto
Proyecto desarrollado para la asignatura **Desarrollo Orientado a Objetos I** (DUOC UC). Corresponde a la fase final del sistema para la agencia **Llanquihue Tour**, en la cual se integran **interfaces**, **herencia**, **polimorfismo con `instanceof`**, **colecciones genéricas (`ArrayList`)** y una **Interfaz Gráfica de Usuario (GUI)** interactiva con `JFrame` y `JOptionPane`.

---

## Arquitectura de Paquetes y Clases
El proyecto se organiza en tres paquetes principales para garantizar una separación limpia de responsabilidades:

```text
src/
├── model/                  <-- Dominio y POO
│   ├── Registrable.java    <-- Interfaz de comportamiento común (método abstracto mostrarResumen())
│   ├── RecursoAgencia.java <-- Clase base abstracta que implementa Registrable
│   ├── GuiaTuristico.java  <-- Subclase con credencial SERNATUR e idioma
│   ├── Vehiculo.java       <-- Subclase con patente y capacidad de pasajeros
│   └── ColaboradorExterno.java <-- Subclase con empresa y servicio prestado
├── data/                   <-- Colecciones e instanceof
│   └── GestorEntidades.java<-- Maneja ArrayList<Registrable> y reportes con instanceof
├── ui/                     <-- Interfaz Gráfica (Swing)
│   └── VentanaPrincipal.java<-- GUI interactiva con formularios JOptionPane y visor de reporte
└── app/                    <-- Ejecutable del sistema
    └── Main.java           <-- Clase principal con SwingUtilities.invokeLater()
```

---

## Principales Conceptos de POO Aplicados
1. **Interfaz (`Registrable`)**: Define el contrato común `mostrarResumen()`.
2. **Herencia**: `RecursoAgencia` es la superclase abstracta de la cual heredan `GuiaTuristico`, `Vehiculo` y `ColaboradorExterno`.
3. **Polimorfismo e `instanceof`**: `GestorEntidades` almacena objetos heterogéneos en una lista genérica `List<Registrable>` y utiliza `instanceof` para aplicar lógica diferenciada por tipo en tiempo de ejecución.
4. **GUI Interactiva**: Construida en el paquete `ui` con `JFrame`, `JTextArea`, `JButton` y cuadros de entrada de datos `JOptionPane`.

---

## Instrucciones de Compilación y Ejecución
1. Abrir el proyecto en **IntelliJ IDEA** marcando la carpeta `src` como *Sources Root*.
2. Asegurarse de tener configurado Java JDK 17 o superior en **File > Project Structure**.
3. Navegar al archivo `src/app/Main.java`.
4. Ejecutar haciendo clic derecho -> **Run 'Main.main()'** o presionando `Shift + F10`.
5. Se desplegará la interfaz gráfica interactiva en pantalla.
