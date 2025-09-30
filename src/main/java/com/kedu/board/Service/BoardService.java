package com.kedu.board.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kedu.board.DAO.BoardDAO;

@Service
public class BoardService {

	@Autowired
	private BoardDAO dao;
	
		
}
