package com.access.domain.api;

import com.access.domain.model.AccesoModel;

import java.util.List;

public interface IAccesoServicePort {

    void saveAcceso(AccesoModel acceso);
    void updateAcceso(AccesoModel acceso, Long id);
    void deleteAcceso(Long id);


    AccesoModel getAccesoById(Long id);
    List<AccesoModel> getAllAcceso();
}
