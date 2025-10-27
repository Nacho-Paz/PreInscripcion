/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author ignac
 */
public class DataBase {

    Connection c;
    String cadenaConexion = "jdbc:mysql://localhost/preinscripcion?serverTimezone=UTC";
    String user = "root";
    String clave = "";
    
    /*Completar con las correspondientes configuraciones*/

    public DataBase() {
        try {
            c = DriverManager.getConnection(cadenaConexion, user, clave);
            System.out.println("Conexion establecida correctamente.");
        } catch (SQLException ex) {
            System.out.println("Error al conectar con la base de datos: " + ex.getMessage());
        }
    }

    public PreInscripto agregarPersona(Persona persona, String prov) {
        PreInscripto pre = new PreInscripto();
        try {
            PreparedStatement s = c.prepareStatement("SELECT idProv FROM provincia WHERE nombre = ?");
            s.setString(1, prov);
            ResultSet rs = s.executeQuery();

            int idprov = 0;
            if (rs.next()) {
                idprov = rs.getInt("idProv");
            } else {
                throw new Exception("No se encontro provincia con el nombre " + prov);
            }

            s = c.prepareStatement("INSERT INTO persona (nombre,apellido,documento,sexo,domicilio,provinciaId) values (?,?,?,?,?,?)", PreparedStatement.RETURN_GENERATED_KEYS);
            s.setString(1, persona.getNombre());
            s.setString(2, persona.getApellido());
            s.setInt(3, persona.getDocumento());
            s.setString(4, persona.getSexo());
            s.setString(5, persona.getDomicilio());
            s.setInt(6, idprov);

            s.executeUpdate();
            System.out.println("Persona agregada correctamente.");

            ResultSet generatedKey = s.getGeneratedKeys();
            int idGenerado;
            if (generatedKey.next()) {
                idGenerado = generatedKey.getInt(1);
                System.out.println("ID de la persona almacenado. IdPersona: " + idGenerado);
            } else {
                throw new Exception("No se genero ningun ID.");
            }

            Provincia provi = new Provincia(idprov, prov);
            pre.setIdPersona(idGenerado);
            pre.setProvincia(provi);
            pre.setNombre(persona.getNombre());
            pre.setApellido(persona.getApellido());
            pre.setDocumento(persona.getDocumento());
            pre.setSexo(persona.getSexo());
            pre.setDomicilio(persona.getDomicilio());

        } catch (Exception e) {
            System.out.println("Error al agregar la persona: " + e.getMessage());
        }

        return pre;
    }

    public Colegio agregarColegio(Colegio cole) {
        Colegio coleg = new Colegio();
        try {
            PreparedStatement s = c.prepareStatement("INSERT INTO colegio (nombre,titulo,anioEgreso) values (?,?,?)", PreparedStatement.RETURN_GENERATED_KEYS);
            s.setString(1, cole.getNombre());
            s.setString(2, cole.getTitulo());
            s.setInt(3, cole.getAnioEgreso());

            s.executeUpdate();
            System.out.println("Colegio agregado correctamente.");

            ResultSet generatedKey = s.getGeneratedKeys();
            int idGenerado;
            if (generatedKey.next()) {
                idGenerado = generatedKey.getInt(1);
                System.out.println("ID del Colegio almacenado");
            } else {
                throw new Exception("No se genero ningun ID");
            }
            coleg = cole;
            coleg.setIdColegio(idGenerado);

        } catch (Exception e) {
            System.out.println("Error al agregar el colegio: " + e.getMessage());
        }
        return coleg;
    }

    public Carrera encontrarCarrera(String car) {
        Carrera carrera = new Carrera();
        try {
            PreparedStatement s = c.prepareStatement("SELECT idCarrera FROM carrera WHERE nombre = ?");
            s.setString(1, car);
            ResultSet rs = s.executeQuery();

            int idcar = 0;
            if (rs.next()) {
                idcar = rs.getInt("idCarrera");
                System.out.println("\nEl Id de la Carrera es " + idcar);
            } else {
                throw new Exception("No se encontro Id respectivo a " + car);
            }

            carrera.setIdCarrera(idcar);
            carrera.setNombre(car);

        } catch (Exception e) {
            System.out.println("Error al agregar la carrera: " + e.getMessage());
        }

        //System.out.println("SE PASO la CARRERA");
        return carrera;
    }

