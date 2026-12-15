package com.duoc.floristeriayvivero.Repository;

import com.duoc.floristeriayvivero.Dao.PlantaDao;
import com.duoc.floristeriayvivero.Dao.PlantaDaoException;
import com.duoc.floristeriayvivero.Dao.PlantaDaoImpl;
import com.duoc.floristeriayvivero.Model.Planta;
import java.util.List;

public class RepositoryImpl implements Repository {

    private final PlantaDao dao;

    public RepositoryImpl() {
        this.dao = new PlantaDaoImpl();
    }

    @Override
    public List<Planta> obtenerPlantas() throws PlantaDaoException {
        return dao.obtenerPlantas();
    }

    @Override
    public Planta obtenerPlantaPorId(Long id) throws PlantaDaoException {
        return dao.obtenerPlantaPorId(id);
    }

    @Override
    public void crearPlanta(Planta planta) throws PlantaDaoException {
        dao.crearPlanta(planta);
    }

    @Override
    public void actualizarPlanta(Long id, Planta planta) throws PlantaDaoException {
        dao.actualizarPlanta(id, planta);
    }

    @Override
    public void eliminarPlantaPorId(Long id) throws PlantaDaoException {
        dao.eliminarPlantaPorId(id);
    }
}