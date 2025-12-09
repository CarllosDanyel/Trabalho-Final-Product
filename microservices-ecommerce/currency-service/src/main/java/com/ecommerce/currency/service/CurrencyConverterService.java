package com.ecommerce.currency.service;

import com.ecommerce.currency.exception.CurrencyNotFoundException;
import com.ecommerce.currency.model.Currency;
import com.ecommerce.currency.repository.CurrencyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class CurrencyConverterService {
    
    @Autowired
    private CurrencyRepository repository;
    
    @Autowired
    private Environment environment;
    
    public Currency convertCurrency(BigDecimal amount, String from, String to) {
        Currency currency = repository.findByFromAndTo(from, to);
        
        if (currency == null) {
            throw new CurrencyNotFoundException("Conversão de moeda não encontrada de " + from + " para " + to);
        }
        
        BigDecimal convertedValue = amount.multiply(currency.getConversionFactor())
                .setScale(2, RoundingMode.HALF_UP);
        
        currency.setConvertedValue(convertedValue);
        currency.setEnvironment(environment.getProperty("local.server.port"));
        
        return currency;
    }
    
    public Currency createCurrency(Currency currency) {
        return repository.save(currency);
    }
}
