package com.access.domain.usecase;


import com.access.domain.model.AccesoModel;
import com.access.domain.spi.IAccesoPersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AccesoUseCaseTest {

    @Mock
    private IAccesoPersistencePort iAccesoPersistencePort;

    @InjectMocks
    private AccesoUseCase accesoUseCase;

    private AccesoModel accesoModel;


    @BeforeEach
    public void setUp() {

        accesoModel = new AccesoModel();

        accesoModel.setId(1L);
        accesoModel.setCorreo("karen@gmail.com");
        accesoModel.setContrasenia("karen123");
        accesoModel.setRol("ADMIN");
        accesoModel.setActivo(true);
    }

    @Test
    public void saveAcceso_ShouldSave_WhenDataIsValid () {
        when(iAccesoPersistencePort.existsByCorreo(accesoModel.getCorreo())).thenReturn(false);
        accesoUseCase.saveAcceso(accesoModel);

        verify(iAccesoPersistencePort, times(1)).saveAcceso(accesoModel);
    }


}
