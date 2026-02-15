/**
* Vamos a realizar la asignación 05 sobre el Modelo en Capas.
* Esto lo realizaremos practicando con el ejercicio de los
* EcoActivistas.
*/

-- Primeramente generemos la nueva BD según la indicación del ejercicio.
-- Le agregaremos el "if not exists" porque lo mas probable es que terminemos
-- ejecutando todo el código.  Entonces para que no nos interrumpa un error
-- de ejecución por detectar que la BD ya existe.
create database if not exists EcoActivistasDB;

-- Ahora posicionémonos en ella, usémosla pues.
use EcoActivistasDB;

/**
* En la siguiente parte vamos a crear las tablas que vienen definidas
* en el ejercicio.  Les agregaremos el mismo "if not exists".
*/

-- Tabla Cliente
create table if not exists Cliente (
    idCliente int auto_increment primary key,
    nombre varchar(100) not null,
    direccion varchar(150),
    telefonos varchar(50)
);

-- Tabla Problema
create table if not exists Problema (
    idProblema int auto_increment primary key,
    fch_ini date not null,
    fch_fin date,
    estado enum('pendiente','concluido','cancelado') not null,
    idCliente int not null,
    foreign key (idCliente) references Cliente(idCliente)
);

-- Tabla Activista
create table if not exists Activista (
    idActivista int auto_increment primary key,
    nombre varchar(100) not null,
    telefono varchar(50),
    fchIngreso date not null
);

-- Tabla intermedia Problema_Activista (NM)
create table if not exists Problema_Activista (
    idProblema int not null,
    idActivista int not null,
    primary key (idProblema, idActivista),
    foreign key (idProblema) references Problema(idProblema),
    foreign key (idActivista) references Activista(idActivista)
);