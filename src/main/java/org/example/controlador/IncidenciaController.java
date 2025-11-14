package org.example.controlador;

import org.example.modelo.Incidencia;
import org.example.modelo.IncidenciaDAO;

import java.util.List;

public class IncidenciaController {

    IncidenciaDAO dao = new IncidenciaDAO();

    public boolean agregar(Incidencia i) { return dao.registrar(i); }

    public boolean actualizar(Incidencia i) { return dao.modificar(i); }

    public boolean eliminar(int id) { return dao.eliminar(id); }

    public List<Incidencia> listar() { return dao.listar(); }

    public List<Incidencia> buscar(String texto) { return dao.buscar(texto); }
}
