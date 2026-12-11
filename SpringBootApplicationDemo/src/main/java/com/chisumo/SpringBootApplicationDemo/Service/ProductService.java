package com.chisumo.SpringBootApplicationDemo.Service;

import com.chisumo.SpringBootApplicationDemo.Entity.Product;
import com.chisumo.SpringBootApplicationDemo.Repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {  //implements InitializingBean , DisposableBean

    private final ProductRepository productRepository;

    @Autowired
    public  ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
        System.out.println("ProductService created");
    }

    @PostConstruct
    public void init() {
        System.out.println("Init steps after ProductService created");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Destroy steps before ProductService destroyed");
    }

//    @Override
//    public void afterPropertiesSet() throws Exception {
//        System.out.println("afterPropertiesSet");
//    }

//    @Override
//    public void destroy() throws Exception {
//        System.out.println("destroy");
//    }
    public Product addProduct(Product product){
        return productRepository.save(product);
    }

    public Optional<Product> getProductById(Integer id){
        return productRepository.findById(id);
    }

    public Optional<Product> findByName(String name){
        return productRepository.findByName(name);
    }
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public void deleteProduct(Integer id){
        productRepository.deleteById(id);
    }

}
