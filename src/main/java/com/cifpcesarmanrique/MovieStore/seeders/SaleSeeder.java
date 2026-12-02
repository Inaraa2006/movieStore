package com.cifpcesarmanrique.MovieStore.seeders;

import com.cifpcesarmanrique.MovieStore.interfaces.IMovieService;
import com.cifpcesarmanrique.MovieStore.interfaces.ISaleService;
import com.cifpcesarmanrique.MovieStore.models.Sale;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Crea una venta anónima de ejemplo si todavía no hay ventas.
 */
@Component
public class SaleSeeder implements CommandLineRunner {
    @Autowired
    private IMovieService ms;

    @Autowired
    private ISaleService ss;

    @Override
    public void run(String... args) {
        // Evita duplicar ventas en cada arranque
        if (ss.count() > 0) return;

        ms.findAll().stream()
                .filter(movie -> movie.getTitle().equals("Amanecer futuro"))
                .findFirst()
                .ifPresent(movie -> {
                    Sale sale = new Sale();
                    sale.setUnits(2);
                    sale.setComercial(null); // venta anónima
                    sale.setMovie(movie);
                    ss.create(sale);
                });
    }
}