package com.access.domain.usecase;

import com.access.domain.api.IAccesoServicePort;
import com.access.domain.exception.DomainException;
import com.access.domain.model.AccesoModel;
import com.access.domain.spi.IAccesoPersistencePort;

import java.util.List;

public class AccesoUseCase implements IAccesoServicePort {

    private final IAccesoPersistencePort iAccesoPersistencePort;

    public AccesoUseCase(IAccesoPersistencePort iAccesoPersistencePort) {
        this.iAccesoPersistencePort = iAccesoPersistencePort;
    }

    @Override
    public void saveAcceso(AccesoModel acceso) {
        validateAcceso(acceso);

        if (iAccesoPersistencePort.existsByCorreo(acceso.getCorreo().trim())) {
            throw new DomainException("Ya existe un acceso registrado con ese correo");
        }

        iAccesoPersistencePort.saveAcceso(acceso);
    }

    @Override
    public void updateAcceso(AccesoModel acceso, Long id) {
        if (id == null) {
            throw new DomainException("El id del acceso es obligatorio");
        }

        if (!iAccesoPersistencePort.existsById(id)) {
            throw new DomainException("El acceso no existe");
        }

        validateAcceso(acceso);
        iAccesoPersistencePort.updateAcceso(acceso, id);
    }

    @Override
    public void deleteAcceso(Long id) {
        if (id == null) {
            throw new DomainException("El id del acceso es obligatorio");
        }

        if (!iAccesoPersistencePort.existsById(id)) {
            throw new DomainException("El acceso no existe");
        }

        iAccesoPersistencePort.deleteAcceso(id);
    }

    @Override
    public AccesoModel getAccesoById(Long id) {
        if (id == null) {
            throw new DomainException("El id del acceso es obligatorio");
        }

        return iAccesoPersistencePort.getAccesoById(id)
                .orElseThrow(() -> new DomainException("Acceso no encontrado"));
    }

    @Override
    public List<AccesoModel> getAllAcceso() {
        return iAccesoPersistencePort.getAllAcceso();
    }

    private void validateAcceso(AccesoModel acceso) {
        if (acceso == null) {
            throw new DomainException("El acceso no puede ser nulo");
        }

        if (acceso.getCorreo() == null || acceso.getCorreo().trim().isEmpty()) {
            throw new DomainException("El correo es obligatorio");
        }

        String correo = acceso.getCorreo().trim();

        if (!correo.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new DomainException("El correo no tiene un formato valido");
        }

        if (acceso.getContrasenia() == null || acceso.getContrasenia().trim().isEmpty()) {
            throw new DomainException("La contrasenia es obligatoria");
        }

        if (acceso.getContrasenia().length() < 8) {
            throw new DomainException("La contrasenia no puede tener menos de 8 caracteres");
        }

        if (acceso.getRol() == null || acceso.getRol().trim().isEmpty()) {
            throw new DomainException("El rol es obligatorio");
        }
    }
}