package com.petshop.controller;

import com.petshop.service.PasswordVerifyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 密码验证控制器
 * 用于敏感操作的二次验证
 */
@RestController
public class PasswordVerifyController {

    @Autowired
    private PasswordVerifyService passwordVerifyService;

    /**
     * 验证当前用户密码
     * @param password 输入的密码
     * @return 验证结果
     */
    @PostMapping("/verify-password")
    public ResponseEntity<Map<String, Object>> verifyPassword(@RequestParam("password") String password) {
        Map<String, Object> result = new HashMap<>();
        
        boolean success = passwordVerifyService.verifyCurrentUserPassword(password);
        
        result.put("success", success);
        if (success) {
            result.put("message", "验证成功");
        } else {
            result.put("message", "密码错误，请重试");
        }
        
        return ResponseEntity.ok(result);
    }
}
