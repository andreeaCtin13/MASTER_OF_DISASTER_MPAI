package com.example.masterOfDisaster.controller;

import com.example.masterOfDisaster.dto.ComandaDTO;
import com.example.masterOfDisaster.dto.UtilizatorDTO;
import com.example.masterOfDisaster.entity.Comanda;
import com.example.masterOfDisaster.entity.TipComanda;
import com.example.masterOfDisaster.service.ComandaService;
import com.example.masterOfDisaster.service.UtilizatorService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class Home {

    private final UtilizatorService utilizatorService;
    private final ComandaService comandaService;

    @GetMapping("/home")
    public String getHome(Model model, HttpSession httpSession){
        List<UtilizatorDTO> utilizatori = utilizatorService.getAll();
        UtilizatorDTO currentUser = (UtilizatorDTO) httpSession.getAttribute("currentUser");
        model.addAttribute("utilizatori",utilizatori);
        model.addAttribute("comanda",new ComandaDTO());
        System.out.println("currentUser:" + currentUser);
        model.addAttribute("currentUser", currentUser);
        if (currentUser!=null) {
            List<ComandaDTO> comenzi = comandaService.getComandaForChelner(currentUser.getId());
            model.addAttribute("comenzi",comenzi);
        }
        return "home";
    }

    @PostMapping("/setCurrentUser")
    public String setCurrentUser(@RequestParam Long idUtilizator, HttpSession session){
        UtilizatorDTO utilizator =utilizatorService.getUtilizatorById(idUtilizator);
        session.setAttribute("currentUser", utilizator);
        System.out.println("utilizator:" + utilizator);
        return "redirect:/home";
    }

    @PostMapping("/postComanda")
    public String postComanda(@ModelAttribute ComandaDTO comanda,HttpSession httpSession){
        UtilizatorDTO currentUser = (UtilizatorDTO) httpSession.getAttribute("currentUser");
        comanda.setChelner_id(currentUser.getId());
        comandaService.addComanda(comanda);
        return "redirect:/home";
    }

    @GetMapping("/deleteComanda/{id}")
    public String deleteComanda(@PathVariable Long id){
        comandaService.deleteComanda(id);
        return "redirect:/home";
    }

    @PostMapping("/actualizeazaComanda")
    public String actualizeazaComanda(@RequestParam Long idComanda,
                                      @RequestParam TipComanda tipComanda) {
        comandaService.actualizeazaTipComanda(idComanda, tipComanda);
        return "redirect:/home";
    }
}
