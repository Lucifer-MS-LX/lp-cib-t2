package database;

import java.sql.Connection;
import java.util.List;

import dao.DAOFactory;
import entidades.Sucursal;
import interfaces.SucursalInterface;

public class TestConexion {

    public static void main(String[] args) {

        System.out.println("=== 1. Prueba de conexion JDBC ===");
        Connection cn = MysqlConexion.getConexion();
        if (cn != null) {
            System.out.println("Conexion exitosa a MySQL (dbBembos).");
            try {
                cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("No se pudo establecer la conexion a MySQL. Verifica puerto, BD y credenciales en MysqlConexion.java.");
        }

        System.out.println("\n=== 2. Prueba de DAOFactory y listado ===");
        DAOFactory fabrica = DAOFactory.getDaoFactory(DAOFactory.MYSQL);
        SucursalInterface dao = fabrica.getSucursal();
        System.out.println("Implementacion DAO obtenida: " + dao.getClass().getName());

        List<Sucursal> lista = dao.listar();
        System.out.println("Total de sucursales listadas: " + lista.size());
        for (Sucursal s : lista) {
            System.out.println(
                s.getId() + " | " + s.getNombre() + " | " + s.getRegion() + " / "
                + s.getProvincia() + " / " + s.getDistrito() + " | "
                + s.getFechaRegistro() + " | " + s.getGerente() + " (" + s.getDniGerente() + ") | "
                + (s.isEstado() ? "Abierto" : "Cerrado")
            );
        }
    }

}
