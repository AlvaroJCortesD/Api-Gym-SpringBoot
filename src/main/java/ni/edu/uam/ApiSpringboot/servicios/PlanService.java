package ni.edu.uam.ApiSpringboot.servicios;

import ni.edu.uam.ApiSpringboot.models.Plan;
import ni.edu.uam.ApiSpringboot.repository.PlanRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlanService {

    private final PlanRepo planRepo;

    public PlanService(PlanRepo planRepo) {
        this.planRepo = planRepo;
    }

    public List<Plan> getAllPlanes() {
        return planRepo.findAll();
    }

    public Plan getPlanById(Long id) {
        return planRepo.findById(id).orElse(null);
    }

    public Plan savePlan(Plan plan) {
        return planRepo.save(plan);
    }

    public void deletePlan(Long id) {
        planRepo.deleteById(id);
    }
}
