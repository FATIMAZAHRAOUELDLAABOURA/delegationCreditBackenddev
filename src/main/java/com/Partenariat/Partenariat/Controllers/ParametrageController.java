package com.Partenariat.Partenariat.Controllers;

import com.Partenariat.Partenariat.Entities.TypeBudget;
import com.Partenariat.Partenariat.Entities.TypeCentre;
import com.Partenariat.Partenariat.Entities.TypeEngagement;
import com.Partenariat.Partenariat.Repositories.TypeBudgetRepository;
import com.Partenariat.Partenariat.Repositories.TypeCentreRepository;
import com.Partenariat.Partenariat.Repositories.TypeEngagementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parametrage")
@RequiredArgsConstructor
public class ParametrageController {

    private final TypeBudgetRepository typeBudgetRepo;
    private final TypeCentreRepository typeCentreRepo;
    private final TypeEngagementRepository typeEngagementRepo;

    // ----- TYPE BUDGET -----
    @GetMapping("/type-budgets")
    public List<TypeBudget> getBudgets() {
        return typeBudgetRepo.findAll();
    }

    @PostMapping("/type-budgets")
    public TypeBudget addBudget(@RequestBody TypeBudget b) {
        return typeBudgetRepo.save(b);
    }

    @DeleteMapping("/type-budgets/{id}")
    public void deleteBudget(@PathVariable Long id) {
        typeBudgetRepo.deleteById(id);
    }

    // ----- TYPE CENTRE -----
    @GetMapping("/types-centre")
    public List<TypeCentre> getCentres() {
        return typeCentreRepo.findAll();
    }

    @PostMapping("/types-centre")
    public TypeCentre addCentre(@RequestBody TypeCentre c) {
        return typeCentreRepo.save(c);
    }

    @DeleteMapping("/types-centre/{id}")
    public void deleteCentre(@PathVariable Long id) {
        typeCentreRepo.deleteById(id);
    }

    // ----- TYPE ENGAGEMENT -----
    @GetMapping("/types-engagement")
    public List<TypeEngagement> getEngagements() {
        return typeEngagementRepo.findAll();
    }

    @PostMapping("/types-engagement")
    public TypeEngagement addEngagement(@RequestBody TypeEngagement e) {
        return typeEngagementRepo.save(e);
    }

    @DeleteMapping("/types-engagement/{id}")
    public void deleteEngagement(@PathVariable Long id) {
        typeEngagementRepo.deleteById(id);
    }
}

