package com.anter.anter.jpaRepo;

import com.anter.anter.model.order.ShipmentAntar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShipmentAntarRepo extends JpaRepository<ShipmentAntar, Long>{

}
