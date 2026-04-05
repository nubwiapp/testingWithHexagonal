package com.access.domain.spi;


import com.access.domain.model.AccesoModel;

import java.util.List;
import java.util.Optional;

public interface IAccesoPersistencePort {

    void saveAcceso(AccesoModel acceso);
    void updateAcceso(AccesoModel acceso, Long id);
    void deleteAcceso(Long id);

    Optional<AccesoModel> getAccesoById(Long id);
    List<AccesoModel> getAllAcceso();

    boolean existsById(Long id);
    boolean existsByCorreo(String correo);

}
