package com.RegisterCrudAppSwaggerJunitNew.ControllerTest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.RegisterCrudAppSwaggerJunitNew.Controller.RegisterController;
import com.RegisterCrudAppSwaggerJunitNew.DTO.RequestDTO;
import com.RegisterCrudAppSwaggerJunitNew.DTO.ResponseDTO;
import com.RegisterCrudAppSwaggerJunitNew.Service.RegisterService;
import com.fasterxml.jackson.databind.ObjectMapper;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doNothing;
import static org.mockito.ArgumentMatchers.eq;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;
import java.util.List;

@WebMvcTest(RegisterController.class)
public class RegisterControllerTest {

	@Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RegisterService service;

    @Autowired
    private ObjectMapper objectMapper;

    // CREATE
    @Test
    void testCreate() throws Exception {

        RequestDTO request = new RequestDTO();
        request.setName("John");

        ResponseDTO response = new ResponseDTO();
        response.setName("John");

        
        when(service.create(any(RequestDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());
    }

    // GET ALL
    @Test
    void testGetAll() throws Exception {

        ResponseDTO dto = new ResponseDTO();
        dto.setName("John");

        List<ResponseDTO> list = Arrays.asList(dto);

        when(service.getAll()).thenReturn(list);

        mockMvc.perform(get("/api/register"))
                .andExpect(status().isOk());
    }

    // GET BY ID
    @Test
    void testGetById() throws Exception {

        ResponseDTO dto = new ResponseDTO();
        dto.setName("John");

        when(service.getById(1L)).thenReturn(dto);

        mockMvc.perform(get("/api/register/1"))
                .andExpect(status().isOk());
    }

    // UPDATE
    @Test
    void testUpdate() throws Exception {

        RequestDTO request = new RequestDTO();
        request.setName("John");

        ResponseDTO response = new ResponseDTO();
        response.setName("Updated John");

        when(service.Update(eq(1L), any(RequestDTO.class))).thenReturn(response);

        mockMvc.perform(put("/api/register/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    // PATCH
    @Test
    void testPartialUpdate() throws Exception {

        RequestDTO request = new RequestDTO();
        request.setName("Patch Name");

        ResponseDTO response = new ResponseDTO();
        response.setName("Patch Name");

        when(service.partialUpdate(eq(1L), any(RequestDTO.class))).thenReturn(response);

        mockMvc.perform(patch("/api/register/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    // DELETE
    @Test
    void testDelete() throws Exception {

        doNothing().when(service).Delete(1L);

        mockMvc.perform(delete("/api/register/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Record Deleted Successfully"));
    }
}