    public Fecha agregarFecha(Fecha fe) {
        Fecha fec = new Fecha();
        try {
            PreparedStatement s = c.prepareStatement("INSERT INTO fecha (dia,mes,anio) values (?,?,?)", PreparedStatement.RETURN_GENERATED_KEYS);
            s.setInt(1, fe.getDia());
            s.setInt(2, fe.getMes());
            s.setInt(3, fe.getAnio());

            s.executeUpdate();
            System.out.println("Fecha agregada correctamente.");

            ResultSet generatedKey = s.getGeneratedKeys();
            int idGenerado;
            if (generatedKey.next()) {
                idGenerado = generatedKey.getInt(1);
                System.out.println("ID de la Fecha almacenado");
            } else {
                throw new Exception("No se genero ningun ID");
            }

            fec = fe;
            fec.setIdFecha(idGenerado);

        } catch (Exception e) {
            System.out.println("Error al agregar la fecha: " + e.getMessage());
        }

        return fec;
    }

    public Sede encontrarSede(String sed) {
        Sede sede = new Sede();
        try {
            PreparedStatement s = c.prepareStatement("SELECT idSede FROM sede WHERE nombre = ?");
            s.setString(1, sed);
            ResultSet rs = s.executeQuery();

            int idsed = 0;
            if (rs.next()) {
                idsed = rs.getInt("idSede");
                System.out.println("\nEl ID de la sede es " + idsed);
            } else {
                throw new Exception("No se encontro Id respectivo a " + sed);
            }

            s = c.prepareStatement("SELECT domicilio FROM sede WHERE nombre = ?");
            s.setString(1, sed);
            rs = s.executeQuery();

            String domi = "";
            if (rs.next()) {
                domi = rs.getString("domicilio");
                System.out.println("\nEl domicilio de la sede es " + domi);
            } else {
                throw new Exception("No se encontro domicilio respectivo a " + sed);
            }

            sede.setDomicilio(domi);
            sede.setIdSede(idsed);
            sede.setNombre(sed);

        } catch (Exception e) {
            System.out.println("Error al agregar la sede: " + e.getMessage());
        }

        //System.out.println("SE PASO la SEDE");
        return sede;
    }

    public void agregarPre(PreInscripto pre) {
        PreInscripto pint = new PreInscripto();
        try {
            PreparedStatement s = c.prepareStatement("INSERT INTO preinscripto (colegioId,fechaId,turno,sedeId,preinscripcionId,personaId,carreraId) values (?,?,?,?,?,?,?)", PreparedStatement.RETURN_GENERATED_KEYS);
            s.setInt(1, pre.getColegio().getIdColegio());
            s.setInt(2, pre.getFecha().getIdFecha());
            s.setString(3, pre.getTurno());
            s.setInt(4, pre.getSede().getIdSede());
            s.setInt(5, 1);
            s.setInt(6, pre.getIdPersona());
            s.setInt(7, pre.getCarrera().getIdCarrera());

            //hasta aca funca
            s.executeUpdate();
            System.out.println("PreInscripto agregado correctamente.");

            ResultSet generatedKey = s.getGeneratedKeys();
            int idGenerado;
            if (generatedKey.next()) {
                idGenerado = generatedKey.getInt(1);
                System.out.println("ID del PreInscripto almacenado");
            } else {
                throw new Exception("No se genero ningun ID");
            }

            pint = pre;
            //pre.setIdPI(idGenerado);
            pint.toString();

        } catch (Exception e) {
            System.out.println("Error al agregar el PreInscripto: " + e.getMessage());
        }
    }

