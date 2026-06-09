package com.itheima.filter;

import com.itheima.utils.CurrentHolder;
import com.itheima.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {


    private static final Logger log = LoggerFactory.getLogger(TokenFilter.class);

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        //1.获取请求路径
        String requestURI = request.getRequestURI();

        //2.判断是否登录,如果存在/login或/reset-password或/emp/register或/emp-register，说明是登录、重置密码或注册操作，放行
        if(requestURI.contains("/login") || requestURI.contains("/reset-password") || requestURI.contains("/emp/register") || requestURI.contains("/emp-register")){
            log.info("登录、重置密码或注册操作，放行");
            filterChain.doFilter(request,response);
            return;
        }

        //3.获取请求头中的token
        String token = request.getHeader("token");

        //4.判断token是否存在,如果不存在，说明未登录，返回401
        if (token==null|| token.isEmpty()){
            log.info("未登录，返回401");
            response.setStatus(401);
            return;
        }

        //5.如果token存在，校验令牌
        try {
            Claims claims = JwtUtils.parseJWT(token);
            System.out.println("解析出来的JWT令牌是"+claims);
            Integer empId = Integer.valueOf(claims.get("id").toString());
            CurrentHolder.setCurrentId(empId);
            log.info("当前用户id为：{},将其存入ThreadLocal",empId);
        } catch (Exception e) {
            log.info("未登录，返回401");
            response.setStatus(401);
            return;
        }

        //6.成功放行
        log.info("令牌校验通过，放行");
        filterChain.doFilter(request,response);

        //7.删除ThreadLocal中的数据
        CurrentHolder.remove();
    }

}
