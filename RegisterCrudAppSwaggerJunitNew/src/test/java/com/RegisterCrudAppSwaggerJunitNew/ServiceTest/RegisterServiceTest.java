package com.RegisterCrudAppSwaggerJunitNew.ServiceTest;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.RegisterCrudAppSwaggerJunitNew.DTO.RequestDTO;
import com.RegisterCrudAppSwaggerJunitNew.DTO.ResponseDTO;
import com.RegisterCrudAppSwaggerJunitNew.Entity.RegisterEntity;
import com.RegisterCrudAppSwaggerJunitNew.Repository.RegisterRepository;
import com.RegisterCrudAppSwaggerJunitNew.Service.RegisterService;

public class RegisterServiceTest {

	    @Mock
	    private RegisterRepository repository;

	    @InjectMocks
	    private RegisterService service;

	    public RegisterServiceTest() {
	        MockitoAnnotations.openMocks(this);
	    }

	    // CREATE
	    @Test
	    void testCreate() {

	        RequestDTO dto = new RequestDTO();
	        dto.setName("John");
	        dto.setAge(25);
	        dto.setMobileNumber("9876543210");
	        dto.setAddress("Chennai");

	        RegisterEntity entity = new RegisterEntity();
	        entity.setName("John");
	        entity.setAge(25);
	        entity.setMobileNumber("9876543210");
	        entity.setAddress("Chennai");

	        when(repository.save(any(RegisterEntity.class))).thenReturn(entity);

	        ResponseDTO response = service.create(dto);

	        verify(repository, times(1)).save(any(RegisterEntity.class));
	    }

	    // GET ALL
	    @Test
	    void testGetAll() {

	        RegisterEntity entity = new RegisterEntity();
	        entity.setId(1L);
	        entity.setName("John");

	        when(repository.findAll()).thenReturn(Arrays.asList(entity));

	        List<ResponseDTO> list = service.getAll();

	        verify(repository).findAll();
	    }

	    // GET BY ID
	    @Test
	    void testGetById() {

	        RegisterEntity entity = new RegisterEntity();
	        entity.setId(1L);
	        entity.setName("John");

	        when(repository.findById(1L)).thenReturn(Optional.of(entity));

	        ResponseDTO response = service.getById(1L);

	        verify(repository).findById(1L);
	    }

	    // UPDATE
	    @Test
	    void testUpdate() {

	        RegisterEntity entity = new RegisterEntity();
	        entity.setId(1L);
	        entity.setName("Old");

	        RequestDTO dto = new RequestDTO();
	        dto.setName("New");
	        dto.setAge(30);
	        dto.setMobileNumber("9999999999");
	        dto.setAddress("Chennai");

	        when(repository.findById(1L)).thenReturn(Optional.of(entity));
	        when(repository.save(entity)).thenReturn(entity);

	        ResponseDTO response = service.Update(1L, dto);

	        verify(repository).save(entity);
	    }

	    // PARTIAL UPDATE
	    @Test
	    void testPartialUpdate() {

	        RegisterEntity entity = new RegisterEntity();
	        entity.setId(1L);
	        entity.setName("Old");

	        RequestDTO dto = new RequestDTO();
	        dto.setName("Updated");

	        when(repository.findById(1L)).thenReturn(Optional.of(entity));
	        when(repository.save(entity)).thenReturn(entity);

	        ResponseDTO response = service.partialUpdate(1L, dto);

	        verify(repository).save(entity);
	    }

	    // DELETE
	    @Test
	    void testDelete() {

	        service.Delete(1L);

	        verify(repository).deleteById(1L);
	    }
}
