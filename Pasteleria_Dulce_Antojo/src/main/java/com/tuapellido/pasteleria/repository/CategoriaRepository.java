package com.tuapellido.pasteleria.repository;
import org.springframework.data.jpa.repository.*; import org.springframework.stereotype.Repository; import java.util.*; import com.tuapellido.pasteleria.domain.CategoriaPostre;
@Repository public interface CategoriaRepository extends JpaRepository<CategoriaPostre,Integer> {  }
