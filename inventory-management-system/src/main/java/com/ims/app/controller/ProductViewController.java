package com.ims.app.controller;

import com.ims.app.model.Product;
import com.ims.app.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ProductViewController {

    @Autowired
    private ProductService productService;

    // HOME PAGE: SEARCH + SORT + LOW STOCK
    @GetMapping("/")
    public String viewHomePage(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String sort,
            Model model
    ) {

        List<Product> list;

        // ------------------- SEARCH -------------------
        if (keyword != null && !keyword.isEmpty()) {
            switch (type) {
                case "name":
                    list = productService.searchByName(keyword);
                    break;
                case "price":
                    list = productService.searchByPrice(Double.parseDouble(keyword));
                    break;
                case "quantity":
                    list = productService.searchByQuantity(Integer.parseInt(keyword));
                    break;
                default:
                    list = productService.getAllProducts();
            }
        } else {
            list = productService.getAllProducts();
        }

        // ------------------- SORTING -------------------
        if (sort != null) {
            switch (sort) {
                case "name":
                    list.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
                    break;

                case "price":
                    list.sort((a, b) -> Double.compare(a.getPrice(), b.getPrice()));
                    break;

                case "quantity":
                    list.sort((a, b) -> Integer.compare(a.getQuantity(), b.getQuantity()));
                    break;
            }
        }

        // Low Stock
        List<Product> lowStock = productService.getLowStockProducts();

        model.addAttribute("productList", list);
        model.addAttribute("lowStockCount", lowStock.size());

        return "index";
    }

    // SHOW ADD FORM
    @GetMapping("/newProductForm")
    public String showNewProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "add";
    }

    // SAVE PRODUCT
    @PostMapping("/newProduct")
    public String saveProduct(@ModelAttribute("product") Product product) {
        productService.saveProduct(product);
        return "redirect:/";
    }

    // SHOW EDIT FORM
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, Model model) {
        Product product = productService.getProductById(id);
        model.addAttribute("product", product);
        return "edit";
    }

    // UPDATE PRODUCT
    @PostMapping("/update/{id}")
    public String updateProduct(
            @PathVariable String id,
            @ModelAttribute("product") Product product
    ) {
        product.setId(id);
        productService.saveProduct(product);
        return "redirect:/";
    }

    // DELETE PRODUCT
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable String id) {
        productService.deleteProduct(id);
        return "redirect:/";
    }
}
