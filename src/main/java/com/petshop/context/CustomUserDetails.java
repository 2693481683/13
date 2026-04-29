package com.petshop.context;

import com.petshop.entity.SysUser;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 自定义用户详情
 * 封装登录用户信息和权限
 */
public class CustomUserDetails implements UserDetails {

    private SysUser sysUser;
    private List<String> roles;

    public CustomUserDetails(SysUser sysUser, List<String> roles) {
        this.sysUser = sysUser;
        this.roles = roles;
    }

    public SysUser getSysUser() {
        return sysUser;
    }

    public void setSysUser(SysUser sysUser) {
        this.sysUser = sysUser;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return roles.stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                .collect(Collectors.toList());
    }

    @Override
    public String getPassword() {
        return sysUser != null ? sysUser.getPassword() : null;
    }

    @Override
    public String getUsername() {
        return sysUser != null ? sysUser.getUsername() : null;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return sysUser == null || sysUser.getStatus() == 1;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return sysUser == null || sysUser.getStatus() == 1;
    }

    /**
     * 获取用户ID
     */
    public Long getUserId() {
        return sysUser != null ? sysUser.getId() : null;
    }

    /**
     * 获取真实姓名
     */
    public String getRealName() {
        return sysUser != null ? sysUser.getRealName() : null;
    }

    /**
     * 获取商家ID
     */
    public Long getMerchantId() {
        return sysUser != null ? sysUser.getMerchantId() : null;
    }
}
