package sesson13_bai5.ptit_cntt1_it210_session13_bai5.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import sesson13_bai5.ptit_cntt1_it210_session13_bai5.dto.PrescriptionDTO;
import sesson13_bai5.ptit_cntt1_it210_session13_bai5.dto.PrescriptionDetailDTO;
import sesson13_bai5.ptit_cntt1_it210_session13_bai5.service.MedicineService;
import sesson13_bai5.ptit_cntt1_it210_session13_bai5.service.PrescriptionService;

import java.time.LocalDate;

@Controller
@RequestMapping("medicine")
@RequiredArgsConstructor
public class HibernateController {
    private final MedicineService medicineService;

    private final PrescriptionService prescriptionService;

    @GetMapping("/list")
    public String getAllMedicine(
            Model model
    ){
        model.addAttribute("listMedicine", medicineService.findAll());
        return "home";
    }

    @GetMapping("/expired")
    public String getExpiredMedicine(Model model) {
        model.addAttribute("listMedicine",
                medicineService.findExpiredMedicines(LocalDate.now()));
        return "home";
    }


    @GetMapping("/add")
    public String showForm(Model model) {
        PrescriptionDTO dto = new PrescriptionDTO();

        // tạo sẵn 1 dòng detail để hiển thị form
        dto.getDetails().add(new PrescriptionDetailDTO());

        model.addAttribute("prescription", dto);
        model.addAttribute("listMedicine", medicineService.findAll());

        return "add-prescription";
    }


    @PostMapping("/handle- add")
    public String save(
            @Valid @ModelAttribute("prescription") PrescriptionDTO dto,
           BindingResult result,
           Model model) {

        if (result.hasErrors()) {
            model.addAttribute("listMedicine", medicineService.findAll());
            return "add-prescription";
        }

        prescriptionService.save(dto); // map DTO --> Entity

        return "redirect:/medicine/list";
    }
}
