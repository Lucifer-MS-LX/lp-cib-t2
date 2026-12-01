<%@page import="entidades.Sucursal"%>
<%@page import="java.util.List"%>
<%@page import="java.time.LocalDate"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%!
    private String esc(String texto) {
        if (texto == null) {
            return "";
        }
        return texto.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
%>
<%
    String valNombre = (String) request.getAttribute("valNombre");
    String valRegion = (String) request.getAttribute("valRegion");
    String valProvincia = (String) request.getAttribute("valProvincia");
    String valDistrito = (String) request.getAttribute("valDistrito");
    String valDireccion = (String) request.getAttribute("valDireccion");
    String valGerente = (String) request.getAttribute("valGerente");
    String valDniGerente = (String) request.getAttribute("valDniGerente");
    String valEstado = (String) request.getAttribute("valEstado");
    if (valEstado == null || valEstado.isEmpty()) {
        valEstado = "true";
    }
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Bembos - Gestión de Sucursales</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f5f6f7;
        }
        .card {
            border-radius: 10px;
        }
        .navbar-bembos {
            background-color: #0b2c6f;
        }
        .brand-accent {
            color: #ffc107;
        }
    </style>
</head>
<body>

<nav class="navbar navbar-dark navbar-bembos shadow-sm mb-4">
    <div class="container-fluid px-4">
        <span class="navbar-brand mb-0 h4 fw-bold">
            <span class="brand-accent">BEMBOS</span> | Gestión de Sucursales a Nivel Nacional
        </span>
        <span class="text-light small">Lenguaje de Programación I - Patrón DAO</span>
    </div>
</nav>

