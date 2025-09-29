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
		
		
		return dao.insertAssign(dto);
	}

	public List<AssignDTO> GoLogin(AssignDTO dto) throws Exception {
		
		Map<String , Object> param = new HashMap<>();
		param.put("id", dto.getId());
		param.put("pw", dto.getPw());
		
		return dao.GoLogin(param);
	}

	

}
