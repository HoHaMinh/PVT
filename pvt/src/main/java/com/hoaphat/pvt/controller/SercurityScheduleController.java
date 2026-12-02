package com.hoaphat.pvt.controller;

import com.hoaphat.pvt.service.ISercurityScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/home/manager/security-messages")
public class SercurityScheduleController {
    private static final String REDIRECT_URL = "redirect:/home/manager/security-messages";

    @Autowired
    private ISercurityScheduleService sercurityScheduleService;

    @GetMapping
    public String showManagementPage(Model model, HttpServletRequest request) {
        model.addAttribute("username", request.getSession().getAttribute("username"));
        model.addAttribute("securityMessages", sercurityScheduleService.getAllForManagement());
        return "securityMessages";
    }

    @PostMapping("/create")
    public String create(@RequestParam(defaultValue = "") String str1,
                         @RequestParam(defaultValue = "") String str2,
                         @RequestParam(defaultValue = "") String str3,
                         @RequestParam(defaultValue = "") String str4,
                         RedirectAttributes redirectAttributes) {
        try {
            sercurityScheduleService.create(str1, str2, str3, str4);
            redirectAttributes.addFlashAttribute("mess", "Đã thêm thông báo mới.");
        } catch (IllegalArgumentException error) {
            redirectAttributes.addFlashAttribute("error", error.getMessage());
        }
        return REDIRECT_URL;
    }

    @PostMapping("/{id}/update")
    public String update(@PathVariable Integer id,
                         @RequestParam(defaultValue = "") String str1,
                         @RequestParam(defaultValue = "") String str2,
                         @RequestParam(defaultValue = "") String str3,
                         @RequestParam(defaultValue = "") String str4,
                         RedirectAttributes redirectAttributes) {
        try {
            sercurityScheduleService.update(id, str1, str2, str3, str4);
            redirectAttributes.addFlashAttribute("mess", "Đã cập nhật thông báo.");
        } catch (IllegalArgumentException error) {
            redirectAttributes.addFlashAttribute("error", error.getMessage());
        }
        return REDIRECT_URL;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            sercurityScheduleService.delete(id);
            redirectAttributes.addFlashAttribute("mess", "Đã xóa thông báo.");
        } catch (IllegalArgumentException error) {
            redirectAttributes.addFlashAttribute("error", error.getMessage());
        }
        return REDIRECT_URL;
    }
}
