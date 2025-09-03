package com.sample.productcatalogservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1")
public class ProductCatalogRestController {

    private static final Logger logger = LoggerFactory.getLogger(ProductCatalogRestController.class);

    @Autowired
    ProductRepository productRepository;

    @Autowired
    TokenService tokenService;

    @PostMapping("/products")
    public ResponseEntity<?> updateProductDetails(@RequestBody Product product,
                                        @RequestHeader("Authorization") String token) {

        Principal principal =  tokenService.validateToken(token);
        if(principal.getState().equals("VALID"))
        {
            logger.info("Token validated successfully");
            // Token is valid, proceed with the update

            if(product.getName().equals(principal.getProductname())) // AUTHORIZATION OF REQUEST HAPPENS HERE
            {
                logger.info("Product Name matches with the token");
                productRepository.save(product);
                logger.info("Product updated successfully in the database: " + product);
                return  ResponseEntity.ok("Product Updated Successfully");
            }
            else
            {
                logger.info("Product name does not match with the token");
                return ResponseEntity.status(401).body("Unauthorized: Product Name does not match with the token");
            }

        }
        else
        {
            logger.info("Token not valid");
            return ResponseEntity.status(401).body("Unauthorized: Invalid Token");
        }

    }
}
