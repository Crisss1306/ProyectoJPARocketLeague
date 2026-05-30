# Documentación del Proyecto: ProyectoJPARocketLeague

**Autor:** Cristian García Baena  
**Fecha:** Mayo 2026  
**Asignatura:** Bases de Datos - JPA  
**Entorno:** Java 23, Maven, EclipseLink JPA 2.7, MySQL 8, Swing  

---

## Índice

1. [Introducción](#1-introducción)
2. [Estructura del proyecto](#2-estructura-del-proyecto)
3. [Base de datos BD_RL](#3-base-de-datos-bd_rl)
4. [Entidades JPA](#4-entidades-jpa)
5. [Controladores](#5-controladores)
6. [Vistas (Interfaz gráfica)](#6-vistas-interfaz-gráfica)
7. [Utilidad de Backup](#7-utilidad-de-backup)
8. [Clase principal](#8-clase-principal)
9. [Configuración de Maven](#9-configuración-de-maven)
10. [Configuración de JPA (persistence.xml)](#10-configuración-de-jpa-persistencexml)
11. [Control de versiones](#11-control-de-versiones)
12. [Cómo ejecutar el proyecto](#12-cómo-ejecutar-el-proyecto)

---

## 1. Introducción

Este proyecto es una aplicación de escritorio desarrollada en Java que permite gestionar una base de datos de un videojuego estilo *Rocket League* mediante interfaces gráficas (Swing) y JPA (Java Persistence API) con EclipseLink.

El proyecto implementa un **CRUD completo** (Crear, Leer, Actualizar, Eliminar) sobre 9 tablas relacionadas, manteniendo la integridad referencial en todo momento. Además, incluye un sistema de copias de seguridad en CSV y restauración de las mismas.

### Tecnologías utilizadas

| Tecnología | Versión | Propósito |
|---|---|---|
| Java | 23 | Lenguaje de programación |
| Maven | 3.9 | Gestión de dependencias y build |
| EclipseLink JPA | 2.7.12 | ORM (Object-Relational Mapping) |
| MySQL | 8 | Base de datos relacional |
| Swing | - | Interfaz gráfica de usuario |
| Git | - | Control de versiones |

---

## 2. Estructura del proyecto

```
ProyectoJPARocketLeague/
├── BD_RL.sql                        # Script de creación de la BD
├── pom.xml                          # Configuración Maven
├── .gitignore                       # Archivos ignorados por Git
└── src/main/
    ├── java/
    │   ├── daw/
    │   │   └── TareaFinalCristian.java       # Clase principal (main)
    │   ├── entidades/                        # 9 clases Entidad JPA
    │   │   ├── Equipo.java
    │   │   ├── Jugador.java
    │   │   ├── Perfiljugador.java
    │   │   ├── Torneo.java
    │   │   ├── Participaciontorneo.java
    │   │   ├── Vehiculo.java
    │   │   ├── Partida.java
    │   │   ├── Inventario.java
    │   │   └── Estadistica.java
    │   ├── controladores/                    # 9 clases Controlador
    │   │   ├── EquipoController.java
    │   │   ├── JugadorController.java
    │   │   ├── PerfiljugadorController.java
    │   │   ├── TorneoController.java
    │   │   ├── ParticipaciontorneoController.java
    │   │   ├── VehiculoController.java
    │   │   ├── PartidaController.java
    │   │   ├── InventarioController.java
    │   │   └── EstadisticaController.java
    │   ├── views/                             # Capa de presentación
    │   │   ├── MainFrame.java                 # Ventana principal
    │   │   ├── InsertDialog.java              # Diálogo de inserción
    │   │   └── UpdateDialog.java              # Diálogo de actualización
    │   └── util/
    │       └── BackupManager.java             # Copias de seguridad CSV
    └── resources/
        └── META-INF/
            └── persistence.xml               # Configuración JPA
```

### Explicación de los paquetes

- **`daw`**: Contiene la clase principal con el método `main()` que inicia la aplicación.
- **`entidades`**: Clases que representan las tablas de la base de datos como objetos Java. Mapean cada columna a un atributo usando anotaciones JPA.
- **`controladores`**: Clases que encapsulan la lógica de acceso a datos (CRUD) usando `EntityManager` de JPA.
- **`views`**: Componentes de la interfaz gráfica (Swing JFrame y JDialog).
- **`util`**: Utilidades transversales como el gestor de backups.

---

## 3. Base de datos BD_RL

### 3.1 Esquema relacional

La base de datos `BD_RL` modela un sistema de gestión de competiciones de *Rocket League* con 9 tablas:

```
┌──────────┐       ┌──────────────┐       ┌─────────────────┐
│  EQUIPO  │1──N──>│   JUGADOR    │1──1──>│ PERFILJUGADOR   │
└──────────┘       └──────────────┘       └─────────────────┘
     │                    │
     │                    │
     │                    └──────────────────┐
     │                                       │
     │1──N──┐                     ┌──────────┤
     │      │                     │          │
     v      v                     v          v
┌──────────┐    ┌───────────┐  ┌───────────┐
│ TORNEO   │1──N>│PARTICIPAC.│  │ INVENTARIO│
└──────────┘    └───────────┘  └───────────┘
     │
     │1──N──┐
     v      v
┌───────────┐  ┌───────────────┐
│  PARTIDA  │  │  ESTADISTICA  │
└───────────┘  └───────────────┘
     │                 │
     │                 │
     v                 v
  ┌────────┐      ┌──────────┐
  │ EQUIPO │      │ VEHICULO │
  │ (1-N)  │      │  (1-N)   │
  └────────┘      └──────────┘
```

### 3.2 Listado de tablas y columnas

| Tabla | Columnas | Clave foránea |
|---|---|---|
| **EQUIPO** | equipo_id (PK), nombre_equipo, pais, fecha_creacion | - |
| **JUGADOR** | jugador_id (PK), equipo_id, nickname, email, plataforma, fecha_registro | equipo_id → EQUIPO |
| **PERFILJUGADOR** | perfil_id (PK), jugador_id, rango, region, idioma, rol_preferido | jugador_id → JUGADOR |
| **TORNEO** | torneo_id (PK), nombre, fecha_inicio, fecha_fin, organizador, formato | - |
| **PARTICIPACIONTORNEO** | participacion_id (PK), equipo_id, torneo_id, estado, posicion_final | equipo_id → EQUIPO, torneo_id → TORNEO |
| **VEHICULO** | vehiculo_id (PK), nombre, tipo_vehiculo, hitbox | - |
| **PARTIDA** | partida_id (PK), torneo_id, equipo_local_id, equipo_visitante_id, fecha_partida, resultado, mapa | torneo_id → TORNEO, equipo_local_id → EQUIPO, equipo_visitante_id → EQUIPO |
| **INVENTARIO** | inventario_id (PK), jugador_id, nombre_item, fecha_obtencion, equipado, tipo_item, rareza | jugador_id → JUGADOR |
| **ESTADISTICA** | estadistica_id (PK), jugador_id, partida_id, vehiculo_id, goles, asistencias, paradas, puntos | jugador_id → JUGADOR, partida_id → PARTIDA, vehiculo_id → VEHICULO |

### 3.3 Script SQL

El archivo `BD_RL.sql` contiene:
- `CREATE DATABASE IF NOT EXISTS BD_RL` - Crea la base de datos si no existe
- 9 sentencias `CREATE TABLE` con sus claves primarias (`AUTO_INCREMENT`) y foráneas (`FOREIGN KEY`)
- 5 registros de ejemplo por tabla para pruebas (45 registros en total)

**Importante:** Se ha añadido `AUTO_INCREMENT` a todas las claves primarias para que JPA pueda generar IDs automáticamente con `GenerationType.IDENTITY`.

---

## 4. Entidades JPA

Las entidades son clases Java anotadas con `@Entity` que representan tablas de la base de datos. Cada instancia de una entidad equivale a una fila de la tabla.

### 4.1 Anotaciones JPA utilizadas

| Anotación | Propósito |
|---|---|
| `@Entity` | Marca la clase como entidad JPA |
| `@Table(name = "...")` | Especifica el nombre de la tabla en BD |
| `@Id` | Marca el campo como clave primaria |
| `@GeneratedValue(strategy = GenerationType.IDENTITY)` | Genera automáticamente el ID (AUTO_INCREMENT) |
| `@Basic(optional = false)` | Indica que el campo es obligatorio |
| `@Column(name = "...")` | Mapea el atributo a la columna de la tabla |
| `@ManyToOne` | Relación N:1 (la tabla tiene la FK) |
| `@OneToMany(mappedBy = "...")` | Relación 1:N (la otra tabla tiene la FK) |
| `@OneToOne` | Relación 1:1 |
| `@JoinColumn` | Especifica la columna de la FK |
| `@Temporal(TemporalType.DATE)` | Formato de fecha (DATE, TIME, TIMESTAMP) |
| `@NamedQueries` / `@NamedQuery` | Consultas JPQL predefinidas |

### 4.2 Ejemplo detallado: Entidad Jugador

```java
@Entity
@Table(name = "jugador")
@NamedQueries({
    @NamedQuery(name = "Jugador.findAll", query = "SELECT j FROM Jugador j"),
    @NamedQuery(name = "Jugador.findById", query = "SELECT j FROM Jugador j WHERE j.jugadorId = :id"),
    @NamedQuery(name = "Jugador.findByNickname", query = "SELECT j FROM Jugador j WHERE j.nickname = :nickname")})
public class Jugador implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "jugador_id")
    private Integer jugadorId;

    @Column(name = "nickname")
    private String nickname;

    @Column(name = "email")
    private String email;

    @Column(name = "plataforma")
    private String plataforma;

    @Column(name = "fecha_registro")
    @Temporal(TemporalType.DATE)
    private Date fechaRegistro;

    // Relación N:1 con Equipo (muchos jugadores pertenecen a un equipo)
    @JoinColumn(name = "equipo_id", referencedColumnName = "equipo_id")
    @ManyToOne
    private Equipo equipo;

    // Relación 1:1 con Perfiljugador (cada jugador tiene un perfil)
    @OneToOne(mappedBy = "jugador", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private Perfiljugador perfil;

    // Relación 1:N con Inventario (un jugador puede tener muchos items)
    @OneToMany(mappedBy = "jugador", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private Collection<Inventario> inventarioCollection;

    // Relación 1:N con Estadistica (un jugador tiene muchas estadísticas)
    @OneToMany(mappedBy = "jugador", cascade = CascadeType.PERSIST, orphanRemoval = true)
    private Collection<Estadistica> estadisticaCollection;
    ...
}
```

**Explicación de `implements Serializable`:**  
Es una buena práctica en JPA porque permite que los objetos entidad sean serializados, necesario para ciertos mecanismos internos de JPA como cachés de segundo nivel o paso de objetos entre capas.

**Explicación de `cascade = CascadeType.PERSIST`:**  
Cuando se persiste un Jugador, automáticamente se persisten también sus objetos relacionados (Inventario, Estadística, Perfil). Esto evita tener que persistir manualmente cada objeto hijo.

**Explicación de `orphanRemoval = true`:**  
Si se elimina un elemento de la colección (por ejemplo, se quita un item del inventario), ese registro se elimina automáticamente de la base de datos. Esto evita datos huérfanos.

### 4.3 Relaciones entre entidades

#### 4.3.1 Relación @ManyToOne (N:1)

Ejemplo: Varios jugadores pertenecen a un equipo.

```java
// En Jugador.java (lado propietario - tiene la FK)
@JoinColumn(name = "equipo_id", referencedColumnName = "equipo_id")
@ManyToOne
private Equipo equipo;
```

```java
// En Equipo.java (lado inverso)
@OneToMany(mappedBy = "equipo", cascade = CascadeType.PERSIST, orphanRemoval = true)
private Collection<Jugador> jugadorCollection;
```

El lado propietario (`@JoinColumn`) es el que tiene la clave foránea en la tabla. El lado inverso usa `mappedBy` con el nombre del atributo en la clase propietaria.

#### 4.3.2 Relación @OneToOne (1:1)

Ejemplo: Cada jugador tiene exactamente un perfil.

```java
// En Perfiljugador.java (lado propietario - tiene la FK)
@JoinColumn(name = "jugador_id", referencedColumnName = "jugador_id")
@OneToOne
private Jugador jugador;
```

```java
// En Jugador.java (lado inverso)
@OneToOne(mappedBy = "jugador", cascade = CascadeType.PERSIST, orphanRemoval = true)
private Perfiljugador perfil;
```

#### 4.3.3 Métodos helper para relaciones bidireccionales

Para mantener la sincronización en ambos lados de la relación, se implementan métodos helper:

```java
// En Equipo.java - añadir un jugador al equipo
public void addJugador(Jugador jugador) {
    this.jugadorCollection.add(jugador);
    jugador.setEquipo(this);  // Sincronización bidireccional
}

public void removeJugador(Jugador jugador) {
    this.jugadorCollection.remove(jugador);
    jugador.setEquipo(null);  // Romper relación
}
```

### 4.4 Named Queries

Las `@NamedQuery` son consultas JPQL predefinidas en la entidad. Ventajas:
- Se definen una vez y se reutilizan en todo el código
- El proveedor JPA puede optimizarlas en el arranque
- El código queda más limpio al no tener consultas JPQL dispersas

```java
@NamedQuery(name = "Jugador.findByNickname",
            query = "SELECT j FROM Jugador j WHERE j.nickname = :nickname")
```

Se ejecutan así en el controlador:
```java
em.createNamedQuery("Jugador.findByNickname", Jugador.class)
    .setParameter("nickname", "SpeedPro")
    .getResultList();
```

### 4.5 Las 9 entidades del proyecto

| Entidad | Atributos | Relaciones |
|---|---|---|
| **Equipo** | equipoId, nombreEquipo, pais, fechaCreacion | 1:N con Jugador, 1:N con Participaciontorneo, 1:N con Partida (local y visitante) |
| **Jugador** | jugadorId, nickname, email, plataforma, fechaRegistro | N:1 con Equipo, 1:1 con PerfilJugador, 1:N con Inventario, 1:N con Estadistica |
| **Perfiljugador** | perfilId, rango, region, idioma, rolPreferido | 1:1 con Jugador |
| **Torneo** | torneoId, nombre, fechaInicio, fechaFin, organizador, formato | 1:N con Participaciontorneo, 1:N con Partida |
| **Participaciontorneo** | participacionId, estado, posicionFinal | N:1 con Equipo, N:1 con Torneo |
| **Vehiculo** | vehiculoId, nombre, tipoVehiculo, hitbox | 1:N con Estadistica |
| **Partida** | partidaId, fechaPartida, resultado, mapa | N:1 con Torneo, N:1 con Equipo (local), N:1 con Equipo (visitante), 1:N con Estadistica |
| **Inventario** | inventarioId, nombreItem, fechaObtencion, equipado, tipoItem, rareza | N:1 con Jugador |
| **Estadistica** | estadisticaId, goles, asistencias, paradas, puntos | N:1 con Jugador, N:1 con Partida, N:1 con Vehiculo |

---

## 5. Controladores

Los controladores encapsulan toda la lógica de acceso a la base de datos. Cada entidad tiene su propio controlador. Siguen el patrón **DAO (Data Access Object)**.

### 5.1 Estructura común de un Controlador

Todos los controladores comparten la misma estructura:

```java
public class EquipoController {

    private final EntityManagerFactory emf;

    public EquipoController() {
        // Crea la fábrica de EntityManager a partir de la unidad de persistencia
        this.emf = Persistence.createEntityManagerFactory("BD_RL");
    }

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
    ...
}
```

#### ¿Qué es EntityManagerFactory?

`EntityManagerFactory` es un objeto pesado (thread-safe) que se crea una única vez por cada unidad de persistencia. Es responsable de crear instancias de `EntityManager`.

#### ¿Qué es EntityManager?

`EntityManager` es el objeto principal de JPA para interactuar con la base de datos. Cada operación (o transacción) necesita su propio `EntityManager`. No es thread-safe y debe cerrarse después de usar.

### 5.2 Métodos CRUD estándar

Cada controlador implementa estos 6 métodos:

#### 5.2.1 `create(T entity)` - INSERT

```java
public void create(Equipo equipo) {
    EntityManager em = getEntityManager();
    EntityTransaction tx = em.getTransaction();
    try {
        tx.begin();          // Inicia transacción
        em.persist(equipo);  // Guarda el objeto en BD
        tx.commit();         // Confirma transacción
    } catch (Exception ex) {
        if (tx.isActive()) {
            tx.rollback();   // Deshace cambios si hay error
        }
        throw new RuntimeException("Error al crear equipo", ex);
    } finally {
        em.close();          // Cierra el EntityManager
    }
}
```

**Explicación del flujo:**
1. Se obtiene un `EntityManager` nuevo
2. Se inicia una transacción con `tx.begin()`
3. `em.persist(equipo)` inserta el objeto en la base de datos (genera un INSERT SQL)
4. `tx.commit()` confirma permanentemente los cambios
5. Si algo falla, `tx.rollback()` deshace cualquier cambio parcial
6. Finalmente, `em.close()` libera recursos

#### 5.2.2 `findById(Integer id)` - SELECT por clave primaria

```java
public Equipo findById(Integer id) {
    EntityManager em = getEntityManager();
    try {
        return em.find(Equipo.class, id);  // Busca por PK
    } finally {
        em.close();
    }
}
```

`em.find()` es el método más eficiente para buscar por clave primaria. No necesita transacción porque es de solo lectura.

#### 5.2.3 `findAll()` - SELECT todos

```java
public List<Equipo> findAll() {
    EntityManager em = getEntityManager();
    try {
        return em.createNamedQuery("Equipo.findAll", Equipo.class).getResultList();
    } finally {
        em.close();
    }
}
```

Usa la `@NamedQuery` definida en la entidad. El segundo parámetro `Equipo.class` indica el tipo de resultado esperado.

#### 5.2.4 `update(T entity)` - UPDATE

```java
public void update(Equipo equipo) {
    EntityManager em = getEntityManager();
    EntityTransaction tx = em.getTransaction();
    try {
        tx.begin();
        em.merge(equipo);   // Sincroniza el objeto con BD
        tx.commit();
    } catch (Exception ex) {
        if (tx.isActive()) tx.rollback();
        throw new RuntimeException("Error al actualizar equipo", ex);
    } finally {
        em.close();
    }
}
```

`em.merge()` actualiza el registro existente en la base de datos. Si el objeto no existe, lo inserta. Merge es diferente de persist: merge puede trabajar con objetos detached (que no están gestionados por el EntityManager actual).

#### 5.2.5 `delete(Integer id)` - DELETE por ID

```java
public void delete(Integer id) {
    EntityManager em = getEntityManager();
    EntityTransaction tx = em.getTransaction();
    try {
        tx.begin();
        Equipo equipo = em.find(Equipo.class, id);  // Carga la entidad
        if (equipo != null) {
            em.remove(equipo);  // Elimina la entidad
        }
        tx.commit();
    } catch (Exception ex) {
        if (tx.isActive()) tx.rollback();
        throw new RuntimeException("Error al eliminar equipo", ex);
    } finally {
        em.close();
    }
}
```

JPA requiere que el objeto a eliminar esté **gestionado** (managed) por el EntityManager actual. Por eso primero se busca con `find()` y luego se elimina con `remove()`.

**Importante para integridad referencial:**  
Cuando se elimina un `Equipo`, JPA elimina en cascada sus `Jugador` asociados (si la relación lo especifica con `cascade`). Esto mantiene la integridad referencial.

#### 5.2.6 `deleteAll()` - DELETE todos

```java
public void deleteAll() {
    EntityManager em = getEntityManager();
    EntityTransaction tx = em.getTransaction();
    try {
        tx.begin();
        // Borra en orden inverso a las FK para respetar integridad referencial
        em.createNativeQuery("DELETE FROM estadistica").executeUpdate();
        em.createNativeQuery("DELETE FROM inventario").executeUpdate();
        em.createNativeQuery("DELETE FROM perfiljugador").executeUpdate();
        em.createNativeQuery("DELETE FROM jugador").executeUpdate();
        em.createNativeQuery("DELETE FROM participaciontorneo").executeUpdate();
        em.createNativeQuery("DELETE FROM partida").executeUpdate();
        em.createNativeQuery("DELETE FROM equipo").executeUpdate();
        // Reinicia el autoincremento
        em.createNativeQuery("ALTER TABLE BD_RL.equipo AUTO_INCREMENT = 1").executeUpdate();
        tx.commit();
    } catch (Exception ex) {
        if (tx.isActive()) tx.rollback();
        throw new RuntimeException("Error al eliminar todos", ex);
    } finally {
        em.close();
    }
}
```

**Integridad referencial:** Se borra en el orden correcto: primero las tablas con claves foráneas (hijas) y luego las que tienen las PK (padres). Si se eliminara `EQUIPO` primero, MySQL lanzaría un error por las FK.

### 5.3 Controladores específicos del proyecto

| Controlador | Entidad que gestiona | Observaciones |
|---|---|---|
| `EquipoController` | Equipo | deleteAll borra todas las tablas hijas en cascada |
| `JugadorController` | Jugador | deleteAll borra estadistica, inventario, perfiljugador |
| `PerfiljugadorController` | Perfiljugador | Solo borra su propia tabla |
| `TorneoController` | Torneo | deleteAll borra estadistica, partida, participaciontorneo |
| `ParticipaciontorneoController` | Participaciontorneo | Solo borra su propia tabla |
| `VehiculoController` | Vehiculo | deleteAll borra estadistica primero |
| `PartidaController` | Partida | deleteAll borra estadistica primero |
| `InventarioController` | Inventario | Solo borra su propia tabla |
| `EstadisticaController` | Estadistica | Solo borra su propia tabla |

---

## 6. Vistas (Interfaz gráfica)

La interfaz gráfica está construida con **Java Swing** y sigue el patrón de diseño **MVC (Modelo-Vista-Controlador)** de manera implícita:
- **Modelo:** Entidades JPA
- **Controlador:** Controladores DAO
- **Vista:** Componentes Swing

### 6.1 MainFrame - Ventana principal

`MainFrame.java` extiende `JFrame` y es la ventana principal de la aplicación.

#### Componentes de la interfaz:

```
┌─────────────────────────────────────────────────────┐
│ [Seleccionar tabla: [Equipo       ▾]                │
├─────────────────────────────────────────────────────┤
│                                                     │
│  ┌─────────────────────────────────────────────────┐│
│  │  Datos                                          ││
│  │  ┌──────┬────────────┬──────┬──────────────────┐││
│  │  │ ID   │ Nombre Eq. │ País │ Fecha Creación   │││
│  │  ├──────┼────────────┼──────┼──────────────────┤││
│  │  │ 1    │ Málaga     │España│ 2023-01-10       │││
│  │  │ 2    │ PSG        │Fran. │ 2023-02-15       │││
│  │  └──────┴────────────┴──────┴──────────────────┘││
│  └─────────────────────────────────────────────────┘│
│                                                     │
│ [Insertar] [Actualizar] [Eliminar] [Refrescar]      │
│ ─────────────────────────────────────────────────── │
│ [Crear Backup] [Restaurar Backup] ─── [Salir]       │
└─────────────────────────────────────────────────────┘
```

#### Explicación del JComboBox (selector de tabla)

```java
tablaCombo = new JComboBox<>(new String[]{
    "Equipo", "Jugador", "PerfilJugador", "Torneo",
    "ParticipacionTorneo", "Vehiculo", "Partida",
    "Inventario", "Estadistica"
});
tablaCombo.addActionListener(e -> loadTable((String) tablaCombo.getSelectedItem()));
```

Al seleccionar una tabla, se llama a `loadTable()` que:
1. Define las columnas adecuadas según la tabla
2. Llama al controlador correspondiente (`findAll()`)
3. Rellena el `DefaultTableModel` con los datos

#### Explicación del DefaultTableModel

```java
tableModel = new DefaultTableModel() {
    @Override public boolean isCellEditable(int row, int column) {
        return false;  // Ninguna celda es editable directamente
    }
};
```

Se hace no editable para que el usuario solo pueda modificar datos a través de los diálogos (InsertDialog y UpdateDialog), garantizando que las validaciones se ejecuten.

#### Método `loadData()`

```java
private void loadData(String[] columns, List<?> data) {
    tableModel.setColumnIdentifiers(columns);
    tableModel.setRowCount(0);  // Limpia la tabla
    for (Object obj : data) {
        if (obj instanceof Equipo e) {
            tableModel.addRow(new Object[]{
                e.getEquipoId(),
                e.getNombreEquipo(),
                e.getPais(),
                fmtDate(e.getFechaCreacion(), sdf)
            });
        } else if (obj instanceof Jugador e) { ... }
        // ... resto de entidades
    }
}
```

Usa `instanceof` con pattern matching (Java 16+) para determinar el tipo de cada objeto y extraer sus atributos.

### 6.2 InsertDialog - Diálogo de inserción

`InsertDialog.java` extiende `JDialog` (modal) y se abre al pulsar "Insertar".

#### ¿Qué es un JDialog modal?

Un `JDialog(true)` bloquea la interacción con la ventana padre hasta que se cierra. Esto garantiza que el usuario complete o cancele la operación antes de seguir.

#### Generación dinámica de campos

```java
private void initFields() {
    switch (tabla) {
        case "Equipo" -> {
            addField("Nombre Equipo", new JTextField(20));
            addField("País", new JTextField(20));
            addField("Fecha Creación (yyyy-MM-dd)", new JTextField(20));
        }
        case "Jugador" -> {
            addField("Equipo ID", new JTextField(20));
            addField("Nickname", new JTextField(20));
            // ...
        }
    }
}
```

Cada tabla tiene su propio conjunto de campos. Se usa `addField()` que añade un `JLabel` y un `JComponent` (normalmente `JTextField` o `JComboBox`) a un `GridBagLayout`.

#### GridBagLayout

Es el gestor de diseño más flexible de Swing. Permite posicionar componentes en una cuadrícula con control preciso sobre el espaciado y la alineación. Se usa aquí para alinear etiquetas a la izquierda y campos a la derecha.

#### Método `guardar()`

```java
private void guardar() {
    try {
        switch (tabla) {
            case "Equipo" -> {
                Equipo e = new Equipo(
                    getVal("Nombre Equipo"),
                    getVal("País"),
                    getDate("Fecha Creación (yyyy-MM-dd)")
                );
                equipoController.create(e);
            }
            case "Jugador" -> {
                Integer eqId = getInt("Equipo ID");
                Equipo eq = eqId != null ? equipoController.findById(eqId) : null;
                Jugador j = new Jugador(
                    getVal("Nickname"),
                    getVal("Email"),
                    getVal("Plataforma"),
                    getDate("Fecha Registro (yyyy-MM-dd)"),
                    eq
                );
                jugadorController.create(j);
            }
            // ... resto de tablas
        }
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this,
            "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
```

Para tablas con FK (como `Jugador` que tiene `equipo_id`), se busca la entidad padre con `findById()` antes de crear la nueva entidad.

### 6.3 UpdateDialog - Diálogo de actualización

Similar a `InsertDialog` pero:
- Recibe el ID del registro a modificar
- Precarga los campos con los valores actuales usando `findById()`
- Al guardar, llama a `controller.update()` en lugar de `create()`

```java
// Precarga de campos en UpdateDialog
case "Equipo" -> {
    Equipo e = equipoController.findById(intId);
    JTextField nombre = new JTextField(e.getNombreEquipo(), 20);
    JTextField pais = new JTextField(e.getPais(), 20);
    JTextField fecha = new JTextField(
        e.getFechaCreacion() != null ? sdf.format(e.getFechaCreacion()) : "", 20);
    addField("Nombre Equipo", nombre);
    addField("País", pais);
    addField("Fecha Creación (yyyy-MM-dd)", fecha);
}
```

### 6.4 Botón Eliminar

```java
private void eliminar() {
    int row = dataTable.getSelectedRow();
    if (row < 0) {
        JOptionPane.showMessageDialog(this, "Seleccione una fila primero");
        return;
    }
    Object idObj = tableModel.getValueAt(row, 0);
    int confirm = JOptionPane.showConfirmDialog(this,
        "¿Eliminar " + tabla + " con ID " + idObj + "?",
        "Confirmar", JOptionPane.YES_NO_OPTION);
    if (confirm != JOptionPane.YES_OPTION) return;

    Integer id = Integer.valueOf(idObj.toString());
    // Llama al controller.delete() según la tabla seleccionada
}
```

**Integridad referencial:** Al eliminar una entidad padre (ej. Equipo), las entidades hijas (Jugador, Partida, Participacion) se eliminan en cascada gracias a `cascade = CascadeType.PERSIST` y `orphanRemoval = true` en las relaciones `@OneToMany`. Si no se pudiera eliminar por restricciones FK, JPA lanza una excepción que se muestra al usuario.

### 6.5 Botón Salir

```java
exitBtn.addActionListener(e -> System.exit(0));
```

`System.exit(0)` termina la máquina virtual Java con código de salida 0 (éxito).

---

## 7. Utilidad de Backup

`BackupManager.java` proporciona dos funcionalidades:

### 7.1 Crear backup (`crearBackup()`)

```
Proceso:
1. Genera un timestamp: "20260530_143025"
2. Crea la carpeta: ~/Desktop/backups_BD_RL/20260530_143025/
3. Para cada tabla, exporta todas las entidades a un CSV
4. Cada CSV contiene una línea por registro, valores separados por comas
```

```java
public static void crearBackup() {
    String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
    Path backupPath = Paths.get(BACKUP_DIR, timestamp);
    Files.createDirectories(backupPath);

    exportarCSV(backupPath, "equipo", new EquipoController().findAll(), Equipo.class);
    exportarCSV(backupPath, "jugador", new JugadorController().findAll(), Jugador.class);
    // ... todas las tablas
}
```

#### Método `entityToCSV()`

Convierte cada entidad a una línea CSV. Extrae los valores de los campos según el tipo de entidad:

```java
private static String entityToCSV(Object entity) {
    if (entity instanceof Equipo e) {
        values.add(val(e.getEquipoId()));
        values.add(val(e.getNombreEquipo()));
        values.add(val(e.getPais()));
        values.add(val(e.getFechaCreacion()));  // Formatea Date a "yyyy-MM-dd"
    } else if (entity instanceof Jugador e) {
        values.add(val(e.getJugadorId()));
        values.add(val(e.getEquipo() != null ? e.getEquipo().getEquipoId() : ""));
        // ...
    }
}
```

Las fechas se convierten a texto con formato `yyyy-MM-dd` mediante el método `val()`.

### 7.2 Restaurar backup (`restaurarUltimoBackup()`)

```
Proceso:
1. Busca la carpeta más reciente en ~/Desktop/backups_BD_RL/
2. Borra todos los datos de las 9 tablas (respetando FK)
3. Lee cada CSV y reconstruye las entidades
4. Inserta las entidades en orden (padres primero, hijas después)
```

#### Orden de borrado (respetando FK)

```java
em.createNativeQuery("DELETE FROM estadistica").executeUpdate();
em.createNativeQuery("DELETE FROM inventario").executeUpdate();
em.createNativeQuery("DELETE FROM perfiljugador").executeUpdate();
em.createNativeQuery("DELETE FROM partida").executeUpdate();
em.createNativeQuery("DELETE FROM participaciontorneo").executeUpdate();
em.createNativeQuery("DELETE FROM jugador").executeUpdate();
em.createNativeQuery("DELETE FROM vehiculo").executeUpdate();
em.createNativeQuery("DELETE FROM torneo").executeUpdate();
em.createNativeQuery("DELETE FROM equipo").executeUpdate();
```

Se borra en orden inverso a las dependencias: primero las tablas con FK, luego las tablas referenciadas.

#### Orden de inserción (respetando FK)

```java
importarCSV(backupDir, "equipo");       // 1º - sin FK
importarCSV(backupDir, "torneo");        // 2º - sin FK
importarCSV(backupDir, "vehiculo");      // 3º - sin FK
importarCSV(backupDir, "jugador");       // 4º - FK a equipo
importarCSV(backupDir, "perfiljugador"); // 5º - FK a jugador
importarCSV(backupDir, "participaciontorneo"); // 6º - FK a equipo y torneo
importarCSV(backupDir, "partida");       // 7º - FK a torneo y equipo
importarCSV(backupDir, "inventario");    // 8º - FK a jugador
importarCSV(backupDir, "estadistica");   // 9º - FK a jugador, partida, vehiculo
```

Se inserta en orden inverso al borrado: primero las tablas sin FK (EQUIPO, TORNEO, VEHICULO), después las que dependen de ellas.

#### Método `csvToEntity()`

Reconstruye una entidad a partir de un array de strings (campos del CSV):

```java
case "equipo" -> {
    Equipo eq = new Equipo();
    if (!p[0].isEmpty()) eq.setEquipoId(Integer.valueOf(p[0]));
    eq.setNombreEquipo(valor(p, 1));
    eq.setPais(valor(p, 2));
    eq.setFechaCreacion(parseDate(valor(p, 3)));
    return eq;
}
case "jugador" -> {
    Jugador j = new Jugador();
    if (!p[0].isEmpty()) j.setJugadorId(Integer.valueOf(p[0]));
    if (!p[1].isEmpty()) j.setEquipo(new Equipo(Integer.valueOf(p[1]))); // FK
    // ...
}
```

Para las FK, se crea un objeto con solo el ID (no es necesario cargar la entidad completa para establecer la relación).

---

## 8. Clase principal

```java
package daw;

import views.MainFrame;
import javax.swing.SwingUtilities;

public class TareaFinalCristian {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
```

### ¿Por qué `SwingUtilities.invokeLater()`?

Swing no es thread-safe. Todos los componentes de Swing deben crearse y manipularse desde el **Event Dispatch Thread (EDT)**. `invokeLater()` encola la tarea en el EDT para que se ejecute de forma segura.

---

## 9. Configuración de Maven

```xml
<groupId>daw</groupId>
<artifactId>tareafinalcristian</artifactId>
<version>1.0-SNAPSHOT</version>
<packaging>jar</packaging>
```

### Dependencias principales

```xml
<!-- Driver MySQL -->
<dependency>
    <groupId>mysql</groupId>
    <artifactId>mysql-connector-java</artifactId>
    <version>8.0.33</version>
</dependency>

<!-- EclipseLink JPA (implementación de Jakarta Persistence) -->
<dependency>
    <groupId>org.eclipse.persistence</groupId>
    <artifactId>org.eclipse.persistence.jpa</artifactId>
    <version>2.7.12</version>
</dependency>

<!-- Jakarta Persistence API -->
<dependency>
    <groupId>org.eclipse.persistence</groupId>
    <artifactId>jakarta.persistence</artifactId>
    <version>2.2.3</version>
</dependency>
```

### Plugins de compilación

```xml
<properties>
    <maven.compiler.release>23</maven.compiler.release>
    <exec.mainClass>daw.TareaFinalCristian</exec.mainClass>
</properties>
```

---

## 10. Configuración de JPA (persistence.xml)

```xml
<persistence-unit name="BD_RL" transaction-type="RESOURCE_LOCAL">
    <provider>org.eclipse.persistence.jpa.PersistenceProvider</provider>

    <!-- Registro de todas las clases entidad -->
    <class>entidades.Equipo</class>
    <class>entidades.Jugador</class>
    <!-- ... -->

    <properties>
        <property name="javax.persistence.jdbc.url"
                  value="jdbc:mysql://localhost:3306/BD_RL?serverTimezone=UTC"/>
        <property name="javax.persistence.jdbc.user" value="root"/>
        <property name="javax.persistence.jdbc.driver"
                  value="com.mysql.cj.jdbc.Driver"/>
        <property name="javax.persistence.jdbc.password" value="123456"/>
    </properties>
</persistence-unit>
```

### Explicación de cada propiedad

| Propiedad | Valor | Significado |
|---|---|---|
| `persistence-unit name` | `"BD_RL"` | Nombre usado en `Persistence.createEntityManagerFactory("BD_RL")` |
| `transaction-type` | `RESOURCE_LOCAL` | Transacciones gestionadas por la aplicación (no por servidor) |
| `javax.persistence.jdbc.url` | `jdbc:mysql://localhost:3306/BD_RL` | URL de conexión a MySQL, BD local `BD_RL` |
| `serverTimezone=UTC` | - | Huso horario UTC para evitar desfases en fechas |
| `javax.persistence.jdbc.driver` | `com.mysql.cj.jdbc.Driver` | Driver JDBC de MySQL 8 |
| `javax.persistence.jdbc.password` | `123456` | Contraseña del usuario root de MySQL |

---

## 11. Control de versiones

El proyecto usa **Git** para el control de versiones:

- Repositorio remoto: `https://github.com/Crisss1306/ProyectoJPARocketLeague`
- Rama principal: `main`
- Archivo `.gitignore` configurado para ignorar:
  - `target/` (código compilado)
  - `*.class`, `*.jar`, `*.log`
  - Archivos de IDE (`.idea/`, `*.iml`, `.classpath`, `.project`, `.settings/`)

Comandos Git principales:
```bash
git status                    # Ver estado de los archivos
git add .                     # Añadir cambios al stage
git commit -m "mensaje"       # Confirmar cambios
git push origin main          # Subir a GitHub
git pull origin main          # Bajar cambios de GitHub
```

---

## 12. Cómo ejecutar el proyecto

### Prerrequisitos

1. **Java 23+** instalado
2. **Maven 3.9+** instalado
3. **MySQL 8** instalado y en ejecución
4. Conexión a Internet para descargar dependencias Maven (solo la primera vez)

### Pasos

```bash
# 1. Clonar el repositorio (si no está en local)
git clone https://github.com/Crisss1306/ProyectoJPARocketLeague.git
cd ProyectoJPARocketLeague

# 2. Crear la base de datos
mysql -u root -p < BD_RL.sql

# 3. Compilar el proyecto
mvn clean compile

# 4. Ejecutar la aplicación
mvn exec:java
```

### Alternativa: Ejecutar el JAR

```bash
mvn clean package
java -jar target/tareafinalcristian-1.0-SNAPSHOT.jar
```

---

## Resumen de conceptos clave aprendidos

### JPA (Java Persistence API)

- **ORM**: Mapeo Objeto-Relacional. Convierte tablas SQL en objetos Java.
- **EntityManager**: Puerta de entrada para todas las operaciones de BD en JPA.
- **EntityManagerFactory**: Fábrica que crea EntityManagers. Se crea una vez por aplicación.
- **Transacciones**: Toda operación de escritura necesita begin/commit. Si falla, rollback.
- **Cascade**: Propaga operaciones (persist, merge, remove) a entidades relacionadas.
- **OrphanRemoval**: Elimina automáticamente registros huérfanos en relaciones 1:N y 1:1.

### Swing

- **JFrame**: Ventana principal de la aplicación.
- **JDialog**: Ventana secundaria (normalmente modal).
- **JTable + DefaultTableModel**: Visualización de datos tabulares.
- **GridBagLayout**: Gestor de diseño flexible para formularios.
- **Event Dispatch Thread (EDT)**: Hilo único de Swing para manipular componentes.
- **ActionListener**: Interfaz para manejar eventos de botones.

### Buenas prácticas implementadas

- Separación en capas (entidades, controladores, vistas, utilidades)
- Nombres de paquetes en minúsculas y descriptivos
- Manejo de excepciones con try-catch-finally y rollback
- Cierre de recursos (EntityManager) en bloques finally
- Integridad referencial gestionada en borrados y backups
- Sincronización bidireccional en relaciones JPA
- Serializable en todas las entidades
- Named queries para consultas reutilizables
- Validación de selección antes de operaciones (eliminar/actualizar)
- Confirmación del usuario antes de operaciones destructivas
