package proyectofinal;

import Conexion.CreateConection;
import java.sql.SQLException;

public class ProyectoFinal {

    public static void main(String[] args) throws SQLException {
        CreateConection conexionPostgres = new CreateConection();
        conexionPostgres.getConection();
    }
}
