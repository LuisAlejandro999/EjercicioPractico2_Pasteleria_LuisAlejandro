package com.tuapellido.pasteleria.config;
import com.tuapellido.pasteleria.service.UsuarioDetailsService;
import org.springframework.context.annotation.*; import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean SecurityFilterChain filterChain(HttpSecurity http, UsuarioDetailsService uds) throws Exception {
  http.userDetailsService(uds).authorizeHttpRequests(a->a
   .requestMatchers("/","/postres/catalogo","/consultas/postres","/registro/**","/login","/css/**","/img/**").permitAll()
   .requestMatchers("/carrito/**","/pedidos/mis-pedidos").hasRole("CLIENTE")
   .requestMatchers("/postres/**","/categorias/**","/usuarios/**","/parametros/**","/consultas/reporte").hasRole("ADMIN")
   .anyRequest().authenticated())
   .formLogin(f->f.loginPage("/login").defaultSuccessUrl("/",true).permitAll())
   .logout(l->l.logoutSuccessUrl("/").permitAll())
   .exceptionHandling(e->e.accessDeniedPage("/acceso-denegado"));
  return http.build();
 }
}
