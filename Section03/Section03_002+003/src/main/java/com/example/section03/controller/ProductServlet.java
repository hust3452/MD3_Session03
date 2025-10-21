package com.example.section03.controller;

import com.example.section03.model.Product;
import com.example.section03.service.ProductService;
import com.example.section03.service.ProductServicelmp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ProductServlet", value = "/ProductServlet")
public class ProductServlet extends HttpServlet {
    private ProductService productService;
    public ProductServlet() {
        productService = new ProductServicelmp();
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    findAllProducts(request,response);
    }


    public void findAllProducts(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Product> listProduct = productService.findAll();
//        System.out.println("so luong"+listProduct.size());
        request.setAttribute("listProduct", listProduct);
        request.getRequestDispatcher("view/products.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        if (action.equals("add")) {
            Product product = new Product();
            product.setId(Integer.parseInt(request.getParameter("id")));
            product.setName(request.getParameter("name"));
            product.setDesc(request.getParameter("desc"));
            product.setImage(request.getParameter("image"));
            boolean result = productService.add(product);

            if (result) {
                findAllProducts(request,response);
            }else {
                request.getRequestDispatcher("view/eror.jsp").forward(request, response);
            }
        }
        if(action.equals("delete")) {
            String idCheck = request.getParameter("id");
            if(idCheck != null) {
                try{
                    int id = Integer.parseInt(idCheck);
                    ProductServicelmp product = new ProductServicelmp();
                    product.delete(id);
                    findAllProducts(request,response);
                    System.out.println("id"+id);
                }catch (NumberFormatException e) {
                    e.printStackTrace();
                    response.getWriter().println("ID khong hop le");
                }
            }else {
                response.getWriter().println("Khong tim thay ID");
            }
        }
        if(action.equals("update")) {
        String idCheck = request.getParameter("id");
        if(idCheck != null) {
            try{
                int id = Integer.parseInt(idCheck);
                Product product = new Product();
                product.setId(id);
                product.setName(request.getParameter("name"));
                product.setDesc(request.getParameter("desc"));
                product.setImage(request.getParameter("image"));
                boolean result = productService.updateProduct(product);
                if (result){
                    findAllProducts(request,response);
                }else {
                    request.getRequestDispatcher("view/eror.jsp").forward(request, response);
                }
            } catch (NumberFormatException e) {
                throw new RuntimeException(e);
            }
        }
        }
    }
}