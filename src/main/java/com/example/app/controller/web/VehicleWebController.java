package com.example.app.controller.web;

import com.example.app.dto.VehicleDTO;
import com.example.app.service.VehicleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/vehicles")
public class VehicleWebController {

    private final VehicleService vehicleService;

    public VehicleWebController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public String list(Model model) {
        List<VehicleDTO> vehicles = vehicleService.findAll();
        model.addAttribute("vehicles", vehicles);
        model.addAttribute("title", "Vehicles");
        return "vehicles/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        VehicleDTO vehicle = new VehicleDTO();
        vehicle.setOwnershipPercentage(new BigDecimal("100"));
        model.addAttribute("vehicle", vehicle);
        model.addAttribute("title", "New Vehicle");
        model.addAttribute("action", "create");
        return "vehicles/form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("vehicle") VehicleDTO vehicle,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("title", "New Vehicle");
            model.addAttribute("action", "create");
            return "vehicles/form";
        }

        try {
            vehicleService.create(vehicle);
            redirectAttributes.addFlashAttribute("successMessage", "Vehicle created successfully");
            return "redirect:/vehicles";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("title", "New Vehicle");
            model.addAttribute("action", "create");
            return "vehicles/form";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        VehicleDTO vehicle = vehicleService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found: " + id));
        model.addAttribute("vehicle", vehicle);
        model.addAttribute("title", "Edit Vehicle");
        model.addAttribute("action", "update");
        return "vehicles/form";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("vehicle") VehicleDTO vehicle,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("title", "Edit Vehicle");
            model.addAttribute("action", "update");
            return "vehicles/form";
        }

        try {
            vehicleService.update(id, vehicle);
            redirectAttributes.addFlashAttribute("successMessage", "Vehicle updated successfully");
            return "redirect:/vehicles";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("title", "Edit Vehicle");
            model.addAttribute("action", "update");
            return "vehicles/form";
        }
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            vehicleService.delete(id);
            redirectAttributes.addFlashAttribute("successMessage", "Vehicle deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/vehicles";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        VehicleDTO vehicle = vehicleService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found: " + id));
        model.addAttribute("vehicle", vehicle);
        model.addAttribute("title", "Vehicle Details");
        return "vehicles/view";
    }
}