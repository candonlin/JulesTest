package com.demo.mvvm_hilt.repository;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * author: Denny
 * created on: 2025/8/26 下午 03:51
 */
@Singleton // 讓整個 App 共用同一個實例
public class OrderRepository {

    private OrderHeader currentHeader;

    @Inject
    public OrderRepository() {
    }

    public void setCurrentHeader(OrderHeader header) {
        this.currentHeader = header;
    }

    public OrderHeader getCurrentHeader() {
        return currentHeader;
    }

    public static class OrderHeader {
        private String orderNo;
        private String customerName;

        public OrderHeader(String orderNo, String customerName) {
            this.orderNo = orderNo;
            this.customerName = customerName;
        }

        public String getOrderNo() {
            return orderNo;
        }

        public String getCustomerName() {
            return customerName;
        }
    }
}
