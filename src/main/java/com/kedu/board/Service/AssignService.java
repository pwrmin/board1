package com.kedu.board.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kedu.board.DAO.AssignDAO;
import com.kedu.board.DTO.AssignDTO;
import com.kedu.board.Util.Encrypt;
@Service
public class AssignService {

	@Autowired
	private AssignDAO dao;
	
	public int insertAssign(AssignDTO dto) {
		
		dto.setPw(Encrypt.encrypt(dto.getPw()));
		
		return dao.insertAssign(dto);
	}

	public List<AssignDTO> GoLogin(AssignDTO dto) throws Exception {
		
		Map<String , Object> param = new HashMap<>();
		param.put("id", dto.getId());
		param.put("pw", Encrypt.encrypt(dto.getPw()));
		
		return dao.GoLogin(param);
	}

	public Object deleteLogin(String id) {
		
		return dao.deleteLogin(id);
	}

	public Object mypageupdate(AssignDTO dto) {
		
		return dao.mypageupdate(dto);
	}

	public AssignDTO mypagelist(String id) {
		
		return dao.mypagelist(id);
	}


	

}
