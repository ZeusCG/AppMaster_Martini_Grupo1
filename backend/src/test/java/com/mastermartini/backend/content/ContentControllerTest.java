package com.mastermartini.backend.content;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class ContentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getDevuelveLosContenidosIniciales() throws Exception {
        mockMvc.perform(get("/api/contents"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(7)));
    }

    @Test
    void postValidoCreaElContenido() throws Exception {
        String json = """
                {"type":"RECIPE","title":"Flan","category":"Postres","portions":6}
                """;

        mockMvc.perform(post("/api/contents").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Flan"))
                .andExpect(jsonPath("$.description").value(""));

        mockMvc.perform(get("/api/contents")).andExpect(jsonPath("$", hasSize(8)));
    }

    @Test
    void postInvalidoDevuelveErroresPorCampo() throws Exception {
        String json = """
                {"type":"PIZZA","title":"","category":""}
                """;

        mockMvc.perform(post("/api/contents").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("El título es obligatorio"))
                .andExpect(jsonPath("$.type").exists())
                .andExpect(jsonPath("$.category").exists());
    }

    @Test
    void putActualizaElContenido() throws Exception {
        String json = """
                {"type":"VIDEO","title":"Templado nuevo","category":"Videos técnicos","durationMinutes":10}
                """;

        mockMvc.perform(put("/api/contents/video-001").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/contents/video-001"))
                .andExpect(jsonPath("$.title").value("Templado nuevo"))
                .andExpect(jsonPath("$.durationMinutes").value(10));
    }

    @Test
    void deleteBorraYDespuesDa404() throws Exception {
        mockMvc.perform(delete("/api/contents/course-001")).andExpect(status().isNoContent());

        mockMvc.perform(get("/api/contents/course-001")).andExpect(status().isNotFound());
    }

}
