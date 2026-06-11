package com.example.quiz_1150119.service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.example.quiz_1150119.Entity.User;
import com.example.quiz_1150119.constants.ReplyMessage;
import com.example.quiz_1150119.dao.UserDao;
import com.example.quiz_1150119.respose.BasicRes;
import com.example.quiz_1150119.respose.LonginRes;

@EnableScheduling // 讓此類別下的scheduled的方法生效
@Service
public class UserService {

	@Autowired
	private UserDao userDao;

	public BasicRes addInfo(String email, String name, String phone, int age)//
	{
		// 參數檢查
		if (!StringUtils.hasText(email))//
		{
			return new BasicRes(ReplyMessage.PARAM_EMAIL_ERROR.getCode(), //
					ReplyMessage.PARAM_EMAIL_ERROR.getMessage());
		}

		if (!StringUtils.hasText(name))//
		{
			return new BasicRes(ReplyMessage.PARAM_NAME_ERROR.getCode(), //
					ReplyMessage.PARAM_NAME_ERROR.getMessage());
		}

		if (age < 0) {
			return new BasicRes(ReplyMessage.PARAM_AGE_ERROR.getCode(), //
					ReplyMessage.PARAM_AGE_ERROR.getMessage());
		}

		if (userDao.selectCount(email) == 1) {
			return new BasicRes(ReplyMessage.EMAIL_HAS_FOUND.getCode(), //
					ReplyMessage.EMAIL_HAS_FOUND.getMessage());
		}

		userDao.insert(email, name, phone, age);
		return new BasicRes(ReplyMessage.SUCCESS.getCode(), ReplyMessage.SUCCESS.getMessage());

	}

	public LonginRes login(String email) {
		if (!StringUtils.hasText(email))//
		{
			return new LonginRes(ReplyMessage.PARAM_EMAIL_ERROR.getCode(), //
					ReplyMessage.PARAM_EMAIL_ERROR.getMessage());
		}
		if (userDao.selectCount(email) != 1) {
			return new LonginRes(ReplyMessage.EMAIL_NOT_FOUND.getCode(), ReplyMessage.EMAIL_NOT_FOUND.getMessage());
		}

		User user = userDao.getByEmail(email);
		return new LonginRes(ReplyMessage.SUCCESS.getCode(), ReplyMessage.SUCCESS.getMessage(), user.getEmail(),
				user.getName(), user.getPhone());
	}

//	@Scheduled(fixedRate = 3000)
	// ${}取得設定檔的參數值
	// ${參數:2000}=>當設定檔中找不到參數時預設值為2000毫秒
//	@Scheduled(fixedRateString = "${heartbeat.ms}")
	public void schedule() {
		System.out.println(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));
	}

	/*在固定時間執行*/
	//由左至右的單位為 秒 分 時 天 月 星期幾，單位間需要空格
	// 5/10=>以秒為例，第5秒時開始執行，每10秒重複執行一次(只會在秒的個位數是5的時間點執行)
	//0 0* 10 * * *、0 * 14-16 * * *、0/15 * 14 * * *
	@Scheduled(cron = "* * * * * *")
	public void schedule1() {
		System.out.println(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));
	}
}
