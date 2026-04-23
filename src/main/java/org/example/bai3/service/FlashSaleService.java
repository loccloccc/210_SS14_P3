package org.example.bai3.service;

import jakarta.transaction.Transactional;
import org.example.bai3.model.Order;
import org.example.bai3.model.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FlashSaleService {

    @Autowired
    private SessionFactory sessionFactory;

    @Transactional
    public String buyNow(Long productId) {

        try {
            Session session = sessionFactory.getCurrentSession();

            Product product = session.get(Product.class, productId);

            if (product == null) {
                return "Sản phẩm không tồn tại";
            }

            if (product.getStock() <= 0) {
                return "Hết hàng";
            }


            Order order = new Order();
            order.setProductId(productId);
            order.setStatus("SUCCESS");
            session.save(order);


            product.setStock(product.getStock() - 1);

            return "Mua thành công";

        } catch (org.hibernate.StaleObjectStateException e) {

            return "Hệ thống đang bận, vui lòng thử lại";

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
