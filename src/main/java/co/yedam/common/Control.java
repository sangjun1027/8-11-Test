package co.yedam.common;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import co.yedam.service.ProductService;
import co.yedam.service.ProductServiceImpl;
import co.yedam.vo.ProductVO;

public interface Control {
	void execute(HttpServletRequest req, HttpServletResponse resp) //
			throws ServletException, IOException;
	
	public class ProductListControl implements Control {
	 
		private ProductService svc = new ProductServiceImpl();

	    @Override
	    public void execute(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {
	        // 서비스 호출
	        List<ProductVO> list = svc.productList();
	        req.setAttribute("products", list);
	        req.getRequestDispatcher("productList.jsp")
	        .forward(req, resp);
	    }
	}
}