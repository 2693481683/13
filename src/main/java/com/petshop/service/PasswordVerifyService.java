package com.petshop.service;

import com.petshop.context.UserContext;
import com.petshop.entity.SysUser;
import com.petshop.repository.SysUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * 密码验证服务
 * 用于敏感操作的二次验证
 */
@Service
public class PasswordVerifyService {

    @Autowired
    private SysUserRepository sysUserRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserContext userContext;

    /**
     * 验证当前用户的密码
     * @param rawPassword 输入的明文密码
     * @return 验证结果
     */
    public boolean verifyCurrentUserPassword(String rawPassword) {
        Long userId = userContext.getCurrentUserId();
        if (userId == null) {
            return false;
        }
        return verifyPassword(userId, rawPassword);
    }

    /**
     * 验证指定用户的密码
     * @param userId 用户ID
     * @param rawPassword 输入的明文密码
     * @return 验证结果
     */
    public boolean verifyPassword(Long userId, String rawPassword) {
        if (rawPassword == null || rawPassword.trim().isEmpty()) {
            return false;
        }
        return sysUserRepository.findById(userId)
                .map(user -> passwordEncoder.matches(rawPassword, user.getPassword()))
                .orElse(false);
    }

    /**
     * 验证密码（带用户名）
     * @param username 用户名
     * @param rawPassword 明文密码
     * @return 验证结果
     */
    public boolean verifyPasswordByUsername(String username, String rawPassword) {
        if (rawPassword == null || rawPassword.trim().isEmpty()) {
            return false;
        }
        return sysUserRepository.findByUsername(username)
                .map(user -> passwordEncoder.matches(rawPassword, user.getPassword()))
                .orElse(false);
    }
}
