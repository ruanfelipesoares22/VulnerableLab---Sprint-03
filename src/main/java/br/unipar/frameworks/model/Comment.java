package br.unipar.frameworks.model;

import jakarta.persistence.*;

@Entity
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 2000)
    private String text;

    @ManyToOne
    private Product product;

    public Comment() {}

    public Comment(Long id, String text, Product product) {
        this.id = id;
        this.text = text;
        this.product = product;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
}