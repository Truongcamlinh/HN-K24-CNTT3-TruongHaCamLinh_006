package com.session11.hackathon.controller;

import com.session11.hackathon.config.UploadPathConfig;
import com.session11.hackathon.model.Flight;
import com.session11.hackathon.service.FlightService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

@Controller
@RequestMapping("/flights")
public class FlightController {
    @Autowired
    private FlightService service;

    @GetMapping
    public String list(@RequestParam(required = false) String keyword, Model model) {
        model.addAttribute("flights", service.search(keyword));
        return "flight-list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("flight", new Flight());
        return "flight-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("flight") Flight flight,
                       BindingResult result,
                       @RequestParam(value = "file", required = false) MultipartFile file) throws IOException {

        if (result.hasErrors()) {
            return "flight-form";
        }

        if (file != null && !file.isEmpty()) {
            flight.setAirlineLogo(storeImage(file));
        }

        service.save(flight);
        return "redirect:/flights";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Flight flight = service.findById(id);
        if (flight == null) {
            return "redirect:/flights";
        }
        model.addAttribute("flight", flight);
        return "flight-form";
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute("flight") Flight flight,
                         BindingResult result,
                         @RequestParam(value = "file", required = false) MultipartFile file) throws IOException {

        if (result.hasErrors()) {
            return "flight-form";
        }

        Flight existing = service.findById(flight.getId());
        if (existing == null) {
            return "redirect:/flights";
        }

        if (file != null && !file.isEmpty()) {
            flight.setAirlineLogo(storeImage(file));
        } else {
            flight.setAirlineLogo(existing.getAirlineLogo());
        }

        service.update(flight);
        return "redirect:/flights";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/flights";
    }

    private String storeImage(MultipartFile file) throws IOException {
        Path uploadPath = UploadPathConfig.resolveUploadDir();
        File dir = uploadPath.toFile();
        if (!dir.exists()) {
            dir.mkdirs();
        }

        String originalFileName = StringUtils.cleanPath(file.getOriginalFilename());
        String fileName = System.currentTimeMillis() + "_" + originalFileName;
        Path targetLocation = uploadPath.resolve(fileName);
        java.nio.file.Files.copy(file.getInputStream(), targetLocation, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        return fileName;
    }
}