    public ArrayList<PreInscripto> obtenerPreInscriptos() {
        ArrayList<PreInscripto> lista = new ArrayList<>();

        try {
            Statement s = c.createStatement();
            ResultSet rs = s.executeQuery("SELECT idPreIns FROM preinscripto");

            while (rs.next()) {
                PreInscripto pre = new PreInscripto();

                int idpre = rs.getInt("idPreIns");
                System.out.println("\nEl idPreIns es " + idpre);

                //SetPERSONA
                PreparedStatement ps = c.prepareStatement("SELECT personaId FROM preinscripto WHERE idPreIns = ?");
                ps.setInt(1, idpre);
                ResultSet rs2 = ps.executeQuery();
                Persona per = personaInPre(rs2);

                //SetPROVINCIA
                ps = c.prepareStatement("SELECT personaId FROM preinscripto WHERE idPreIns = ?");
                ps.setInt(1, idpre);
                rs2 = ps.executeQuery();
                Provincia prov = provinciaInToPersona(rs2);

                //SetCOLEGIO
                ps = c.prepareStatement("SELECT colegioId FROM preinscripto WHERE idPreIns = ?");
                ps.setInt(1, idpre);
                rs2 = ps.executeQuery();
                Colegio cole = colegioInToPre(rs2);

                //setCARRERA
                ps = c.prepareStatement("SELECT carreraId FROM preinscripto WHERE idPreIns = ?");
                ps.setInt(1, idpre);
                rs2 = ps.executeQuery();
                Carrera carrera = carreraInToPre(rs2);

                //setFECHA
                ps = c.prepareStatement("SELECT fechaId FROM preinscripto WHERE idPreIns = ?");
                ps.setInt(1, idpre);
                rs2 = ps.executeQuery();
                Fecha fecha = fechaInToPre(rs2);
                //System.out.println("\n" + fecha.toString() +"\n");

                //setTURNO
                ps = c.prepareStatement("SELECT turno FROM preinscripto WHERE idPreIns = ?");
                ps.setInt(1, idpre);
                rs2 = ps.executeQuery();

                String turno = "";
                if (rs2.next()) {
                    turno = rs2.getString("turno");
                    System.out.println("\nEl turno es " + turno);
                } else {
                    throw new Exception("No se encontro el turno.");
                }

                //setSEDE
                ps = c.prepareStatement("SELECT sedeId FROM preinscripto WHERE idPreIns = ?");
                ps.setInt(1, idpre);
                rs2 = ps.executeQuery();
                Sede sede = sedeInToPre(rs2);

                //Colegio,Fecha,Sede
                pre.setIdPI(idpre);
                pre.setNombre(per.getNombre());
                pre.setApellido(per.getApellido());
                pre.setDocumento(per.getDocumento());
                pre.setSexo(per.getSexo());
                pre.setDomicilio(per.getDomicilio());
                pre.setProvincia(prov);
                pre.setColegio(cole);
                pre.setFecha(fecha);
                pre.setCarrera(carrera);
                pre.setTurno(turno);
                pre.setSede(sede);

                lista.add(pre);
            }
        } catch (Exception e) {
            System.out.println("Error al obtener Preinscriptos: " + e.getMessage());
        }

        return lista;
    }

    private Sede sedeInToPre(ResultSet rs2) {
        Sede sede = new Sede();

        try {
            int idsede = 0;
            if (rs2.next()) {
                idsede = rs2.getInt("sedeId");
                System.out.println("\nEl sedeId es " + idsede);
            } else {
                throw new Exception("No se encontro sedeId.");
            }

            //busco nombre
            PreparedStatement ps = c.prepareStatement("SELECT nombre FROM sede WHERE idSede = ?");
            ps.setInt(1, idsede);
            rs2 = ps.executeQuery();

            String nom = "";
            if (rs2.next()) {
                nom = rs2.getString("nombre");
                System.out.println("\nEl nombre es " + nom);
            } else {
                throw new Exception("No se encontro el nombre.");
            }

            //busco domicilio
            ps = c.prepareStatement("SELECT domicilio FROM sede WHERE idSede = ?");
            ps.setInt(1, idsede);
            rs2 = ps.executeQuery();

            String dom = "";
            if (rs2.next()) {
                dom = rs2.getString("domicilio");
                System.out.println("\nEl domicilio es " + dom);
            } else {
                throw new Exception("No se encontro el domicilio.");
            }

            sede.setIdSede(idsede);
            sede.setNombre(nom);
            sede.setDomicilio(dom);

        } catch (Exception e) {
            System.out.println("\nError al obtener la Sede: " + e.getMessage());
        }

        return sede;
    }

