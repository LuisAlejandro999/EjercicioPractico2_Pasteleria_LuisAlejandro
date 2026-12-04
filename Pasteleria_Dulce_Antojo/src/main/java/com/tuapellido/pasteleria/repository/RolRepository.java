package com.tuapellido.pasteleria.repository;
import org.springframework.data.jpa.repository.*; import org.springframework.stereotype.Repository; import java.util.*; import com.tuapellido.pasteleria.domain.Rol;
@Repository public interface RolRepository extends JpaRepository<Rol,Integer> {  }
