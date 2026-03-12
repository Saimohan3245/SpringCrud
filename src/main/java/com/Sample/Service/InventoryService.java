package com.Sample.Service;



import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Sample.Entity.Product;
import com.Sample.Repository.InventoryRepo;


@Service
public class InventoryService {
	@Autowired
	private  InventoryRepo repo;
	public Product SaveData(Product p) {
		  Product p1=repo.save(p);
		return p1; 
		
	}
	//methods to read all product data
	public List<Product> readAllProducts(){
		List<Product> all=repo.findAll();
		return all;
		
	}
	//Method to delete a product
	public void deleteProduct(int id) {
		repo.deleteById(id);
	}
	//update the product
	public Product updateProduct(int id, Product np) {
		Optional<Product> temp=repo.findById(id);
		if(temp.isPresent()) {
			Product op=temp.get();
			op.setName(np.getName());
			op.setPqty(np.getPqty());
			op.setPprice(np.getPprice());
			return repo.save(op);
			
			
			}
		else {
			throw new RuntimeException("product not found");
		}
		
	}
	

}
