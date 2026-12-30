package com.shop.inventory.service;

import com.shop.inventory.exception.ResourceNotFoundException;
import com.shop.inventory.model.Product;
import com.shop.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product create(Product p) {
        p.setId(null); // ensure a new row is always inserted
        return repo.save(p);
    }

    public List<Product> findAll() {
        return repo.findAll();
    }

    public Product findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));
    }

    public Product update(Long id, Product in) {
        Product existing = findById(id);
        existing.setName(in.getName());
        existing.setDescription(in.getDescription());
        existing.setPrice(in.getPrice());
        existing.setQuantity(in.getQuantity());
        existing.setCategory(in.getCategory());
        existing.setActive(in.getActive());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.delete(findById(id));
    }

    public List<Product> findByCategory(String category) {
        return repo.findByCategoryIgnoreCase(category);
    }
}
