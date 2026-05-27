package com.fireboxsys.vetapp.repository;

import com.fireboxsys.vetapp.model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IMascotaRepository extends JpaRepository<Mascota, Long> {

    List<Mascota> findByEspecieAndRazaAllIgnoreCase(String especie, String raza);
}
