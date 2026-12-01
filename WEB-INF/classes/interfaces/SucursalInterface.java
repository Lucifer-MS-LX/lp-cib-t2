package interfaces;

import java.util.List;

import entidades.Sucursal;

public interface SucursalInterface {

    public int registrar(Sucursal sucursal);

    public List<Sucursal> listar();

}
