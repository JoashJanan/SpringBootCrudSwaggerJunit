package com.RegisterCrudAppSwaggerJunitNew.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.RegisterCrudAppSwaggerJunitNew.DTO.RequestDTO;
import com.RegisterCrudAppSwaggerJunitNew.DTO.ResponseDTO;
import com.RegisterCrudAppSwaggerJunitNew.Service.RegisterService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("api/register")
@CrossOrigin(origins = "*")
@Tag(name = "Register Controller", description = "CRUD APIs for Register Module")
public class RegisterController {

	private final RegisterService service;
	
	public RegisterController(RegisterService service)
	{
		this.service=service;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(summary = "Create new record", description = "Creates a new register entry")
	public ResponseDTO create(@RequestBody RequestDTO dto)
	{
		return service.create(dto);
	}
	
	@GetMapping
	@Operation(summary = "Get all records", description = "Fetches all register entries")
	public ResponseEntity<?> getAll()
	{
		 List<ResponseDTO> list = service.getAll();

		    if (list.isEmpty()) {
		        return ResponseEntity.ok("No Data Available");
		    }

		    return ResponseEntity.ok(list);
	}
	
	@GetMapping("/{id}")
	@Operation(summary = "Get record by ID")
	public ResponseDTO getById(@PathVariable("id") Long id)
	{
		return service.getById(id);
	}
	
	@PutMapping("/{id}")
	@Operation(summary = "Update full record")
	public ResponseDTO update(@PathVariable("id") Long id, @RequestBody RequestDTO dto)
	{
		return service.Update(id, dto);
	}
	
	@PatchMapping("/{id}")
	@Operation(summary = "Partial update record")
	public ResponseDTO PartialUpdate(@PathVariable("id") Long id,@RequestBody RequestDTO dto)
	{
		
		return service.partialUpdate(id, dto);
	}
	
	@DeleteMapping("/{id}")
	@Operation(summary = "Delete record by ID")
	public ResponseEntity<String> delete(@PathVariable Long id)
	{
		 service.Delete(id);
		 return ResponseEntity.ok("Record Deleted Successfully");
	}
	
	
}
