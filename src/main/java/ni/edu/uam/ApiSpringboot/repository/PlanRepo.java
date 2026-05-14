package ni.edu.uam.ApiSpringboot.repository;

import ni.edu.uam.ApiSpringboot.models.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanRepo extends JpaRepository<Plan, Long> {
}

