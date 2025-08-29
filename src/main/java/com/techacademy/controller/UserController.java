package com.techacademy.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;        // 追加
import org.springframework.validation.annotation.Validated; // 追加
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


    /** User更新画面を表示 */
    @GetMapping(value = {"/update/{id}", "/update"})
    public String getUser(@ModelAttribute User user, Model model,
                          @PathVariable(required = false) Integer id) {
        if (id != null) {
            // 一覧から遷移 → DBから取得
            model.addAttribute("user", service.getUser(id));
        } else {
            // POST からエラーで戻ってきた場合 → 送信データを表示
            model.addAttribute("user", user);
        }
        return "user/update";
    }

    /** User更新処理 */
    @PostMapping("/update/{id}")
    public String postUpdate(@PathVariable Integer id,
                             @Validated @ModelAttribute User user,
                             BindingResult res,
                             Model model) {
        if (res.hasErrors()) {
            // 入力エラーがあれば GET メソッドに戻す
            return getUser(user, model, null);
        }

        service.saveUser(user);
        return "redirect:/user/list";
    }
}

