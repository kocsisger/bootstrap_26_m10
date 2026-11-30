package hu.unideb.inf.bootstrap_m10.controller;

import hu.unideb.inf.bootstrap_m10.model.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.SpringVersion;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
    @GetMapping("/")
    public String showHomepage(){
        return "index";
    }

    @Autowired
    private PersonRepository personRepository;

    @GetMapping("/persons")
    public String getAllPersons(Model model){
        model.addAttribute("personsList", personRepository.findAll());
        return "persons";
    }
}
