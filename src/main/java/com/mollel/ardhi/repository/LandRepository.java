package com.mollel.ardhi.repository;

import com.mollel.ardhi.model.Land;
import org.hibernate.annotations.processing.Find;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LandRepository extends JpaRepository<Land, Long> {

    List<Land> findByPlotNo(String plotNo);

    List<Land> findByRole(String role);

    List<Land> findByPlotNoAndRole(String plotNo, String role);


}
