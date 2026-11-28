package itheima.demooo3.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单实体，对应 orders 表
 */
@Data
public class Order implements Serializable {

    private Long id;

    /** 订单号 */
    private String number;

    /** 状态：0 待支付，1 已支付 */
    private Integer status;

    /** 下单用户 id，对应 user_id */
    private Integer userId;

    /** 订单金额，用 BigDecimal 保证精度 */
    private BigDecimal amount;

    /** 备注 */
    private String remark;

    /** 下单时间，对应 create_time */
    private LocalDateTime createTime;

    /** 更新时间，对应 update_time */
    private LocalDateTime updateTime;
}
