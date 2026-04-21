package com.example.login.controller;

import org.springframework.stereotype.Controller; 
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
	public static void main(String[] args) {
		
	}

    @GetMapping("/login")
    public String login() {
        return "login";  // trả về login.html trong templates
    }

    @GetMapping("/home")
    public String home() {
        return "home";  // trả về home.html
    }
}
// fix - làm sao để table product link manufacture nhưng manu cho phép null - khi cho phép null khi muốn xóa thì chủ động xóa trực tiếp - 
// khi xóa 1 cái manufacture nào bất kì thì ở phía product cho phépp thêm tính năng chọn manufacture khác - 
// nghiên cứu về validation

// flyway ở database khi thêm column mới 
// V1_create_common_table
// chuẩn hóa dữ liệu - 

//next week
// task 1
// tất cả những màn hình - controller(productDTo chỉ dùng duy nhất (những cái nào trùng thì gộp lại và setter ra với những cái js riêng)) -- oke
// manufacture nữa - 

// thêm 5 trường chung trừ table flyway và sửa entity - (vì 5 trường của 3 bảng giống nhau ) -
// common cho all entity - tạo product (created_at,modified_at,created_by,modified_by, version) -// nếu có thể (nâng cấp lên Envers.) --oke
//abstract entity - 
// task 2
// nghiên cứu swagger( login mới call được cái swagger này) // trường hợp k có thư viện thì như thế nào   -- oke
// task 3
// add log cho hệ thống - sử dụng spring logback 
// ZALANDO LOGBOOK
// 2025/12/16
// fix 1- làm lại cái dto (gộp các dto về thành manufactureResponse Dto, trong này gắn các entity khác vào)
//     2- làm lại swagger - (sao cho delete được khi login)
//     3- add logback nhưng phải in ra file riêng - và zalando LogBook cũng vậy 
//	   4- 