# Sistema de Gestión de Inventarios con Polimorfismo

Este proyecto implementa un sistema de gestión de inventarios en Java que utiliza **polimorfismo**, **clases abstractas** e **interfaces** para manejar distintos tipos de productos. El objetivo es demostrar cómo la programación orientada a objetos permite modelar comportamientos comunes y específicos en una jerarquía de clases.

## Características principales

- Clase abstracta `Producto` que define atributos y métodos comunes.
- Subclases especializadas (`Electronico`, `Alimento`, `Ropa`) que heredan de `Producto` y sobrescriben métodos clave.
- Interfaces `Inventariable` y `Descuentable` para enlazar comportamientos específicos.
- Gestión de inventario mediante la clase `Inventario`, que opera de forma polimórfica sobre colecciones de productos.
- Aplicación interactiva (`SistemaInventario`) que permite:
  - Agregar, buscar y eliminar productos.
  - Gestionar stock disponible.
  - Aplicar descuentos cuando corresponda.
  - Visualizar estadísticas del inventario.

## Diagrama de clases

```mermaid
classDiagram
    direction TB

    class Inventariable {
        <<interface>>
        +agregarStock(cantidad)
        +reducirStock(cantidad)
        +estaDisponible()
        +obtenerCantidadStock()
    }

    class Descuentable {
        <<interface>>
        +aplicarDescuento(porcentaje)
        +obtenerPrecioFinal()
    }

    class Producto {
        <<abstract>>
        -id: String
        -nombre: String
        -precio: double
        -cantidad: int
        -categoria: String
        +calcularValorTotal()*
        +mostrarInformacion()*
        +obtenerDescripcionEspecifica()*
    }

    class Electronico {
        -marca: String
        -garantiaMeses: int
        -porcentajeDescuento: double
    }

    class Alimento {
        -fechaCaducidad: LocalDate
        -refrigerado: boolean
    }

    class Ropa {
        -talla: String
        -material: String
        -temporada: String
        -porcentajeDescuento: double
    }

    class Inventario {
        -productos: List<Producto>
    }

    Inventariable <|.. Producto
    Descuentable <|.. Electronico
    Descuentable <|.. Ropa
    Producto <|-- Electronico
    Producto <|-- Alimento
    Producto <|-- Ropa
    Inventario --> Producto
```

## Estructura del proyecto

```
src/
├── aplicacion/
│   └── SistemaInventario.java
├── gestion/
│   └── Inventario.java
├── interfaces/
│   ├── Descuentable.java
│   └── Inventariable.java
└── modelo/
    ├── Alimento.java
    ├── Electronico.java
    ├── Producto.java
    └── Ropa.java
```

## Requisitos

- Java 11 o superior.

## Ejecución

Compilar todas las clases:

```bash
javac -d out $(find src -name "*.java")
```

Ejecutar el programa principal:

```bash
java -cp out aplicacion.SistemaInventario
```

## Pruebas manuales sugeridas

1. Ejecuta la aplicación y utiliza el menú para agregar distintos productos.
2. Aplica descuentos a productos `Electronico` o `Ropa` y verifica el precio final.
3. Reduce el stock de un producto hasta agotarlo y valida que no aparezca como disponible.
4. Consulta las estadísticas del inventario y observa cómo el sistema utiliza polimorfismo para calcular los totales.

## Licencia

Este proyecto se distribuye bajo la Licencia MIT.
