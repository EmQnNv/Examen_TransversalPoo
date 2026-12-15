package com.duoc.floristeriayvivero.Dao;

import com.duoc.floristeriayvivero.Model.Planta;
import java.util.List;

public interface PlantaDao {
    List<Planta> obtenerPlantas() throws PlantaDaoException;
    Planta obtenerPlantaPorId(Long id) throws PlantaDaoException;
    void crearPlanta(Planta planta) throws PlantaDaoException;
    void actualizarPlanta(Long id, Planta planta) throws PlantaDaoException;
    void eliminarPlantaPorId(Long id) throws PlantaDaoException;
}