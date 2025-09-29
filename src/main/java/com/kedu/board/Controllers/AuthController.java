package com.kedu.board.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kedu.board.DTO.AssignDTO;
import com.kedu.board.Service.AssignService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private AssignService AServ;

	@GetMapping("/assign")
	public ResponseEntity<Void> insert(AssignDTO dto) {

		AServ.insertAssign(dto);

		return ResponseEntity.ok().build();
	}

	@PostMapping("/login")
	public ResponseEntity<Void> login(@RequestBody AssignDTO dto) {

		System.out.println("아이디 비번" + dto.getId() + dto.getPw());
		
		
		
		try { List<AssignDTO> login = AServ.GoLogin(dto);
		 
		  if(login != null) {
		  
		  }
		  
		 
		  } catch (Exception e) {
		 
		 e.printStackTrace(); }
		

		return ResponseEntity.ok().build();
	}

	/*
	 * @PostMapping("/login") public ResponseEntity<Void> throws Exception {
	 * 
	 * 
	 * List<AssignDTO> login = AServ.LoginCheckIdpw(dto);
	 * 
	 * if(login != null && !login.isEmpty()) { session.setAttribute("loginId",
	 * dto.getId());
	 * 
	 * return "InLogin"; }else { return "redirect:/error"; }
	 * 
	 * 
	 * }
	 */

}
