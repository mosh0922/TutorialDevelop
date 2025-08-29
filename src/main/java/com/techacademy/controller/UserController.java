package com.techacademy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.techacademy.entity.User;
import com.techacademy.service.UserService;

@Controller
@RequestMapping("user")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    /** 一覧画面を表示 */
    @GetMapping("/list")
    public String getList(Model model) {
        model.addAttribute("userlist", service.getUserList());
        return "user/list";
    }

    /** User登録画面を表示 */
    @GetMapping("/register")
    public String getRegister(@ModelAttribute User user) {
        return "user/register";
    }

    /** User登録処理 */
    @PostMapping("/register")
    public String postRegister(User user) {
        service.saveUser(user);
        return "redirect:/user/list";
    }

    // ---------------- 更新処理 ----------------

    /** User更新画面を表示 */
    @GetMapping(value = {"/update/{id}", "/update"})
    public String getUser(@ModelAttribute User user, Model model,
                          @PathVariable(required = false) Integer id) {
        if (id != null) {
            model.addAttribute("user", service.getUser(id));
        } else {
            model.addAttribute("user", user);
        }
        return "user/update";
    }


    /** User更新処理 */
    @PostMapping("/update/{id}")
    public String postUser(@PathVariable("id") Integer id,
                           @Validated User user,
                           BindingResult res,
                           Model model) {
        if (res.hasErrors()) {
            user.setId(id);  // 念のためIDをセット
            model.addAttribute("user", user);
            return "user/update";  // エラーがあればupdate.htmlに戻す
        }

        user.setId(id);
        service.saveUser(user);
        return "redirect:/user/list";
    }
    }

