package com.example.app.controller.web;

import com.example.app.dto.RuralPropertyDTO;
import com.example.app.service.ReferenceDataService;
import com.example.app.service.RuralPropertyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/rural-properties")
public class RuralPropertyWebController {

    private final RuralPropertyService ruralPropertyService;
    private final ReferenceDataService referenceDataService;

    public RuralPropertyWebController(RuralPropertyService ruralPropertyService,
                                      ReferenceDataService referenceDataService) {
        this.ruralPropertyService = ruralPropertyService;
        this.referenceDataService = referenceDataService;
    }

    @GetMapping
    public String list(Model model) {
        List<RuralPropertyDTO> properties = ruralPropertyService.findAll();
        model.addAttribute("properties", properties);
        model.addAttribute("title", "Rural Properties");
        return "rural-properties/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        RuralPropertyDTO property = new RuralPropertyDTO();
        property.setCountryCode("ESP");
        property.setTransmissionPercentage(new BigDecimal("100"));
        model.addAttribute("property", property);
        model.addAttribute("provinces", referenceDataService.getAllProvinces());
        model.addAttribute("propertyTypes", referenceDataService.getRuralPropertyTypes());
        model.addAttribute("title", "New Rural Property");
        model.addAttribute("action", "create");
        return "rural-properties/form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("property") RuralPropertyDTO property,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("provinces", referenceDataService.getAllProvinces());
            model.addAttribute("propertyTypes", referenceDataService.getRuralPropertyTypes());
            model.addAttribute("title", "New Rural Property");
            model.addAttribute("action", "create");
            return "rural-properties/form";
        }

        try {
            ruralPropertyService.create(property);
            redirectAttributes.addFlashAttribute("successMessage", "Rural property created successfully");
            return "redirect:/rural-properties";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("provinces", referenceDataService.getAllProvinces());
            model.addAttribute("propertyTypes", referenceDataService.getRuralPropertyTypes());
            model.addAttribute("title", "New Rural Property");
            model.addAttribute("action", "create");
            return "rural-properties/form";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        RuralPropertyDTO property = ruralPropertyService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Rural property not found: " + id));
        model.addAttribute("property", property);
        model.addAttribute("provinces", referenceDataService.getAllProvinces());
        model.addAttribute("propertyTypes", referenceDataService.getRuralPropertyTypes());
        if (property.getProvinceCode() != null) {
            model.addAttribute("municipalities",
                    referenceDataService.getMunicipalitiesByProvince(property.getProvinceCode()));
        }
        model.addAttribute("title", "Edit Rural Property");
        model.addAttribute("action", "update");
        return "rural-properties/form";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("property") RuralPropertyDTO property,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("provinces", referenceDataService.getAllProvinces());
            model.addAttribute("propertyTypes", referenceDataService.getRuralPropertyTypes());
            model.addAttribute("title", "Edit Rural Property");
            model.addAttribute("action", "update");
            return "rural-properties/form";
        }

        try {
            ruralPropertyService.update(id, property);
            redirectAttributes.addFlashAttribute("successMessage", "Rural property updated successfully");
            return "redirect:/rural-properties";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("provinces", referenceDataService.getAllProvinces());
            model.addAttribute("propertyTypes", referenceDataService.getRuralPropertyTypes());
            model.addAttribute("title", "Edit Rural Property");
            model.addAttribute("action", "update");
            return "rural-properties/form";
        }
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            ruralPropertyService.delete(id);
            redirectAttributes.addFlashAttribute("successMessage", "Rural property deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/rural-properties";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        RuralPropertyDTO property = ruralPropertyService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Rural property not found: " + id));
        model.addAttribute("property", property);
        model.addAttribute("title", "Rural Property Details");
        return "rural-properties/view";
    }
}