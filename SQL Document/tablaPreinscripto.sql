-- drop table preinscripto;
-- truncate table preinscripto; -- Este truncate me permite borrar la tabla y volverla a crear reiniciando las primary key de yapa


create table preinscripto(
idPreIns int not null primary key auto_increment,
colegioId int,
fechaId int,
turno varchar(20) not null,
sedeId int,
preinscripcionId int,
personaId int,
carreraId int,
foreign key (colegioId) references colegio(idColegio),
foreign key (fechaId) references fecha(idFecha),
foreign key (sedeId) references sede(idSede),
foreign key (preinscripcionId) references pre_inscripcion(idPreinscripcion),
foreign key (personaId) references persona(idPersona),
foreign key (carreraId) references carrera(idCarrera)
);

select * from preinscripto;

-- personaId no esta declarado en java ya que la relación ahí es automática por ende
-- solo la declaro aca para crear esa relación en SQL