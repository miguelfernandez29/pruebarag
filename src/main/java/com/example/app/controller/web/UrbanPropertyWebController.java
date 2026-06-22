package com.example.app.controller.web;

import com.example.app.dto.UrbanPropertyDTO;
import com.example.app.service.ReferenceDataService;
import com.example.app.service.UrbanPropertyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/urban-properties")
public class UrbanPropertyWebController {

    private final UrbanPropertyService urbanPropertyService;
    private final ReferenceDataService referenceDataService;

    public UrbanPropertyWebController(UrbanPropertyService urbanPropertyService,
                                      ReferenceDataService referenceDataService) {
        this.urbanPropertyService = urbanPropertyService;
        this.referenceDataService = referenceDataService;
    }

    @GetMapping
    public String list(Model model) {
        List<UrbanPropertyDTO> properties = urbanPropertyService.findAll();
        model.addAttribute("properties", properties);
        model.addAttribute("title", "Urban Properties");
        return "urban-properties/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        UrbanPropertyDTO property = new UrbanPropertyDTO();
        property.setCountryCode("ESP");
        property.setTransmissionPercentage(new BigDecimal("100"));
        property.setUnits(1);
        model.addAttribute("property", property);
        model.addAttribute("provinces", referenceDataService.getAllProvinces());
        model.addAttribute("propertyTypes", referenceDataService.getUrbanPropertyTypes());
        model.addAttribute("title", "New Urban Property");
        model.addAttribute("action", "create");
        return "urban-properties/form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("property") UrbanPropertyDTO property,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("provinces", referenceDataService.getAllProvinces());
            model.addAttribute("propertyTypes", referenceDataService.getUrbanPropertyTypes());
            model.addAttribute("title", "New Urban Property");
            model.addAttribute("action", "create");
            return "urban-properties/form";
        }

        try {
            urbanPropertyService.create(property);
            redirectAttributes.addFlashAttribute("successMessage", "Urban property created successfully");
            return "redirect:/urban-properties";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("provinces", referenceDataService.getAllProvinces());
            model.addAttribute("propertyTypes", referenceDataService.getUrbanPropertyTypes());
            model.addAttribute("title", "New Urban Property");
            model.addAttribute("action", "create");
            return "urban-properties/form";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        UrbanPropertyDTO property = urbanPropertyService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Urban property not found: " + id));
        model.addAttribute("property", property);
        model.addAttribute("provinces", referenceDataService.getAllProvinces());
        model.addAttribute("propertyTypes", referenceDataService.getUrbanPropertyTypes());
        if (property.getProvinceCode() != null) {
            model.addAttribute("municipalities",
                    referenceDataService.getMunicipalitiesByProvince(property.getProvinceCode()));
        }
        model.addAttribute("title", "Edit Urban Property");
        model.addAttribute("action", "update");
        return "urban-properties/form";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("property") UrbanPropertyDTO property,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("provinces", referenceDataService.getAllProvinces());
            model.addAttribute("propertyTypes", referenceDataService.getUrbanPropertyTypes());
            model.addAttribute("title", "Edit Urban Property");
            model.addAttribute("action", "update");
            return "urban-properties/form";
        }

        try {
            urbanPropertyService.update(id, property);
            redirectAttributes.addFlashAttribute("successMessage", "Urban property updated successfully");
            return "redirect:/urban-properties";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("provinces", referenceDataService.getAllProvinces());
            model.addAttribute("propertyTypes", referenceDataService.getUrbanPropertyTypes());
            model.addAttribute("title", "Edit Urban Property");
            model.addAttribute("action", "update");
            return "urban-properties/form";
        }
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            urbanPropertyService.delete(id);
            redirectAttributes.addFlashAttribute("successMessage", "Urban property deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/urban-properties";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        UrbanPropertyDTO property = urbanPropertyService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Urban property not found: " + id));
        model.addAttribute("property", property);
        model.addAttribute("title", "Urban Property Details");
        return "urban-properties/view";
    }
}