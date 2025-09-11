package com.example.demo.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

//Controller 어노테이션 확인 : Crtl 누르고 클릭
@Controller
@ResponseBody
public class ProductContorller {
    //"사용자(화면) 요청을 던지면" 컨트롤러가 그것을 받아서
    //요청에 맞는 메소드를 실행시킵니다.
    //그에 맞는 로직을 수행할 수 있도록 서비스에게 시킬거에요.

    @Autowired
    private ProductService productService;

    //상품 조회
    @RequestMapping(value = "products", method = RequestMethod.GET)
    public String findProduct(){
        // ProductService productService = new ProductService();
        System.out.println("GET");
        return productService.findProduct();
    }

    //상품등록
    @RequestMapping(value = "products", method = RequestMethod.POST)
    public void saveProduct(){
        productService.saveProduct();
        System.out.println("POST");
    }



}
