package org.example.springwebmvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;


/**
 * @author zhaojiaxing-coder
 */
@RequestMapping("/res")
@Controller
public class ResponseController {
    @RequestMapping("index")
    public String index(){
        return "/Test.html";
    }
}
