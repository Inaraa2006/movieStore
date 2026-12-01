package com.cifpcesarmanrique.MovieStore.controllers;

import com.cifpcesarmanrique.MovieStore.exceptions.MovieNotFoundException;
import com.cifpcesarmanrique.MovieStore.interfaces.IMovieService;
import com.cifpcesarmanrique.MovieStore.interfaces.ISaleService;
import com.cifpcesarmanrique.MovieStore.models.Movie;
import com.cifpcesarmanrique.MovieStore.models.Sale;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Gestiona el alta de ventas. Solo accesible para comerciales.
 */
@Controller
public class SaleController {

    @Autowired
    private IMovieService ms;

    @Autowired
    private ISaleService ss;

    // Solo se enlaza "units"; el parámetro "movie" de la URL no debe ir a Sale.movie
    @InitBinder("sale")
    public void initBinder(WebDataBinder binder) {
        binder.setAllowedFields("units");
    }

    // Muestra el formulario de venta de una película
    @PreAuthorize("hasRole('COMERCIAL')")
    @GetMapping("/sales/create")
    public String create(@RequestParam("movie") int movieId, Model model) {
        try {
            model.addAttribute("movie", ms.getMovie(movieId));
        } catch (MovieNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            return "error/error";
        }
        model.addAttribute("sale", new Sale());
        return "sales/create";
    }

    // Valida y guarda la venta del comercial autenticado
    @PreAuthorize("hasRole('COMERCIAL')")
    @PostMapping("/sales/create")
    public String store(@RequestParam("movie") int movieId,
                        @Valid @ModelAttribute("sale") Sale sale,
                        BindingResult result,
                        Authentication auth,
                        Model model) {
        Movie movie;
        try {
            movie = ms.getMovie(movieId);
        } catch (MovieNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            return "error/error";
        }

        // Si hay errores, se vuelve al formulario con los mensajes
        if (result.hasErrors()) {
            model.addAttribute("movie", movie);
            return "sales/create";
        }

        sale.setMovie(movie);
        sale.setComercial(auth.getName()); // movieFan del usuario autenticado
        ss.create(sale);

        return "redirect:/movies/" + movieId;
    }
}