# 🎭 Project Inside Out - Mi Diario

Aplicación de consola desarrollada en **Java** que permite gestionar momentos vividos y asociarlos a diferentes emociones.

Cada momento contiene un identificador único, título, descripción, emoción, fecha en la que ocurrió, fecha de creación y fecha de modificación.

El proyecto ha sido desarrollado aplicando separación de responsabilidades, pruebas unitarias y control de cobertura de código.

---

## ✨ Funcionalidades

La aplicación permite:

* 🔐 Acceder al diario mediante contraseña.
* ➕ Añadir nuevos momentos vividos.
* 📖 Visualizar todos los momentos registrados.
* 🗑️ Eliminar un momento mediante su identificador.
* ✏️ Modificar un momento existente.
* 😊 Filtrar momentos por emoción.
* 📅 Filtrar momentos por fecha.
* 📄 Exportar todos los momentos a un archivo CSV.
* 🚪 Salir de la aplicación.

---

## 😊 Emociones disponibles

Cada momento tiene asociada una de las siguientes emociones:

1. Alegría
2. Tristeza
3. Ira
4. Asco
5. Miedo
6. Ansiedad
7. Envidia
8. Vergüenza
9. Aburrimiento
10. Nostalgia

---

## 🖥️ Menú de la aplicación

Una vez autenticado, el usuario puede acceder al menú principal:

```text
===== MI DIARIO =====
1. Añadir momento
2. Ver todos los momentos
3. Eliminar un momento
4. Modificar un momento
5. Filtrar momentos
6. Exportar momentos a CSV
7. Salir
Seleccione una opción:
```

---

## 🔐 Acceso protegido

Antes de acceder al diario, la aplicación solicita una contraseña.

Si la autenticación es correcta, el usuario puede acceder al menú principal. En caso contrario, se muestra un mensaje indicando que la contraseña es incorrecta.

Esta funcionalidad forma parte de los refinamientos añadidos al proyecto.

---

## 💾 Gestión de los momentos

Cada momento vivido contiene:

* Identificador.
* Título.
* Descripción.
* Emoción.
* Fecha del momento.
* Fecha de creación.
* Fecha de modificación.

Los momentos se almacenan durante la ejecución de la aplicación utilizando:

```java
Map<Integer, Moment>
```

El identificador permite localizar cada momento para posteriormente consultarlo, modificarlo o eliminarlo.

---

## 🔎 Filtrado de momentos

La aplicación permite consultar los momentos registrados mediante dos tipos de filtros:

### Por emoción

El usuario selecciona una de las emociones disponibles y se muestran los momentos asociados a ella.

### Por fecha

El usuario introduce una fecha y se muestran los momentos registrados para dicha fecha.

---

## ✏️ Modificación de momentos

El usuario puede modificar un momento existente indicando su identificador.

Es posible actualizar:

* Título.
* Descripción.
* Emoción.
* Fecha del momento.

Cuando se realiza una modificación, también se actualiza automáticamente la fecha de modificación del momento.

---

## 📄 Exportación a CSV

La aplicación permite exportar los momentos almacenados a un archivo:

```text
momentos.csv
```

El CSV contiene los siguientes campos:

```text
id,titulo,descripcion,emocion,fechaMomento,fechaCreacion,fechaModificacion
```

De esta forma, los momentos pueden conservarse o consultarse fuera de la aplicación.

---

## 🧱 Arquitectura del proyecto

El código está organizado en diferentes paquetes según su responsabilidad:

```text
src/
├── main/
│   └── java/
│       └── org/factoriaf5/project_inside_out/
│           ├── model/
│           │   ├── Emotion.java
│           │   └── Moment.java
│           ├── repository/
│           │   └── MomentRepository.java
│           ├── service/
│           │   ├── AuthenticationService.java
│           │   ├── CsvExportService.java
│           │   └── MomentService.java
│           ├── ui/
│           │   └── ConsoleUI.java
│           └── App.java
│
└── test/
    └── java/
        └── org/factoriaf5/project_inside_out/
            └── ...
```

### Responsabilidades

**Model**

Contiene las clases que representan los datos de la aplicación:

* `Moment`
* `Emotion`

**Repository**

Gestiona el almacenamiento y recuperación de los momentos mediante un `Map`.

**Service**

Contiene la lógica de negocio:

* Gestión de momentos.
* Autenticación.
* Exportación a CSV.

**UI**

`ConsoleUI` gestiona la interacción entre el usuario y la aplicación mediante la consola.

**App**

Es el punto de entrada de la aplicación y se encarga de crear y conectar sus diferentes componentes.

Esta estructura permite mantener una correcta **separación de responsabilidades**, siguiendo el principio de responsabilidad única (**SRP**) de SOLID.

---

## 🚀 Refinamientos implementados

Además de las funcionalidades iniciales solicitadas, se han desarrollado tres mejoras:

### ✏️ Modificar un momento vivido

Permite modificar los datos de un momento previamente registrado.

### 📄 Generar un archivo CSV

Permite exportar todos los momentos almacenados a un archivo CSV.

### 🔐 Acceso mediante contraseña

Protege el acceso al diario mediante autenticación.

---

## 🗂️ Gestión del proyecto

El desarrollo del proyecto se organiza mediante **historias de usuario y criterios de aceptación**.

Las historias principales y los refinamientos se gestionan mediante **Jira**, permitiendo visualizar y documentar las funcionalidades desarrolladas durante el proyecto.

