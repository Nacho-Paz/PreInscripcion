-- create database preinscripcion;

create table provincia(
idProv int not null primary key auto_increment,
nombre varchar(25)
);

insert into provincia (nombre) values ('Buenos Aires');
insert into provincia (nombre) values ('CABA');
insert into provincia (nombre) values ('Catamarca');
insert into provincia (nombre) values ('Chaco');
insert into provincia (nombre) values ('Chubut');
insert into provincia (nombre) values ('Cordoba');
insert into provincia (nombre) values ('Corrientes');
insert into provincia (nombre) values ('Entre Rios');
insert into provincia (nombre) values ('Formosa');
insert into provincia (nombre) values ('Jujuy');
insert into provincia (nombre) values ('La Pampa');
insert into provincia (nombre) values ('La Rioja');
insert into provincia (nombre) values ('Mendoza');
insert into provincia (nombre) values ('Misiones');
insert into provincia (nombre) values ('Neuquen');
insert into provincia (nombre) values ('Rio Negro');
insert into provincia (nombre) values ('Salta');
insert into provincia (nombre) values ('San Juan');
insert into provincia (nombre) values ('San Luis');
insert into provincia (nombre) values ('Santa Cruz');
insert into provincia (nombre) values ('Santa Fe');
insert into provincia (nombre) values ('Santiago del Estero');
insert into provincia (nombre) values ('Tierra del Fuego');
insert into provincia (nombre) values ('Tucuman');
insert into provincia (nombre) values ('Otro');

select * from provincia;