    private Fecha fechaInToPre(ResultSet rs2) {
        Fecha fech = new Fecha();

        try {
            int idfec = 0;
            if (rs2.next()) {
                idfec = rs2.getInt("fechaId");
                System.out.println("\nEl fechaId es " + idfec);
            } else {
                throw new Exception("No se encontro fechaId.");
            }

            //busco dia
            PreparedStatement ps = c.prepareStatement("SELECT dia FROM fecha WHERE idFecha = ?");
            ps.setInt(1, idfec);
            rs2 = ps.executeQuery();

            int dia = 0;
            if (rs2.next()) {
                dia = rs2.getInt("dia");
                System.out.println("\nEl dia es " + dia);
            } else {
                throw new Exception("No se encontro el dia.");
            }

            //busco mes
            ps = c.prepareStatement("SELECT mes FROM fecha WHERE idFecha = ?");
            ps.setInt(1, idfec);
            rs2 = ps.executeQuery();

            int mes = 0;
            if (rs2.next()) {
                mes = rs2.getInt("mes");
                System.out.println("\nEl mes es " + mes);
            } else {
                throw new Exception("No se encontro el mes.");
            }

            //busco anio
            ps = c.prepareStatement("SELECT anio FROM fecha WHERE idFecha = ?");
            ps.setInt(1, idfec);
            rs2 = ps.executeQuery();

            int anio = 0;
            if (rs2.next()) {
                anio = rs2.getInt("anio");
                System.out.println("\nEl anio es " + anio);
            } else {
                throw new Exception("No se encontro el anio.");
            }

            fech.setIdFecha(idfec);
            fech.setDia(dia);
            fech.setMes(mes);
            fech.setAnio(anio);

        } catch (Exception e) {
            System.out.println("\nError al obtener la Fecha: " + e.getMessage());
        }

        return fech;
    }

    private Colegio colegioInToPre(ResultSet rs2) {
        Colegio col = new Colegio();

        try {
            int idcol = 0;
            if (rs2.next()) {
                idcol = rs2.getInt("colegioId");
                System.out.println("\nEl colegioId es " + idcol);
            } else {
                throw new Exception("No se encontro colegioId.");
            }

            //busco nombre
            PreparedStatement ps = c.prepareStatement("SELECT nombre FROM colegio WHERE idColegio = ?");
            ps.setInt(1, idcol);
            rs2 = ps.executeQuery();

            String nom = "";
            if (rs2.next()) {
                nom = rs2.getString("nombre");
                System.out.println("\nEl nombre del Colegio es " + nom);
            } else {
                throw new Exception("No se encontro el Nombre del Colegio.");
            }

            //busco titulo
            ps = c.prepareStatement("SELECT titulo FROM colegio WHERE idColegio = ?");
            ps.setInt(1, idcol);
            rs2 = ps.executeQuery();

            String tit = "";
            if (rs2.next()) {
                tit = rs2.getString("titulo");
                System.out.println("\nEl titulo es " + tit);
            } else {
                throw new Exception("No se encontro el Titulo.");
            }

            //busco anioEgreso
            ps = c.prepareStatement("SELECT anioEgreso FROM colegio WHERE idColegio = ?");
            ps.setInt(1, idcol);
            rs2 = ps.executeQuery();

            int anio = 0;
            if (rs2.next()) {
                anio = rs2.getInt("anioEgreso");
                System.out.println("\nEl anioEgreso es " + anio);
            } else {
                throw new Exception("No se encontro el anioEgreso.");
            }

            col.setIdColegio(idcol);
            col.setNombre(nom);
            col.setTitulo(tit);
            col.setAnioEgreso(anio);

        } catch (Exception e) {
            System.out.println("\nError al obtener Colegio: " + e.getMessage());
        }

        return col;
    }

