package co.yedam.web;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import co.yedam.common.Control;
import co.yedam.service.ProductService;
import co.yedam.service.ProductServiceImpl;
import co.yedam.vo.ProductVO;

public class ProductControl implements Control {

	public void exec(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		
	
		String cno = req.getParameter("cno");  
        
       
        int productId = 0;
        if(cno != null && !cno.isEmpty()) {
            productId = Integer.parseInt(cno);
        }

        ProductService svc = new ProductServiceImpl();
        
        ProductVO product = svc.productDetail(productId);
        
        req.setAttribute("product", product);
        
        RequestDispatcher dispatcher = req.getRequestDispatcher("productInfo.jsp");
        dispatcher.forward(req, resp);
    }

	@Override
	public void execute(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
	}

}