-- truncate table carrera;

create table carrera(
idCarrera int not null primary key auto_increment,
nombre varchar(50) not null
);

insert into carrera (nombre) values ('Ingenieria en Sistemas de Informacion');
insert into carrera (nombre) values ('Ingenieria Electronica');
insert into carrera (nombre) values ('Ingenieria en Energia Electrica');
insert into carrera (nombre) values ('Ingenieria Mecanica');
insert into carrera (nombre) values ('Ingenieria Civil');

select * from carrera;