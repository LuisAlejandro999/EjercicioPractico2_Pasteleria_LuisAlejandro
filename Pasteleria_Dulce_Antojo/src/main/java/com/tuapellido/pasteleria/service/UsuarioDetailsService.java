package com.tuapellido.pasteleria.service;
import com.tuapellido.pasteleria.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.*; import org.springframework.stereotype.Service; import org.springframework.security.core.authority.SimpleGrantedAuthority;
@Service
public class UsuarioDetailsService implements UserDetailsService {
 private final UsuarioRepository repo; public UsuarioDetailsService(UsuarioRepository r){repo=r;}
 public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
  var u=repo.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("Usuario no encontrado"));
  if(!u.isActivo()) throw new UsernameNotFoundException("Cuenta inactiva");
  return User.withUsername(u.getUsername()).password(u.getPassword()).authorities(u.getRoles().stream().map(r->new SimpleGrantedAuthority("ROLE_"+r.getNombre())).toList()).build();
 }
}
