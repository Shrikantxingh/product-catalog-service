package com.sample.productcatalogservice;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "products")
@Getter
@Setter
public class Product {

        @Id
        private Long id;
        private String name;
        private String description;
        private Long price;
}
