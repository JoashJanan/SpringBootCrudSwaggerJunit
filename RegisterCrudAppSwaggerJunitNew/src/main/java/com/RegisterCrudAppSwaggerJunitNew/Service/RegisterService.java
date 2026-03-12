package com.RegisterCrudAppSwaggerJunitNew.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.RegisterCrudAppSwaggerJunitNew.DTO.RequestDTO;
import com.RegisterCrudAppSwaggerJunitNew.DTO.ResponseDTO;
import com.RegisterCrudAppSwaggerJunitNew.Entity.RegisterEntity;
import com.RegisterCrudAppSwaggerJunitNew.ExceptionHandler.ResourceNotFoundException;
import com.RegisterCrudAppSwaggerJunitNew.Repository.RegisterRepository;

@Service
@Transactional
public class RegisterService {

	private final RegisterRepository repository;
	
	public RegisterService(RegisterRepository repository)
	{
		this.repository=repository;
	}
	
	public ResponseDTO create(RequestDTO dto)
	{
		RegisterEntity entity = mapToEntity(dto);
		repository.save(entity);
		return mapToResponse(entity);
	}
	
	public List<ResponseDTO> getAll(){
		return repository.findAll()
				.stream()
				.map(this::mapToResponse)
				.collect(Collectors.toList());
	}
	
	public ResponseDTO getById(Long id)
	{
		RegisterEntity entity = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Record not Found"));
		
		return mapToResponse(entity);
	}
	
	public ResponseDTO Update(Long id , RequestDTO dto)
	{
		RegisterEntity entity = repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Record not Found"));		
		
		entity.setName(dto.getName());
		entity.setAge(dto.getAge());
		entity.setMobileNumber(dto.getMobileNumber());
	    entity.setAddress(dto.getAddress());
	    
	    repository.save(entity);
	    
	    return mapToResponse(entity);
	}
	
	public ResponseDTO partialUpdate(Long id, RequestDTO dto) {
		RegisterEntity entity = repository.findById(id)
		            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

		    if (dto.getName() != null) {
		        entity.setName(dto.getName());
		    }

		    if (dto.getAge() != null) {
		        entity.setAge(dto.getAge());
		    }

		    if (dto.getMobileNumber() != null) {
		        entity.setMobileNumber(dto.getMobileNumber());
		    }

		    if (dto.getAddress() != null) {
		        entity.setAddress(dto.getAddress());
		    }

		    repository.save(entity);

		    return mapToResponse(entity);
	}
	
	public void Delete(Long id)
	{
		repository.deleteById(id);
	}
	
	private RegisterEntity mapToEntity(RequestDTO dto)
	{
		RegisterEntity entity = new RegisterEntity();
		
		entity.setName(dto.getName());
		entity.setAge(dto.getAge());
		entity.setMobileNumber(dto.getMobileNumber());
		entity.setAddress(dto.getAddress());
		
		return entity;
	}
	
	private ResponseDTO mapToResponse(RegisterEntity entity)
	{
		return new ResponseDTO(entity.getId(), entity.getName(), entity.getAge(), entity.getMobileNumber(), entity.getAddress());
	}
}
