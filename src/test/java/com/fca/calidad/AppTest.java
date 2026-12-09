package com.fca.calidad;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.function.Supplier;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AppTest {

    @Mock
    private Supplier<String> proveedorNombre;

    @Test
    void saludarConNombreDevuelveSaludoPersonalizado() {
        when(proveedorNombre.get()).thenReturn("Calidad");

        App app = new App();
        String resultado = app.saludar(proveedorNombre.get());

        assertEquals("Hola, Calidad", resultado);
        verify(proveedorNombre).get();
    }

    @Test
    void saludarSinNombreDevuelveSaludoPorDefecto() {
        App app = new App();
        assertEquals("Hola, mundo", app.saludar(""));
    }
}
