package com.ims.app.controller;

import java.util.List;

import com.ims.app.model.Product;
import com.ims.app.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductViewController {

    @Autowired
    private ProductService productService;

    // HOME PAGE
    @GetMapping("/")
    public String viewHomePage(@RequestParam(value = "keyword", required = false) String keyword,
                               @RequestParam(value = "type", required = false) String type,
                               Model model) {

        List<Product> list;

        // search options
        if (keyword != null && !keyword.isEmpty()) {
            if ("name".equals(type)) {
                list = productService.searchByName(keyword);
            } else if ("price".equals(type)) {
                list = productService.searchByPrice(Double.parseDouble(keyword));
            } else if ("quantity".equals(type)) {
                list = productService.searchByQuantity(Integer.parseInt(keyword));
            } else {
                list = productService.getAllProducts();
            }
        } else {
            list = productService.getAllProducts();
        }

        // low stock
        List<Product> lowStock = productService.getLowStockProducts();

        model.addAttribute("productList", list);
        model.addAttribute("lowStockCount", lowStock.size());

        return "index";
    }

    // ADD
    @GetMapping("/newProductForm")
    public String showNewProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "add";
    }

    @PostMapping("/newProduct")
    public String saveProduct(@ModelAttribute("product") Product product) {
        productService.saveProduct(product);
        return "redirect:/";
    }

    // EDIT
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, Model model) {
        Product product = productService.getProductById(id);
        model.addAttribute("product", product);
        return "edit";
    }

    @PostMapping("/update/{id}")
    public String updateProduct(@PathVariable String id, @ModelAttribute("product") Product product) {
        product.setId(id);
        productService.saveProduct(product);
        return "redirect:/";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable String id) {
        productService.deleteProduct(id);
        return "redirect:/";
    }
}
