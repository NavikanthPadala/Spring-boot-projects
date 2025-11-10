package com.practice.spring.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.practice.spring.entities.Employee;
import com.practice.spring.entities.Entries;
import com.practice.spring.services.EmployeeService;
import com.practice.spring.services.EntriesService;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

    @Autowired
    private HttpSession httpSession;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private EntriesService entriesService;


    @GetMapping("/login")
    public ModelAndView loginPage() {
        return new ModelAndView("login");
    }

    @GetMapping("/register")
    public ModelAndView registerPage() {
        return new ModelAndView("register");
    }

    @PostMapping("/authenticate")
    public ModelAndView authenticate(@ModelAttribute("employee") Employee employee) {
        ModelAndView model = new ModelAndView();
        Employee user = null;
        try {
            user = employeeService.findByUsername(employee.getUsername());
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (user != null && employee.getPassword().equals(user.getPassword())) {
            model.setViewName("userhomepage");
            model.addObject("user", user);
            httpSession.setAttribute("user", user);

            List<Entries> entries = entriesService.findByUserId(user.getId());
            model.addObject("entrylist", entries);
        } else {
            model.setViewName("pwdunicrtpage");
        }
        return model;
    }

    @PostMapping("/save")
    public ModelAndView saveUser(@ModelAttribute("employee") Employee employee) {
        employeeService.saveEmp(employee);
        return new ModelAndView("login");
    }

    @GetMapping("/signout")
    public ModelAndView signout() {
        httpSession.invalidate();
        return new ModelAndView("login");
    }


    @PostMapping("/insertentry")
    public ModelAndView insertentry(@ModelAttribute("entries") Entries entries1) {
        entriesService.saveEmp(entries1);

        Employee user = (Employee) httpSession.getAttribute("user");
        if (user == null) {
            return new ModelAndView("login");
        }
        entries1.setUserid(user.getId());
        
        if (entries1.getDate() == null) {
            entries1.setDate(new java.util.Date());
        }

        List<Entries> entries = entriesService.findByUserId(user.getId());
        ModelAndView model = new ModelAndView("userhomepage");
        model.addObject("user", user); 
        model.addObject("entrylist", entries);
        return model;
    }

    @GetMapping("/saveentry")
    public ModelAndView saveentry() {
        return new ModelAndView("addentry");
    }

    @GetMapping("/viewEntry")
    public ModelAndView displayEntry(@RequestParam("id") Long id) {
        Entries entry = entriesService.findById(id);
        ModelAndView model = new ModelAndView("viewEntry"); 
        model.addObject("entry", entry);
        return model;
    }

    @GetMapping("/userhome")
    public ModelAndView userhome() {
        Employee user = (Employee) httpSession.getAttribute("user");
        if (user == null) {
            return new ModelAndView("login");
        }

        List<Entries> entries = entriesService.findByUserId(user.getId());
        ModelAndView model = new ModelAndView("userhomepage");
        model.addObject("entrylist", entries);
        return model;
    }

    @GetMapping("/updateEntry")
    public ModelAndView updateEntry(@RequestParam("id") Long id) {
        Employee user = (Employee) httpSession.getAttribute("user");
        if (user == null) {
            return new ModelAndView("login");
        }

        Entries entry = entriesService.findById(id);
        ModelAndView model = new ModelAndView("updateEntry");
        model.addObject("entry", entry);
        return model;
    }

    @PostMapping("/processEntryUpdate")
    public ModelAndView processEntryUpdate(@ModelAttribute("entries") Entries entries1) {
        entriesService.updateEmp(entries1);

        Employee user = (Employee) httpSession.getAttribute("user");
        if (user == null) {
            return new ModelAndView("login");
        }

        List<Entries> entries = entriesService.findByUserId(user.getId());
        ModelAndView model = new ModelAndView("userhomepage");
        model.addObject("user", user);
        model.addObject("entrylist", entries);
        return model;
    }

    @GetMapping("/deleteEntry")  
    public ModelAndView deleteEntry(@RequestParam("id") Long id) {
        Employee user = (Employee) httpSession.getAttribute("user");
        if (user == null) {
            return new ModelAndView("login");
        }

        Entries entry = entriesService.findById(id);
        entriesService.deleteEmp(entry);

        List<Entries> entries = entriesService.findByUserId(user.getId());
        ModelAndView model = new ModelAndView("userhomepage");
        model.addObject("user", user);  // ✅ add user back
        model.addObject("entrylist", entries);
        return model;
    }
}
