package com.example.quiz_1150119.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.quiz_1150119.constants.ReplyMessage;
import com.example.quiz_1150119.request.CreateQuizReq;
import com.example.quiz_1150119.request.UpdateQuizReq;
import com.example.quiz_1150119.respose.BasicRes;
import com.example.quiz_1150119.respose.GetQuestionListRes;
import com.example.quiz_1150119.respose.GetQuizListRes;
import com.example.quiz_1150119.service.QuizService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@CrossOrigin
@RestController
@RequestMapping("/quiz")
public class QuizController {
	
	@Autowired
	private QuizService quizService;
	
	
	/*@Vaild:是為了讓後面參數中(CreateQuizReq)的屬性限制生效
	 * 但CreateQuizReq中的屬性如有進一步的限制則無法以此檢查*/
	@PostMapping("/create")
	public BasicRes create(@Valid @RequestBody CreateQuizReq req,HttpSession session)
	{
		//假設能呼叫此API的前提是login成功
		//在userController登入成功後會session.setAttribute("user_email", email);
		// 可以透過 user_email 這個 key 來看看是否有值=>login失敗結果為null
		String userEmail=(String) session.getAttribute("user_mail");
		if(StringUtils.hasText(userEmail)) {
			return new BasicRes(ReplyMessage.PLEASE_LOGIN_FIRST.getCode(),
					ReplyMessage.PLEASE_LOGIN_FIRST.getMessage());
		}
		else
		{
			return quizService.create(req);
		}
	}
	
	@PostMapping("/update")
	public BasicRes update(@Valid @RequestBody UpdateQuizReq req) {
		return quizService.update(req);
	}

	@GetMapping("/get_quiz_list")
	public GetQuizListRes getList(@RequestParam("Frotend")boolean isFrotend) 
	{
		return quizService.getList(isFrotend);
	}
	
	/* API 路徑: http://localhost:8080/quiz/get_question_list?quizId=1
	 * ? 後面的 quizId 是 @RequestParam 中的字串*/
	@GetMapping("/get_questions")
	public GetQuestionListRes getQuestionsByQuizId(@RequestParam("quizId") int quizId)
	{
		return quizService.getQuestionsByQuizId(quizId);
	}
	
	/*相同的 key 但會有多個值時，API 路徑，問號後面的格式會是: ?quizId=1&quizId=2&quizId=3，
	 * 多個參數時用 & 串接*/
	//@Hidden 隱藏API，不讓它出現在open-api官方線上文件中
	@GetMapping("/delete")
	public BasicRes delete(@RequestParam("quizId") List<Integer> quizIdList) 
	{
		return quizService.delete(quizIdList);
	}
}
