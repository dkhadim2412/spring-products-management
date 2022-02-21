package sn.dkhadim.productsmanagement.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.dkhadim.productsmanagement.exceptions.ProductNotFoundException;
import sn.dkhadim.productsmanagement.models.Product;
import sn.dkhadim.productsmanagement.services.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productService.allProducts();
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<Product> getProductByID(@PathVariable Long id){
        Product product = productService.productByID(id).orElseThrow(() -> { return new ProductNotFoundException("Product not found"); });
        return new ResponseEntity<Product>(product, HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) throws ProductNotFoundException{
        productService.deleteProduct(id);
        return new ResponseEntity<String>("Vous avez supprimé le produit avec succes", HttpStatus.OK);
    }

    @PostMapping("/products")
    public ResponseEntity<Product> addProduct(@RequestBody Product product){
        Product productSaved = productService.saveProduct(product);
        return new ResponseEntity<Product>(productSaved, HttpStatus.CREATED);
    }

}

