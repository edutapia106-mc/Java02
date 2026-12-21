package eduardo.infraestructura;

import eduardo.dominio.Medicina;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class MedicinaRepositorioDB implements MedicinaRepositorio {
   // Atributos
   private String DB_Database;
   private String DB_User;
   private String DB_Password;

   private String sqlConsult = "select codigo,nombre,laboratorio from medicina;";

   // Constructores
   public MedicinaRepositorioDB(String DB_Database, String DB_User, String DB_Password) {
      this.DB_Database = DB_Database;
      this.DB_User = DB_User;
      this.DB_Password = DB_Password;
   }

   // Métodos
   @Override
   public List<Medicina> getAll() {
      try{
       Connection conn = DriverManager.getConnection(DB_Database, DB_User, DB_Password);
       Statement stm = conn.getStatement(this.sqlConsulta);
       ResultSet res = stm.executeQuery();
       while(res.next()){
          Medicina medicina = new Medicina(
               res.getString("codigo"),
               res.getString("nombre"),
               res.getString("laboratorio"),
       };
	lista.add(medicina);
       }
      }catch (Exception e){
	String mensaje = "Error al consultar la base de datos";
	throw new RuntimeException(mensaje, e);
      }
      List<Medicina> lista = new ArrayList<>();
      return lista;
   }
}