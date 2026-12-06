package cl.duocuc.pagoservice;

import cl.duocuc.pagoservice.controller.PagoController;
import cl.duocuc.pagoservice.model.Pago;
import cl.duocuc.pagoservice.repository.PagoRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PagoController.class)
public class PagoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PagoRepository pagoRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testListarPagos() throws Exception {
        given(pagoRepository.findAll()).willReturn(Collections.emptyList());

        mockMvc.perform(get("/api/pagos")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    public void testCrearPago() throws Exception {
        Pago pago = new Pago();
        pago.setNumeroComprobante("CPR-001");
        pago.setMontoPagado(50000);

        given(pagoRepository.save(any(Pago.class))).willReturn(pago);

        mockMvc.perform(post("/api/pagos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(pago)))
                .andExpect(status().isOk());
    }

    @Test
    public void testObtenerPorCompromisoIdExitoso() throws Exception {
        Pago pago = new Pago();
        pago.setId(1L);
        pago.setCompromisoId(1L);

        given(pagoRepository.findByCompromisoId(1L)).willReturn(Optional.of(pago));

        mockMvc.perform(get("/api/pagos/compromiso/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    public void testObtenerPorCompromisoIdNoEncontrado() throws Exception {
        given(pagoRepository.findByCompromisoId(99L)).willReturn(Optional.empty());

        mockMvc.perform(get("/api/pagos/compromiso/99")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }
}
