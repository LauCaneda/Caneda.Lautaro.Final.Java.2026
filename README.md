# Caneda.Lautaro.Final.Java.2026

## CRUD - Vehículos terrestres

### Sobre mí

Soy Lautaro Tomás Caneda, tengo 21 años y estudio la Tecnicatura Universitaria en Programación en la UTN de Avellaneda. Estoy próximo a comenzar mi cuarto y último cuatrimestre.

### Sobre el proyecto

La aplicación que desarrollé permite gestionar distintos tipos de vehículos terrestres, como autos, camiones y motos. A través de una interfaz gráfica creada con JavaFX, es posible administrar sus características, controlar el estado de las ruedas y el nivel de combustible, además de realizar distintas operaciones específicas según el tipo de vehículo.

El objetivo del proyecto fue aplicar los conceptos aprendidos durante la cursada de Programación II, utilizando programación orientada a objetos, colecciones, interfaces funcionales y manejo de archivos.

---

## Interfaz principal

La aplicación cuenta con una pantalla principal desde la cual se pueden visualizar, agregar, modificar, eliminar y administrar los vehículos registrados.


<img width="1198" height="707" alt="image" src="https://github.com/user-attachments/assets/ceab42f6-7dc5-41d7-ab42-3ed3fe2cca40" />

---

## Gestión de archivos

La aplicación permite guardar y cargar información utilizando distintos formatos de archivo:

- **DAT:** mediante serialización de objetos.
- **CSV:** para almacenar los datos en formato separado por comas.
- **JSON:** para guardar la información en una estructura organizada.
- **TXT:** para exportar listados de vehículos de forma legible.


<img width="707" height="151" alt="image" src="https://github.com/user-attachments/assets/98d3dea2-f8f3-4c25-a66a-613d5e7968c4" />

---

## Funcionalidades

Entre las principales funcionalidades de la aplicación se encuentran:

- **CRUD:** alta, baja, modificación y consulta de vehículos.
- **Tipos de vehículos:** gestión de autos, motos y camiones, cada uno con sus características particulares.
- **Viajes:** consumo de combustible y desgaste de ruedas según el tipo de vehículo.
- **Mantenimiento:** posibilidad de cambiar las ruedas y cargar combustible.
- **Búsqueda y filtrado:** búsqueda de vehículos y aplicación de distintos criterios de filtrado.
- **Ordenamiento:** organización de los vehículos mediante diferentes criterios.
- **Operaciones masivas:** aplicación de determinadas acciones sobre todos los vehículos registrados.

### Operaciones sobre vehículos

<img width="713" height="105" alt="image" src="https://github.com/user-attachments/assets/cb4e7bdd-fadd-4582-979e-699da269add1" />


### Búsqueda, filtrado y ordenamiento

<img width="504" height="88" alt="image" src="https://github.com/user-attachments/assets/6de3e526-3df3-429d-b98c-9ecf5051a468" />


---

## Diagrama UML

<img width="2490" height="1860" alt="uml final java caneda lautaro" src="https://github.com/user-attachments/assets/e6db6ae2-8d95-44a7-90c3-efca69590137" />

---

## Archivos de ejemplo

En el repositorio se incluyen archivos de ejemplo generados por la aplicación para demostrar el funcionamiento de los distintos formatos de almacenamiento.

- Archivo `.dat`
---
<img width="1426" height="258" alt="Captura de pantalla 2026-12-12 152954" src="https://github.com/user-attachments/assets/af97d2fb-bcf4-4d99-9e73-1f3821f63d74" />

---
- Archivo `.csv`
<img width="384" height="179" alt="Captura de pantalla 2026-12-12 152828" src="https://github.com/user-attachments/assets/b1a6d755-08d6-4deb-8880-4dcdf03ef341" />

---
- Archivo `.json`
<img width="408" height="616" alt="Captura de pantalla 2026-12-12 153012" src="https://github.com/user-attachments/assets/755d2781-5369-42b2-8668-17f45a80a4e0" />

---
- Archivo `.txt`
<img width="904" height="245" alt="Captura de pantalla 2026-12-12 152915" src="https://github.com/user-attachments/assets/96ab62de-eddd-4cf3-af2a-bcc2454382d5" />

---

## Ejecución del proyecto

El proyecto utiliza Maven para la gestión de dependencias y JavaFX para la interfaz gráfica.

Para ejecutarlo, se puede importar el proyecto desde un IDE compatible con Maven y ejecutar la clase principal de la aplicación.