![jira](images/historiasdeusuario.png)
---

## 🛠️ Tecnologías utilizadas

* Java 21
* Maven
* JUnit 5
* Mockito
* JaCoCo
* Git
* GitHub
* Jira
* Visual Studio Code

---

## 🧪 Tests

El proyecto dispone de pruebas automatizadas para comprobar el funcionamiento de sus diferentes componentes.

Se han realizado pruebas sobre:

* Creación de momentos.
* Visualización de momentos.
* Eliminación de momentos.
* Modificación de momentos.
* Filtrado por emoción.
* Filtrado por fecha.
* Autenticación.
* Exportación a CSV.
* Interacción con las diferentes opciones de la interfaz de consola.

Para las pruebas de `ConsoleUI` se utiliza **Mockito** para simular sus dependencias.

Los tests pueden ejecutarse mediante:

```bash
mvn test
```

Para limpiar el proyecto y ejecutar nuevamente todas las pruebas:

```bash
mvn clean test
```

---

## 📊 Cobertura de código

La cobertura de código se analiza mediante **JaCoCo**.

El proyecto alcanza una cobertura total aproximada del:

### ✅ 91%

Esto supera el mínimo del **70%** establecido en los requisitos del proyecto.

El informe generado por JaCoCo puede consultarse en:

```text
target/site/jacoco/index.html
```

---

## ▶️ Ejecución del proyecto

### Requisitos

Para ejecutar el proyecto es necesario disponer de:

* Java 21
* Maven
* Git

### Clonar el repositorio

```bash
git clone URL_DEL_REPOSITORIO
```

### Acceder al proyecto

```bash
cd project-java-consoleapp-inside-out
```

### Ejecutar los tests

```bash
mvn clean test
```
## 📊 Diagramas UML

Para representar la estructura y el funcionamiento de la aplicación se han realizado tres diagramas UML: diagrama de casos de uso, diagrama de secuencia y diagrama de clases.

### 👤 Diagrama de casos de uso

Este diagrama representa las principales acciones que puede realizar el usuario dentro de la aplicación.

```mermaid
flowchart LR
    U[Usuario]

    U --> A[Iniciar sesión]
    U --> B[Crear momento]
    U --> C[Ver momentos]
    U --> D[Modificar momento]
    U --> E[Eliminar momento]
    U --> F[Filtrar por emoción]
    U --> G[Filtrar por mes]
    U --> H[Exportar momentos a CSV]
    U --> I[Salir]
```

### 🔄 Diagrama de secuencia

Este diagrama representa el proceso que sigue la aplicación cuando el usuario crea un nuevo momento, desde la introducción de los datos hasta su almacenamiento.

```mermaid
sequenceDiagram
    actor Usuario
    participant UI as ConsoleUI
    participant S as MomentService
    participant R as MomentRepository

    Usuario->>UI: Selecciona "Crear momento"
    UI->>Usuario: Solicita título, descripción, emoción y fecha
    Usuario->>UI: Introduce los datos
    UI->>S: createMoment(...)
    S->>R: save(moment)
    R-->>S: Momento guardado
    S-->>UI: Devuelve el momento creado
    UI-->>Usuario: Muestra confirmación
```

### 🧩 Diagrama de clases

Este diagrama muestra las principales clases del proyecto, sus atributos y las relaciones existentes entre ellas.

```mermaid
classDiagram

    class App {
        +main(String[] args)
    }

    class ConsoleUI {
        -Scanner scanner
        -MomentService service
        -AuthenticationService authService
        -CsvExportService csvService
        +start()
    }

    class MomentService {
        -MomentRepository repository
        +createMoment()
        +listMoments()
        +deleteMoment()
        +updateMoment()
        +filterByEmotion()
        +filterByMonth()
    }

    class MomentRepository {
        -Map~Integer, Moment~ moments
        +save()
        +findById()
        +findAll()
        +deleteById()
    }

    class Moment {
        -int id
        -String title
        -String description
        -Emotion emotion
        -LocalDate momentDate
        -LocalDateTime createdAt
        -LocalDateTime updatedAt
    }

    class Emotion {
        <<enumeration>>
        ALEGRIA
        TRISTEZA
        IRA
        ASCO
        MIEDO
        ANSIEDAD
        ENVIDIA
        VERGUENZA
        ABURRIMIENTO
        NOSTALGIA
    }

    class AuthenticationService {
        -String PASSWORD
        +authenticate(String password)
    }

    class CsvExportService {
        +exportToCsv()
    }

    App --> ConsoleUI
    App --> MomentService
    App --> MomentRepository
    App --> AuthenticationService
    App --> CsvExportService

    ConsoleUI --> MomentService
    ConsoleUI --> AuthenticationService
    ConsoleUI --> CsvExportService

    MomentService --> MomentRepository
    MomentRepository --> Moment
    Moment --> Emotion
```

### Ejecutar la aplicación

La aplicación se inicia desde la clase:

```text
App.java
```

---

## 📌 Estado del proyecto

✅ Funcionalidades principales implementadas
✅ Refinamientos implementados
✅ Persistencia mediante `Map`
✅ Separación de responsabilidades
✅ Tests unitarios
✅ Mockito
✅ Cobertura superior al 70%
✅ Exportación CSV
✅ Autenticación
✅ Compilación correcta

---

## 👩‍💻 Autora

**Andrea Pérez González**

Proyecto desarrollado durante la formación de **Factoría F5**.
