package com.example.quiz_1150119;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Quiz1150119ApplicationTests {

	@Test
	void contextLoads() {
		
		List<String> list=new ArrayList<>(List.of("A","B","C"));
		
		//Lambda 表達式，組成:(參數列表)->{實作內容}
		/* 如參數只有1則參數列表的括號可省
		 * 若沒有參數，則小括號不能省略
		 * 實作內容只有1也可省大括號，但內容後方不可有分號
		 * 多參數如使用map
		 * 參數也可以家變數型態*/
		list.forEach((item)->{
			System.out.println(item);
		});
	}

}
