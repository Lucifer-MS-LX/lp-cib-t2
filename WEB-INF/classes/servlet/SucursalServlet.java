package servlet;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import dao.DAOFactory;
import entidades.Sucursal;
import interfaces.SucursalInterface;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SucursalServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public SucursalServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        DAOFactory fabrica = DAOFactory.getDaoFactory(DAOFactory.MYSQL);
        SucursalInterface dao = fabrica.getSucursal();

        List<Sucursal> lista = dao.listar();
        request.setAttribute("sucursales", lista);

        if ("ok".equals(request.getParameter("msg"))) {
            request.setAttribute("mensaje", "Sucursal registrada correctamente.");
        }

        request.getRequestDispatcher("sucursales.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String nombre = limpiar(request.getParameter("nombre"));
        String region = limpiar(request.getParameter("region"));
        String provincia = limpiar(request.getParameter("provincia"));
        String distrito = limpiar(request.getParameter("distrito"));
        String direccion = limpiar(request.getParameter("direccion"));
        String gerente = limpiar(request.getParameter("gerente"));
        String dniGerente = limpiar(request.getParameter("dniGerente"));
        String estadoParam = limpiar(request.getParameter("estado"));

        List<String> errores = new ArrayList<String>();

        if (nombre.isEmpty()) {
            errores.add("El nombre de la sucursal es requerido.");
        } else if (nombre.length() > 100) {
            errores.add("El nombre de la sucursal no puede superar los 100 caracteres.");
        }

        if (region.isEmpty()) {
            errores.add("La región de la sucursal es requerida.");
        } else if (region.length() > 60) {
            errores.add("La región no puede superar los 60 caracteres.");
        }

        if (provincia.isEmpty()) {
            errores.add("La provincia de la sucursal es requerida.");
        } else if (provincia.length() > 60) {
            errores.add("La provincia no puede superar los 60 caracteres.");
        }

        if (distrito.isEmpty()) {
            errores.add("El distrito de la sucursal es requerido.");
        } else if (distrito.length() > 60) {
            errores.add("El distrito no puede superar los 60 caracteres.");
        }

        if (direccion.isEmpty()) {
            errores.add("La dirección de la sucursal es requerida.");
        } else if (direccion.length() > 150) {
            errores.add("La dirección no puede superar los 150 caracteres.");
        }

        if (gerente.isEmpty()) {
            errores.add("El gerente asignado en la sucursal es requerido.");
        } else if (gerente.length() > 100) {
            errores.add("El nombre del gerente no puede superar los 100 caracteres.");
        }

        if (dniGerente.isEmpty()) {
            errores.add("El DNI del gerente es requerido.");
        } else if (!dniGerente.matches("\\d{8}")) {
            errores.add("El DNI del gerente debe tener exactamente 8 dígitos numéricos.");
        }

        if (!"true".equals(estadoParam) && !"false".equals(estadoParam)) {
            errores.add("Debe seleccionar un estado válido para la sucursal (Abierto o Cerrado).");
        }

        DAOFactory fabrica = DAOFactory.getDaoFactory(DAOFactory.MYSQL);
        SucursalInterface dao = fabrica.getSucursal();

        if (!errores.isEmpty()) {
            conservarValoresFormulario(request, nombre, region, provincia, distrito, direccion, gerente, dniGerente, estadoParam);
            request.setAttribute("errores", errores);
            request.setAttribute("sucursales", dao.listar());
            request.getRequestDispatcher("sucursales.jsp").forward(request, response);
            return;
        }

        // Fecha de registro tomada automaticamente del sistema
        Date fechaSistema = Date.valueOf(LocalDate.now());
        boolean estado = Boolean.parseBoolean(estadoParam);

        Sucursal sucursal = new Sucursal(
            0,
            nombre,
            region,
            provincia,
            distrito,
            direccion,
            fechaSistema,
            gerente,
            dniGerente,
            estado
        );

        int resultado = dao.registrar(sucursal);

        if (resultado == 1) {
            // Post-Redirect-Get para evitar registros duplicados al recargar con F5
            response.sendRedirect("SucursalServlet?msg=ok");
        } else {
            errores.add("No se pudo registrar la sucursal en MySQL. Verifica la conexión y credenciales en MysqlConexion.java.");
            conservarValoresFormulario(request, nombre, region, provincia, distrito, direccion, gerente, dniGerente, estadoParam);
            request.setAttribute("errores", errores);
            request.setAttribute("sucursales", dao.listar());
            request.getRequestDispatcher("sucursales.jsp").forward(request, response);
        }
    }

    private String limpiar(String valor) {
        return valor == null ? "" : valor.trim();
    }

    private void conservarValoresFormulario(HttpServletRequest request, String nombre, String region,
            String provincia, String distrito, String direccion, String gerente, String dniGerente, String estadoParam) {
        request.setAttribute("valNombre", nombre);
        request.setAttribute("valRegion", region);
        request.setAttribute("valProvincia", provincia);
        request.setAttribute("valDistrito", distrito);
        request.setAttribute("valDireccion", direccion);
        request.setAttribute("valGerente", gerente);
        request.setAttribute("valDniGerente", dniGerente);
        request.setAttribute("valEstado", estadoParam);
    }

}