<div class="container-fluid px-4 pb-5">
    <div class="row g-4">

        <!-- FORMULARIO DE REGISTRO -->
        <div class="col-lg-4">
            <div class="card p-4 shadow-sm">
                <h4 class="mb-3">Registrar Sucursal</h4>

                <%
                String mensaje = (String) request.getAttribute("mensaje");
                if (mensaje != null) {
                %>
                    <div class="alert alert-success" role="alert">
                        <%= esc(mensaje) %>
                    </div>
                <%
                }

                @SuppressWarnings("unchecked")
                List<String> errores = (List<String>) request.getAttribute("errores");
                if (errores != null && !errores.isEmpty()) {
                %>
                    <div class="alert alert-danger" role="alert">
                        <strong>Revisa los siguientes campos:</strong>
                        <ul class="mb-0 mt-1">
                        <% for (String err : errores) { %>
                            <li><%= esc(err) %></li>
                        <% } %>
                        </ul>
                    </div>
                <%
                }
                %>

                <form method="post" action="SucursalServlet">
                    <div class="mb-2">
                        <label for="nombre" class="form-label">Nombre de la sucursal *</label>
                        <input id="nombre" name="nombre" type="text" class="form-control"
                               maxlength="100" placeholder="Ej. Bembos Larcomar"
                               value="<%= esc(valNombre) %>" required>
                    </div>

                    <div class="row g-2">
                        <div class="col-md-6 mb-2">
                            <label for="region" class="form-label">Región *</label>
                            <input id="region" name="region" type="text" class="form-control"
                                   maxlength="60" placeholder="Ej. Lima"
                                   value="<%= esc(valRegion) %>" required>
                        </div>

                        <div class="col-md-6 mb-2">
                            <label for="provincia" class="form-label">Provincia *</label>
                            <input id="provincia" name="provincia" type="text" class="form-control"
                                   maxlength="60" placeholder="Ej. Lima"
                                   value="<%= esc(valProvincia) %>" required>
                        </div>
                    </div>

                    <div class="mb-2">
                        <label for="distrito" class="form-label">Distrito *</label>
                        <input id="distrito" name="distrito" type="text" class="form-control"
                               maxlength="60" placeholder="Ej. Miraflores"
                               value="<%= esc(valDistrito) %>" required>
                    </div>

                    <div class="mb-2">
                        <label for="direccion" class="form-label">Dirección *</label>
                        <input id="direccion" name="direccion" type="text" class="form-control"
                               maxlength="150" placeholder="Ej. Malecón de la Reserva 610"
                               value="<%= esc(valDireccion) %>" required>
                    </div>

                    <div class="mb-2">
                        <label for="fechaRegistro" class="form-label">Fecha de registro (Sistema) *</label>
                        <input id="fechaRegistro" type="text" class="form-control bg-light"
                               value="<%= LocalDate.now() %>" readonly>
                        <div class="form-text">Se asigna automáticamente con la fecha actual del servidor.</div>
                    </div>

                    <div class="mb-2">
                        <label for="gerente" class="form-label">Gerente asignado *</label>
                        <input id="gerente" name="gerente" type="text" class="form-control"
                               maxlength="100" placeholder="Ej. María Salazar López"
                               value="<%= esc(valGerente) %>" required>
                    </div>

                    <div class="row g-2">
                        <div class="col-md-6 mb-3">
                            <label for="dniGerente" class="form-label">DNI del gerente *</label>
                            <input id="dniGerente" name="dniGerente" type="text" class="form-control"
                                   maxlength="8" pattern="[0-9]{8}" placeholder="8 dígitos"
                                   title="Debe ingresar exactamente 8 dígitos numéricos"
                                   value="<%= esc(valDniGerente) %>" required>
                        </div>

                        <div class="col-md-6 mb-3">
                            <label for="estado" class="form-label">Estado *</label>
                            <select id="estado" name="estado" class="form-select" required>
                                <option value="true" <%= "true".equals(valEstado) ? "selected" : "" %>>Abierto</option>
                                <option value="false" <%= "false".equals(valEstado) ? "selected" : "" %>>Cerrado</option>
                            </select>
                        </div>
                    </div>

                    <div class="d-flex gap-2">
                        <button type="submit" class="btn btn-primary">Registrar</button>
                        <a href="SucursalServlet" class="btn btn-warning">Listar</a>
                    </div>
                </form>
            </div>
        </div>

        <!-- TABLA DE SUCURSALES -->
        <div class="col-lg-8">
            <div class="card p-4 shadow-sm">
                <div class="d-flex justify-content-between align-items-center mb-3">
                    <h4 class="mb-0">Sucursales Registradas</h4>
                    <%
                    @SuppressWarnings("unchecked")
                    List<Sucursal> lista = (List<Sucursal>) request.getAttribute("sucursales");
                    int total = (lista != null) ? lista.size() : 0;
                    %>
                    <span class="badge bg-secondary">Total: <%= total %></span>
                </div>

                <div class="table-responsive">
                    <table class="table table-hover table-bordered align-middle mb-0">
                        <thead class="table-light">
                            <tr>
                                <th>ID</th>
                                <th>Nombre</th>
                                <th>Región</th>
                                <th>Provincia</th>
                                <th>Distrito</th>
                                <th>Dirección</th>
                                <th>Fecha Reg.</th>
                                <th>Gerente</th>
                                <th>DNI</th>
                                <th>Estado</th>
                            </tr>
                        </thead>
                        <tbody>
                        <%
                        if (lista != null && !lista.isEmpty()) {
                            for (Sucursal s : lista) {
                        %>
                            <tr>
                                <td><%= s.getId() %></td>
                                <td class="fw-semibold"><%= esc(s.getNombre()) %></td>
                                <td><%= esc(s.getRegion()) %></td>
                                <td><%= esc(s.getProvincia()) %></td>
                                <td><%= esc(s.getDistrito()) %></td>
                                <td><%= esc(s.getDireccion()) %></td>
                                <td class="text-nowrap"><%= s.getFechaRegistro() %></td>
                                <td><%= esc(s.getGerente()) %></td>
                                <td><%= esc(s.getDniGerente()) %></td>
                                <td>
                                    <% if (s.isEstado()) { %>
                                        <span class="badge bg-success">Abierto</span>
                                    <% } else { %>
                                        <span class="badge bg-danger">Cerrado</span>
                                    <% } %>
                                </td>
                            </tr>
                        <%
                            }
                        } else {
                        %>
                            <tr>
                                <td colspan="10" class="text-center text-muted py-4">
                                    No hay sucursales registradas para mostrar.
                                </td>
                            </tr>
                        <%
                        }
                        %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>

    </div>
</div>

</body>
</html>
