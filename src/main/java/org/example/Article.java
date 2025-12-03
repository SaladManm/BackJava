package org.example;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table (name = "article")
public class Article {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private long id;
    private String libelle;
    private int quantity;
    private double price;

    public Article() {
    }

    public Article(Long id, String libelle, int quantity, double price) {
        this.id = id;
        this.libelle = libelle;
        this.quantity = quantity;
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format(
                "Article[id=%d, libelle='%s', quantity='%d', price='%f']",
                id, libelle, quantity, price);
    }

}