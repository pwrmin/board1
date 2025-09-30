package com.kedu.board.Controllers;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kedu.board.DTO.AssignDTO;
import com.kedu.board.Service.AssignService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private AssignService AServ;

	@PostMapping("/assign")
	public ResponseEntity<Void> insert(@RequestBody AssignDTO dto) {

		AServ.insertAssign(dto);

		return ResponseEntity.ok().build();
	}

	@PostMapping("/login")
	public ResponseEntity<Map<String, Object>> login(@RequestBody AssignDTO dto , HttpSession session) {

	
		
		try { List<AssignDTO> login = AServ.GoLogin(dto); // 대문자 x
		 
		  if(login != null) {
			  
			  session.setAttribute("loginId", dto.getId());
			  Map<String,Object> result = new HashMap<>();
			  result.put("loginId", dto.getId());
			  return ResponseEntity.ok(result);
		  }
		  
		 
		  } catch (Exception e) {
			  
		 e.printStackTrace(); }
		
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		//return ResponseEntity.ok().build();
	}
	
	@GetMapping("/test")
	public ResponseEntity<Void> test(HttpSession session){
		
		System.out.println(session.getAttribute("loginId"));
		
		return ResponseEntity.ok().build();
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteLogin(@PathVariable String id){
		
		AServ.deleteLogin(id);
		
		return ResponseEntity.ok().build();
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Void> mypageupdate(@PathVariable String id, @RequestBody AssignDTO dto) {
		dto.setId(id);
		AServ.mypageupdate(dto);			
		return ResponseEntity.ok().build();
	}	
	
	@GetMapping("/mypagelist/{id}")
	public ResponseEntity<AssignDTO> mypagelist(@PathVariable String id) {
		
		   AssignDTO dto = AServ.mypagelist(id);
		    if (dto != null) {
		        return ResponseEntity.ok(dto);
		    }
		    return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
}
