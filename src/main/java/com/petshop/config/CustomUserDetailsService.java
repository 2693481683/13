package com.petshop.config;

import com.petshop.context.CustomUserDetails;
import com.petshop.entity.SysRole;
import com.petshop.entity.SysUser;
import com.petshop.repository.SysUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户认证服务
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private SysUserRepository sysUserRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SysUser user = sysUserRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("用户不存在: " + username));
        
        List<String> roles = user.getRoles().stream()
                .map(SysRole::getRoleCode)
                .collect(Collectors.toList());
        
        return new CustomUserDetails(user, roles);
    }
}
