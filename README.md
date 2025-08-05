# Formulario con Validación Usando Clases Abstractas en Java

Proyecto educativo desarrollado en Java para demostrar el uso de **clases abstractas**, **herencia**, **clases anónimas**, **interfaces**, y **validadores personalizados** en la creación de un sistema de formularios HTML dinámicos con validación de campos.

## 🚀 Características

- Creación de elementos de formulario como `Input`, `Textarea`, y `Select` a partir de una clase abstracta `ElementoForm`.
- Validadores reutilizables y extensibles, incluyendo:
  - Campo requerido
  - Longitud mínima y máxima
  - Email válido
  - Número entero
- Validación de datos con mensajes personalizados por campo.
- Generación dinámica de HTML a partir de clases Java.
- Uso de clases anónimas para validadores específicos.

## 🧱 Estructura del Proyecto

src/
└── org/ismaelg/pooclasesabstractas/
├── EjemploForm.java
├── form/
│ ├── ElementoForm.java
│ ├── InputForm.java
│ ├── SelectForm.java
│ ├── TextareaForm.java
│ └── validador/
│ ├── Validador.java
│ ├── RequeridoValidador.java
│ ├── LargoValidador.java
│ ├── EmailValidador.java
│ ├── NumeroValidador.java
│ ├── NoNuloValidador.java
│ └── mensaje/
│ └── MensajeFormateable.java


## 📄 Ejemplo de Uso

java
InputForm username = new InputForm("username", "text");
username.addValidador(new RequeridoValidador());

InputForm email = new InputForm("email", "email");
email.addValidador(new RequeridoValidador());
email.addValidador(new EmailValidador());

if(!username.esValido()) {
    username.getErrores().forEach(System.out::println);
}

✅ Tecnologías Usadas
Java 8+

IntelliJ IDEA / cualquier IDE compatible con Java

💡 Aprendizajes Clave
Uso de clases abstractas para diseño extensible.

Aplicación del principio Open/Closed (SOLID).

Separación de responsabilidades entre lógica de renderizado y validación.

Patrón de diseño Template Method para validación y generación HTML.

📦 Instalación
1- Clona el repositorio:
git clone https://github.com/IsmaelGarcia2/formulario-validacion-abstracta-java.git
2-Abre el proyecto con tu IDE (IntelliJ IDEA, NetBeans, Eclipse, etc).
3-Ejecuta la clase EjemploForm.java para ver el formulario y la validación en acción.

🧑‍💻 Autor
Ismael García Aquino
LinkedIn
Backend & Web Developer - Java, PHP, SQL, HTML/CSS

📄 Licencia
Este proyecto es de uso educativo y libre bajo la licencia MIT.
