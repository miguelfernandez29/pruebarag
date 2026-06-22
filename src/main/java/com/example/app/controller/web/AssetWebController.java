package com.example.app.controller.web;

import com.example.app.dto.AssetDocumentDTO;
import com.example.app.service.AssetDocumentService;
import com.example.app.service.ReferenceDataService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/assets")
public class AssetWebController {

    private final AssetDocumentService assetDocumentService;
    private final ReferenceDataService referenceDataService;

    public AssetWebController(AssetDocumentService assetDocumentService,
                              ReferenceDataService referenceDataService) {
        this.assetDocumentService = assetDocumentService;
        this.referenceDataService = referenceDataService;
    }

    @GetMapping
    public String listAssets(Model model) {
        List<AssetDocumentDTO> assets = assetDocumentService.findAllAssets();
        model.addAttribute("assets", assets);
        model.addAttribute("title", "Asset List");
        return "assets/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        AssetDocumentDTO asset = new AssetDocumentDTO();
        asset.setTransmissionPercentage(new BigDecimal("100"));
        model.addAttribute("asset", asset);
        model.addAttribute("assetNatures", referenceDataService.getAssetNatures());
        model.addAttribute("positionTypes", referenceDataService.getPositionTypes());
        model.addAttribute("title", "New Asset");
        model.addAttribute("action", "create");
        return "assets/form";
    }

    @PostMapping("/create")
    public String createAsset(@Valid @ModelAttribute("asset") AssetDocumentDTO asset,
                              BindingResult result,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("assetNatures", referenceDataService.getAssetNatures());
            model.addAttribute("positionTypes", referenceDataService.getPositionTypes());
            model.addAttribute("title", "New Asset");
            model.addAttribute("action", "create");
            return "assets/form";
        }

        try {
            assetDocumentService.createAsset(asset);
            redirectAttributes.addFlashAttribute("successMessage", "Asset created successfully");
            return "redirect:/assets";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("assetNatures", referenceDataService.getAssetNatures());
            model.addAttribute("positionTypes", referenceDataService.getPositionTypes());
            model.addAttribute("title", "New Asset");
            model.addAttribute("action", "create");
            return "assets/form";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        AssetDocumentDTO asset = assetDocumentService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Asset not found: " + id));
        model.addAttribute("asset", asset);
        model.addAttribute("assetNatures", referenceDataService.getAssetNatures());
        model.addAttribute("positionTypes", referenceDataService.getPositionTypes());
        model.addAttribute("title", "Edit Asset");
        model.addAttribute("action", "update");
        return "assets/form";
    }

    @PostMapping("/update/{id}")
    public String updateAsset(@PathVariable Long id,
                              @Valid @ModelAttribute("asset") AssetDocumentDTO asset,
                              BindingResult result,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("assetNatures", referenceDataService.getAssetNatures());
            model.addAttribute("positionTypes", referenceDataService.getPositionTypes());
            model.addAttribute("title", "Edit Asset");
            model.addAttribute("action", "update");
            return "assets/form";
        }

        try {
            assetDocumentService.updateAsset(id, asset);
            redirectAttributes.addFlashAttribute("successMessage", "Asset updated successfully");
            return "redirect:/assets";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("assetNatures", referenceDataService.getAssetNatures());
            model.addAttribute("positionTypes", referenceDataService.getPositionTypes());
            model.addAttribute("title", "Edit Asset");
            model.addAttribute("action", "update");
            return "assets/form";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteAsset(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            assetDocumentService.deleteAsset(id);
            redirectAttributes.addFlashAttribute("successMessage", "Asset deleted successfully");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/assets";
    }

    @GetMapping("/view/{id}")
    public String viewAsset(@PathVariable Long id, Model model) {
        AssetDocumentDTO asset = assetDocumentService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Asset not found: " + id));
        model.addAttribute("asset", asset);
        model.addAttribute("title", "Asset Details");
        return "assets/view";
    }

    @PostMapping("/conform/{id}")
    public String conformAsset(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            assetDocumentService.markAsConformed(id);
            redirectAttributes.addFlashAttribute("successMessage", "Asset marked as conformed");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/assets";
    }
}