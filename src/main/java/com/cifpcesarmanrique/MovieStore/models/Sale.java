package com.cifpcesarmanrique.MovieStore.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Range;

@Entity
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotNull(message = "Debes indicar las unidades")
    @Min(value = 1, message = "El número mínimo de unidades es 1")
    @Max(value = 5, message = "El número máximo de unidades es 5")
    private Integer units;

    private String comercial;

    @ManyToOne(optional = false)
    @JoinColumn(
            name = "movie_id",          // nombre real de la FK en la tabla hija
            referencedColumnName = "id",
            nullable = false            // PK real en la tabla padre (si no es "id")
    )
    private Movie movie;

    public Sale() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUnits() {
        return units;
    }

    public void setUnits(int units) {
        this.units = units;
    }

    public String getComercial() {
        return comercial;
    }

    public void setComercial(String comercial) {
        this.comercial = comercial;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }
}
