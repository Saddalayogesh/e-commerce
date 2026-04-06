package com.ecommerce.util;

import com.ecommerce.model.Product;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvParser {
    /*
    method to convert product.csv file
    into list of product

    method name
    arugements
    return type
    access modifer

     */
    public List<Product> getProductsFromCsv() throws IOException {
        List<Product>products=new ArrayList<>();
        File file = new File("C://products.csv");
        BufferedReader br=new BufferedReader(new FileReader(file));
        br.readLine();
        String productData=br.readLine();
        while(productData != null){
            String[] split=productData.split(";");
            Product product=new Product();
            product.setId(Integer.parseInt(split[0]))
                    .setName(split[1])
                    .setMaxRetailPrice(Integer.parseInt(split[2]))
                    .setDiscountPercentage(Float.parseFloat(split[3]))
                    .setAvailable(Boolean.parseBoolean(split[4]))
                    .setRating(Integer.parseInt(split[5]))
                    .setCategory(split[6])
                    .setCompany(split[7])
                    .setManufacturedYear(Integer.parseInt(split[8]))
                products.add(Product);
            productData=


        }
    }


}
