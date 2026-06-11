package com.example.quiz_1150119.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.quiz_1150119.constants.ReplyMessage;
import com.example.quiz_1150119.request.AddInfoReq;
import com.example.quiz_1150119.respose.BasicRes;
import com.example.quiz_1150119.respose.LonginRes;
import com.example.quiz_1150119.service.UserService;

import jakarta.servlet.http.HttpSession;

@RestController
@CrossOrigin
@RequestMapping("/user")
public class UserControcller {

	@Autowired
	private UserService userService;

	@PostMapping(value = "/register")
	public BasicRes addInfo(@RequestBody AddInfoReq req)//
	{
		return userService.addInfo(req.getEmail(), req.getName(), req.getPhone(), req.getAge());
	}

	@GetMapping(value = "/login")
	public BasicRes login(@RequestParam("email") String email, HttpSession session) {

		BasicRes res = userService.login(email);
		// 確認登入成功後才將資料(email)儲存
		if (res.getCode() == 200) {
			// 設定session的K,V
			session.setAttribute("user_email", email);
			// 統一設定session的存活時間，預設為30分鐘
			// 如user跟server還有在互動，則session效期延長(從薪計算存活時間)
			session.setMaxInactiveInterval(10);// 單位是秒，0或負數表session永不失效
		}
		return res;
	}

	@PostMapping(value = "/login")
	public BasicRes login(@RequestBody AddInfoReq req) {
		return userService.login(req.getEmail());
	}
	
	@GetMapping(value = "/logout")
	public BasicRes login(HttpSession session) {
		//清除session內容=>將session的有效時間歸0
		session.invalidate();
		return new LonginRes(ReplyMessage.SUCCESS.getCode(),ReplyMessage.SUCCESS.getMessage());
	}
}
