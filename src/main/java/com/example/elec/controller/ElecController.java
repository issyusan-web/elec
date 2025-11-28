package com.example.elec.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import com.example.elec.entity.Elec;
import com.example.elec.repository.ElecRepository;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class ElecController {
	private final ElecRepository elecRepository;
	
	@GetMapping("elec")
	public  ModelAndView showElec(ModelAndView mv) {
		mv.setViewName("elec");
		List<Elec> elecList = elecRepository.findAll();
		mv.addObject("elecList",elecList);
		return mv;
	}

}