    private Persona personaInPre(ResultSet rs2) {
        Persona person = new Persona();

        try {
            int idper = 0;
            if (rs2.next()) {
                idper = rs2.getInt("personaId");
                System.out.println("\nEl personaId es " + idper);
            } else {
                throw new Exception("No se encontro personaId.");
            }

            //busco nombre
            PreparedStatement ps = c.prepareStatement("SELECT nombre FROM persona WHERE idPersona = ?");
            ps.setInt(1, idper);
            rs2 = ps.executeQuery();

            String nom = "";
            if (rs2.next()) {
                nom = rs2.getString("nombre");
                System.out.println("\nEl nombre de Perosna es " + nom);
            } else {
                throw new Exception("No se encontro el Nombre en la Persona.");
            }

            //busco apellido
            ps = c.prepareStatement("SELECT apellido FROM persona WHERE idPersona = ?");
            ps.setInt(1, idper);
            rs2 = ps.executeQuery();

            String ape = "";
            if (rs2.next()) {
                ape = rs2.getString("apellido");
                System.out.println("\nEl apellido de la Persona es " + ape);
            } else {
                throw new Exception("No se encontro el Apellido en la Persona.");
            }

            //busco documento
            ps = c.prepareStatement("SELECT documento FROM persona WHERE idPersona = ?");
            ps.setInt(1, idper);
            rs2 = ps.executeQuery();

            int doc = 0;
            if (rs2.next()) {
                doc = rs2.getInt("documento");
                System.out.println("\nEl documento de la Persona es " + doc);
            } else {
                throw new Exception("No se encontro el Documento en la Persona.");
            }

            //busco por sexo
            ps = c.prepareStatement("SELECT sexo FROM persona WHERE idPersona = ?");
            ps.setInt(1, idper);
            rs2 = ps.executeQuery();

            String sex = "";
            if (rs2.next()) {
                sex = rs2.getString("sexo");
                System.out.println("\nEl sexo de la Persona es " + sex);
            } else {
                throw new Exception("No se encontro el Sexo de la Persona.");
            }

            //busco domicilio
            ps = c.prepareStatement("SELECT domicilio FROM persona WHERE idPersona = ?");
            ps.setInt(1, idper);
            rs2 = ps.executeQuery();

            String dom = "";
            if (rs2.next()) {
                dom = rs2.getString("domicilio");
                System.out.println("\nEl domicilio de la Persona es " + dom);
            } else {
                throw new Exception("No se encontro el Domicilio de la Persona.");
            }

            person.setIdPersona(idper);
            person.setNombre(nom);
            person.setApellido(ape);
            person.setDocumento(doc);
            person.setSexo(sex);
            person.setDomicilio(dom);

        } catch (Exception e) {
            System.out.println("Error al obtener Persona: " + e.getMessage());
        }

        return person;
    }

    private Provincia provinciaInToPersona(ResultSet rs2) {
        Provincia province = new Provincia();

        try {
            //Compruebo de que el persona ID sea valido
            int idper = 0;
            if (rs2.next()) {
                idper = rs2.getInt("personaId");
                System.out.println("\nEl personaId es " + idper);
            } else {
                throw new Exception("No se encontro.");
            }

            //busco mi provinciaId en persona por el idPersona
            PreparedStatement ps = c.prepareStatement("SELECT provinciaId FROM persona WHERE idPersona = ?");
            ps.setInt(1, idper);
            rs2 = ps.executeQuery();

            int idprov = 0;
            if (rs2.next()) {
                idprov = rs2.getInt("provinciaId");
                System.out.println("\nEl ProvinciaId es " + idprov);
            } else {
                throw new Exception("No se encontro provinciaId.");
            }

            //busco el nombre de la provincia en provincia por el id
            ps = c.prepareStatement("SELECT nombre FROM provincia WHERE idProv = ?");
            ps.setInt(1, idprov);
            rs2 = ps.executeQuery();

            String nombreProv;
            if (rs2.next()) {
                nombreProv = rs2.getString("nombre");
                System.out.println("\nEl nombre de la provincia es " + nombreProv);
            } else {
                throw new Exception("No se encontro nombre de la provincia.");
            }

            province.setIdProv(idprov);
            province.setNombre(nombreProv);

        } catch (Exception e) {
            System.out.println("Error al obtener Provincia: " + e.getMessage());
        }

        return province;
    }

    private Carrera carreraInToPre(ResultSet rs2) {
        Carrera car = new Carrera();
        try {
            //Compruebo de que el carrea ID sea valido
            int idcarr = 0;
            if (rs2.next()) {
                idcarr = rs2.getInt("carreraId");
                System.out.println("\nEl carreraId es " + idcarr);
            } else {
                throw new Exception("No se encontro carreraId.");
            }

            //Busco el nombre de la carrera por carrera id
            PreparedStatement ps = c.prepareStatement("SELECT nombre FROM carrera WHERE idCarrera = ?");
            ps.setInt(1, idcarr);
            ResultSet rs3 = ps.executeQuery();

            String nombreCar;
            if (rs3.next()) {
                nombreCar = rs3.getString("nombre");
                System.out.println("\nEl nombre de la carrera es " + nombreCar);
            } else {
                throw new Exception("No se encontro nombre de la carrera.");
            }

            car.setIdCarrera(idcarr);
            car.setNombre(nombreCar);

        } catch (Exception e) {
            System.out.println("Error al obtener Carrera: " + e.getMessage());
        }

        return car;
    }
}
