package dao;

import interfaces.SucursalInterface;

public abstract class DAOFactory {

    public static final int MYSQL = 1;
    public static final int SQLSERVER = 2;

    public abstract SucursalInterface getSucursal();

    public static DAOFactory getDaoFactory(int tipo) {
        switch (tipo) {
            case MYSQL:
                return new MySqlDAOFactory();
            case SQLSERVER:
                return null;
            default:
                return null;
        }
    }

}
