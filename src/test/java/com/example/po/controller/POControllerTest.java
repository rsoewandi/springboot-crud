package com.example.po.controller;

import com.example.po.entity.POHeader;
import com.example.po.service.POService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(POController.class)
class POControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private POService poService;

    @Test
    @WithMockUser(username = "testuser", roles = {"USER"})
    void testGetPOById() throws Exception {
        POHeader poHeader = new POHeader();
        poHeader.setId(1);
        poHeader.setDescription("Test PO");

        given(poService.getPOById(1)).willReturn(Optional.of(poHeader));

        mockMvc.perform(get("/api/po?id=1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(1))
                .andExpect(jsonPath("$.data.description").value("Test PO"));
    }
}
