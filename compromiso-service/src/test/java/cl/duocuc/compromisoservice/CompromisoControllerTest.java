package cl.duocuc.compromisoservice;

import cl.duocuc.compromisoservice.controller.CompromisoController;
import cl.duocuc.compromisoservice.model.Compromiso;
import cl.duocuc.compromisoservice.repository.CompromisoRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CompromisoController.class)
public class CompromisoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CompromisoRepository compromisoRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testListarCompromisos() throws Exception {
        given(compromisoRepository.findAll()).willReturn(Collections.emptyList());

        mockMvc.perform(get("/api/compromisos")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    public void testCrearCompromiso() throws Exception {
        Compromiso comp = new Compromiso();
        comp.setFolio("CP-001");
        comp.setConcepto("Arriendo");
        comp.setMonto(100000);

        given(compromisoRepository.save(any(Compromiso.class))).willReturn(comp);

        mockMvc.perform(post("/api/compromisos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(comp)))
                .andExpect(status().isOk());
    }

    @Test
    public void testActualizarCompromiso() throws Exception {
        Compromiso comp = new Compromiso();
        comp.setId(1L);
        comp.setEstado("PAGADO");

        given(compromisoRepository.findById(1L)).willReturn(Optional.of(comp));
        given(compromisoRepository.save(any(Compromiso.class))).willReturn(comp);

        mockMvc.perform(put("/api/compromisos/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(comp)))
                .andExpect(status().isOk());
    }

    @Test
    public void testActualizarEstadoPorFolio() throws Exception {
        Compromiso comp = new Compromiso();
        comp.setId(1L);
        comp.setFolio("CP-001");
        comp.setEstado("PENDIENTE");

        given(compromisoRepository.findAll()).willReturn(List.of(comp));
        given(compromisoRepository.save(any(Compromiso.class))).willReturn(comp);

        mockMvc.perform(put("/api/compromisos/folio/CP-001/estado/PAGADO")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

    @Test
    public void testListarPorUsuario() throws Exception {
        given(compromisoRepository.findByUsuarioId(1L)).willReturn(Collections.emptyList());

        mockMvc.perform(get("/api/compromisos/usuario/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }
}
