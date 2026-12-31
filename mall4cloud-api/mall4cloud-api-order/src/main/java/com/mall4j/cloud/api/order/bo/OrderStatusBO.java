package com.mall4j.cloud.api.order.bo;

/**
 * @author FrozenWatermelon
 * @date 2020/12/30
 */
public class OrderStatusBO {

    private Long orderId;

    private Integer status;

    /**
     * 关闭原因：1 超时未支付，4 买家取消
     */
    private Integer closeType;

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getCloseType() {
        return closeType;
    }

    public void setCloseType(Integer closeType) {
        this.closeType = closeType;
    }

    @Override
    public String toString() {
        return "OrderStatusBO{" +
                "orderId=" + orderId +
                ", status=" + status +
                ", closeType=" + closeType +
                '}';
    }
}
