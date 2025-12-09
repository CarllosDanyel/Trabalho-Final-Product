package com.ecommerce.product.service;

import com.ecommerce.product.exception.ProductNotFoundException;
import com.ecommerce.product.model.Product;
import com.ecommerce.product.repository.ProductRepository;
import com.ecommerce.product.response.CurrencyResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository repository;
    
    @Autowired
    private RestTemplate restTemplate;
    
    @Autowired
    private Environment environment;
    
    public Product getProductWithCurrency(Long id, String currency) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Produto não encontrado com id: " + id));
        
        Map<String, String> params = new HashMap<>();
        params.put("amount", product.getPrice().toString());
        params.put("from", "USD");
        params.put("to", currency);
        
        CurrencyResponse currencyResponse = restTemplate.getForObject(
                "http://localhost:8001/currency-service/{amount}/{from}/{to}",
                CurrencyResponse.class,
                params
        );
        
        if (currencyResponse != null) {
            product.setPrice(currencyResponse.getConvertedValue());
            product.setCurrency(currency);
        }
        
        product.setEnvironment(environment.getProperty("local.server.port"));
        
        return product;
    }
    
    public Product createProduct(Product product) {
        return repository.save(product);
    }
}
