-- drop table persona;

create table persona(
idPersona int not null primary key auto_increment,
nombre varchar(50) not null,
apellido varchar(50) not null,
documento int not null,
sexo varchar(10) not null,
domicilio varchar(50) not null,
provinciaId int,
foreign key (provinciaId) references provincia(idProv)
);

select * from persona;