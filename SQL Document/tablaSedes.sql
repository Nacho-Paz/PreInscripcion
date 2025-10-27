
create table sede(
idSede int not null primary key auto_increment,
nombre varchar(25),
domicilio varchar(50)
);

insert into sede (nombre,domicilio) values ('Sede Central','Rivadavia 1050 - San Miguel de Tucuman');
insert into sede (nombre,domicilio) values ('Sede Concepcion','Pte Raul Alfonsin y Av. Las Americas');

