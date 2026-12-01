package dao;

import interfaces.SucursalInterface;
import modelos.SucursalModel;

public class MySqlDAOFactory extends DAOFactory {

    @Override
    public SucursalInterface getSucursal() {
        return new SucursalModel();
    }

}
