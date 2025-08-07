package com.ra.bai06;

import com.ra.bai06.Entity.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "productservlet", value = "/ProductServlet")
public class ProductServlet extends HttpServlet {
    private final List<Product> products = new ArrayList<>();

    public void init() {
        products.add(new Product(1, "Gạo Lứt", "Mô tả gạo lứt", 20000, "https://login.medlatec.vn//ImagePath/images/20211127/20211127_gao-lut-co-tot-khong-2.png"));
        products.add(new Product(2, "Lạc Rang", "Mô tả lạc rang", 5000, "https://danviet.ex-cdn.com/files/f1/296231569849192448/2022/8/5/lac-rang-muoi-1659687349531461745645.jpeg"));
        products.add(new Product(3, "Muối Vừng", "Mô tả muối vừng", 50000, "https://cf.shopee.vn/file/85a100e6c30d8fa0535802b12f179cb1"));
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String active = request.getParameter("active");
        if(active != null && active.equals("delete")){
            int id = Integer.parseInt(request.getParameter("id"));
            Product product = null;
            for (Product p : products) {
                if (p.getId() == id) {
                    product = p;
                    break;
                }
            }
            if (product != null) {
                products.remove(product);
                request.setAttribute("products", products);
                request.getRequestDispatcher("layout/productList.jsp").forward(request, response);
            } else {
                request.getRequestDispatcher("index.jsp").forward(request, response);
            }
        } else {
            request.setAttribute("products", products);
            request.getRequestDispatcher("layout/productList.jsp").forward(request, response);
        }
    }


    public void destroy() {
    }
}