package com.duoc.floristeriayvivero.Repository;

import com.duoc.floristeriayvivero.Dao.PlantaDaoException;
import com.duoc.floristeriayvivero.Model.Planta;
import java.util.List;

public interface Repository {
    List<Planta> obtenerPlantas() throws PlantaDaoException;
    Planta obtenerPlantaPorId(Long id) throws PlantaDaoException;
    void crearPlanta(Planta planta) throws PlantaDaoException;
    void actualizarPlanta(Long id, Planta planta) throws PlantaDaoException;
    void eliminarPlantaPorId(Long id) throws PlantaDaoException;
}