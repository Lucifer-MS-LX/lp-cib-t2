package modelos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import database.MysqlConexion;
import entidades.Sucursal;
import interfaces.SucursalInterface;

public class SucursalModel implements SucursalInterface {

    @Override
    public int registrar(Sucursal sucursal) {

        int value = 0;
        Connection cn = null;
        PreparedStatement psm = null;

        try {
            cn = MysqlConexion.getConexion();
            if (cn == null) {
                return 0;
            }
            String sql = "INSERT INTO sucursal (nombre, region, provincia, distrito, direccion, fecha_registro, gerente, dni_gerente, estado) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            psm = cn.prepareStatement(sql);
            psm.setString(1, sucursal.getNombre());
            psm.setString(2, sucursal.getRegion());
            psm.setString(3, sucursal.getProvincia());
            psm.setString(4, sucursal.getDistrito());
            psm.setString(5, sucursal.getDireccion());
            psm.setDate(6, sucursal.getFechaRegistro());
            psm.setString(7, sucursal.getGerente());
            psm.setString(8, sucursal.getDniGerente());
            psm.setBoolean(9, sucursal.isEstado());
            value = psm.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (psm != null) psm.close();
                if (cn != null) cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return value;
    }

    @Override
    public List<Sucursal> listar() {

        List<Sucursal> sucursalesList = new ArrayList<Sucursal>();
        Connection cn = null;
        PreparedStatement psm = null;
        ResultSet rs = null;

        try {
            cn = MysqlConexion.getConexion();
            if (cn == null) {
                return sucursalesList;
            }
            String sql = "SELECT id, nombre, region, provincia, distrito, direccion, fecha_registro, gerente, dni_gerente, estado "
                       + "FROM sucursal ORDER BY id DESC";
            psm = cn.prepareStatement(sql);
            rs = psm.executeQuery();

            while (rs.next()) {
                Sucursal sucursal = new Sucursal();
                sucursal.setId(rs.getInt("id"));
                sucursal.setNombre(rs.getString("nombre"));
                sucursal.setRegion(rs.getString("region"));
                sucursal.setProvincia(rs.getString("provincia"));
                sucursal.setDistrito(rs.getString("distrito"));
                sucursal.setDireccion(rs.getString("direccion"));
                sucursal.setFechaRegistro(rs.getDate("fecha_registro"));
                sucursal.setGerente(rs.getString("gerente"));
                sucursal.setDniGerente(rs.getString("dni_gerente"));
                sucursal.setEstado(rs.getBoolean("estado"));
                sucursalesList.add(sucursal);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (psm != null) psm.close();
                if (cn != null) cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return sucursalesList;
    }

}
