package com.aruw.product.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Data
@Table("tb_product")
public class Product {

    @Id
    @Column("product_id")
    private Long id;

    @Column("product_title")
    private String title;

    @Column("product_price")
    private Double price;

    @Column("product_brand")
    private String brand;

    @Column("product_category")
    private String category;

    @Column("product_description")
    private String description;

    @Column("creation_date")
    private LocalDateTime creationDate;

}