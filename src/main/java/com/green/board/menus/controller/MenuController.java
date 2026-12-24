package com.green.board.menus.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.green.board.menus.dto.MenuDto;
import com.green.board.menus.mapper.MenuMapper;

@Controller
public class MenuController {
	
	@Autowired
	private MenuMapper menuMapper;

	@RequestMapping("/Menus/List")
	public String list(Model model) {
		// 데이터 목록을 조회
		List<MenuDto> menuList = menuMapper.getMenuList();
		System.out.println(menuList);
		
		// JSP 파일에 담을 자료를 만들러야 한다
		model.addAttribute("menuList", menuList);
		
		// JSP를 호출
		return "menus/list";
	}
	
	@RequestMapping("/Menus/WriteForm")
	public String writeForm() {
		return "menus/write";
	}
	
	@RequestMapping("/Menus/Write")
	public String write(MenuDto menuDto, Model model) {
		
		// 넘어온 값
		System.out.println(menuDto );
		
		// db 에 저장
		menuMapper.insertMenu(menuDto );
		
		return "redirect:/Menus/List";
		/*
		List<MenuDto> menuList = menuMapper.getMenuList();
        model.addAttribute("menuList", menuList);
		return "menus/list";
		*/
	}
	
/*	public String write(String menu_id, String menu_name, int menu_seq) {
		System.out.println(menu_id );
		System.out.println( menu_name);
		System.out.println(menu_seq );
		return "menus/list";
	}
 */	
	
	@RequestMapping("/Menus/Delete")
	public String delete(String  menu_id) {
		
		MenuDto menuDto = new MenuDto(menu_id, null, 0);

		// menu_id 데이터를 삭제
		menuMapper.deleteMenu( menuDto );
		
		return "redirect:/Menus/List";
	}
	
	@RequestMapping("/Menus/UpdateForm")
	public ModelAndView updateForm(String  menu_id) {
		
		// 넘어온 menu_id 로 수정할 데이터를 조회
		// 넘겨줄 값
		MenuDto menuDto = new MenuDto(menu_id, null, 0);
		// menu : 조회된 메뉴
		MenuDto menu = menuMapper.getMenu(menuDto);
		
		ModelAndView  mv = new ModelAndView();
		mv.addObject("menu", menu );
		mv.setViewName("menus/update");
		
		return mv;
	}
	
	@RequestMapping("/Menus/Update")
	public ModelAndView update( MenuDto menuDto ) {
		
		// 넘어온 정보로 db 를 수정
		menuMapper.updateMenu( menuDto );
		
		// 수정후 목록으로 이동
		ModelAndView mv = new ModelAndView();
		mv.setViewName("redirect:/Menus/List");
		
		return mv;
	}
	
	@RequestMapping("/Menus/WriteForm2")
	public ModelAndView writeForm2() {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("/menus/write2");
		return mv;
	}
	
	@RequestMapping("/Menus/Write2")
	public ModelAndView write2(String menu_name ) {
		
		// 넘어온 메뉴 이름으로 새로운 메뉴를 오라클에 추가한다
		MenuDto menuDto = new MenuDto(null, menu_name, 0);
		menuMapper.insertMenu2( menuDto );
		
		// 목록보기로 돌아간다
		ModelAndView mv = new ModelAndView();
		mv.setViewName("redirect:/Menus/List");
		return mv;
	}
	
	
}
