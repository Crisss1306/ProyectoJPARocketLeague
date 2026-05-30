CREATE DATABASE IF NOT EXISTS BD_RL;
USE BD_RL;

CREATE TABLE EQUIPO (
    equipo_id INT PRIMARY KEY AUTO_INCREMENT,
    nombre_equipo VARCHAR(50),
    pais VARCHAR(50),
    fecha_creacion DATE
);

CREATE TABLE JUGADOR (
    jugador_id INT PRIMARY KEY AUTO_INCREMENT,
    equipo_id INT,
    nickname VARCHAR(50),
    email VARCHAR(100),
    plataforma VARCHAR(50),
    fecha_registro DATE,
    FOREIGN KEY (equipo_id) REFERENCES EQUIPO(equipo_id)
);

CREATE TABLE PERFILJUGADOR (
    perfil_id INT PRIMARY KEY AUTO_INCREMENT,
    jugador_id INT,
    rango VARCHAR(50),
    region VARCHAR(50),
    idioma VARCHAR(50),
    rol_preferido VARCHAR(50),
    FOREIGN KEY (jugador_id) REFERENCES JUGADOR(jugador_id)
);

CREATE TABLE TORNEO (
    torneo_id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(50),
    fecha_inicio DATE,
    fecha_fin DATE,
    organizador VARCHAR(50),
    formato VARCHAR(20)
);

CREATE TABLE PARTICIPACIONTORNEO (
    participacion_id INT PRIMARY KEY AUTO_INCREMENT,
    equipo_id INT,
    torneo_id INT,
    estado VARCHAR(50),
    posicion_final INT,
    FOREIGN KEY (equipo_id) REFERENCES EQUIPO(equipo_id),
    FOREIGN KEY (torneo_id) REFERENCES TORNEO(torneo_id)
);

CREATE TABLE VEHICULO (
    vehiculo_id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(50),
    tipo_vehiculo VARCHAR(50),
    hitbox VARCHAR(50)
);

CREATE TABLE PARTIDA (
    partida_id INT PRIMARY KEY AUTO_INCREMENT,
    torneo_id INT,
    equipo_local_id INT,
    equipo_visitante_id INT,
    fecha_partida DATE,
    resultado VARCHAR(20),
    mapa VARCHAR(50),
    FOREIGN KEY (torneo_id) REFERENCES TORNEO(torneo_id),
    FOREIGN KEY (equipo_local_id) REFERENCES EQUIPO(equipo_id),
    FOREIGN KEY (equipo_visitante_id) REFERENCES EQUIPO(equipo_id)
);

CREATE TABLE INVENTARIO (
    inventario_id INT PRIMARY KEY AUTO_INCREMENT,
    jugador_id INT,
    nombre_item VARCHAR(50),
    fecha_obtencion DATE,
    equipado BOOLEAN,
    tipo_item VARCHAR(50),
    rareza VARCHAR(50),
    FOREIGN KEY (jugador_id) REFERENCES JUGADOR(jugador_id)
);

CREATE TABLE ESTADISTICA (
    estadistica_id INT PRIMARY KEY AUTO_INCREMENT,
    jugador_id INT,
    partida_id INT,
    vehiculo_id INT,
    goles INT,
    asistencias INT,
    paradas INT,
    puntos INT,
    FOREIGN KEY (jugador_id) REFERENCES JUGADOR(jugador_id),
    FOREIGN KEY (partida_id) REFERENCES PARTIDA(partida_id),
    FOREIGN KEY (vehiculo_id) REFERENCES VEHICULO(vehiculo_id)
);

INSERT INTO EQUIPO VALUES
(1,'Malaga','España','2023-01-10'),
(2,'PSG','Francia','2023-02-15'),
(3,'Milan','Italia','2023-03-20'),
(4,'Leverkusen','Alemania','2023-04-05'),
(5,'Benfica','Portugal','2023-05-12');

INSERT INTO JUGADOR VALUES
(1,1,'SpeedPro','speed@mail.com','PC','2024-01-01'),
(2,2,'DarkShot','dark@mail.com','PS5','2024-01-02'),
(3,3,'RazeX','raze@mail.com','Xbox','2024-01-03'),
(4,4,'Nitro','nitro@mail.com','PC','2024-01-04'),
(5,5,'Flash','flash@mail.com','Switch','2024-01-05');

INSERT INTO PERFILJUGADOR VALUES
(1,1,'Diamante','Europa','Español','Delantero'),
(2,2,'Platino','Europa','Francés','Defensa'),
(3,3,'Oro','Europa','Italiano','Portero'),
(4,4,'Campeón','Europa','Alemán','Delantero'),
(5,5,'Bronce','Europa','Portugués','Medio');

INSERT INTO TORNEO VALUES
(1,'Championship','2024-06-01','2024-06-05','Psyonix','3vs3'),
(2,'Summer Cup','2024-07-01','2024-07-03','Epic','2vs2'),
(3,'Winter Clash','2024-12-01','2024-12-04','RLCS','3vs3'),
(4,'Spring Open','2024-04-10','2024-04-12','Psyonix','1vs1'),
(5,'Legends Cup','2024-09-01','2024-09-05','Epic','3vs3');

INSERT INTO PARTICIPACIONTORNEO VALUES
(1,1,1,'Activo',1),
(2,2,1,'Eliminado',4),
(3,3,2,'Activo',2),
(4,4,3,'Pendiente',0),
(5,5,5,'Activo',3);

INSERT INTO VEHICULO VALUES
(1,'Octane','Deportivo','Octane'),
(2,'Dominus','Muscle','Dominus'),
(3,'Fennec','SUV','Fennec'),
(4,'Breakout','Ligero','Breakout'),
(5,'Merc','Van','Merc');

INSERT INTO PARTIDA VALUES
(1,1,1,2,'2024-06-02','3-2','DFH Stadium'),
(2,1,3,4,'2024-06-03','1-0','Champions Field'),
(3,2,2,5,'2024-07-02','2-1','Mannfield'),
(4,3,1,4,'2024-12-02','4-3','Neo Tokyo'),
(5,5,5,3,'2024-09-03','0-2','Utopia');

INSERT INTO INVENTARIO VALUES
(1,1,'Draco','2024-01-10',1,'Ruedas','Exótico'),
(2,2,'Halo','2024-01-11',1,'Sombrero','Raro'),
(3,3,'Flames','2024-01-12',0,'Pegatina','Importado'),
(4,4,'Zomba','2024-01-13',1,'Ruedas','Exótico'),
(5,5,'Ion','2024-01-14',0,'Boost','Muy raro');

INSERT INTO ESTADISTICA VALUES
(1,1,1,1,2,1,3,550),
(2,2,1,2,1,0,2,420),
(3,3,2,3,0,1,4,390),
(4,4,4,4,3,1,1,610),
(5,5,5,5,0,0,5,300);
