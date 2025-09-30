package com.kedu.board.DAO;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.kedu.board.DTO.AssignDTO;
@Repository
public class AssignDAO {

	@Autowired
	private SqlSession mybatis;

	public int insertAssign(AssignDTO dto) {

		return mybatis.insert("Assign.insertAssign", dto);
	}

	
	public List<AssignDTO> GoLogin(Map<String , Object> param) {
	 
	 return mybatis.selectList("Assign.GoLogin" , param);
	 
	}


	public Object deleteLogin(String id) {
		
		return mybatis.delete("Assign.deleteLogin" , id);
	}


	public Object mypageupdate(AssignDTO dto) {
		
		return mybatis.update("Assign.mypageupdate" , dto);

	
	}
	
	public AssignDTO mypagelist(String id) {
		
		return mybatis.selectOne("Assign.mypagelist" , id);

	
	}
	
	
}
