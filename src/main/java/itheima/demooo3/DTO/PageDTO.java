package itheima.demooo3.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 分页查询参数
 */
@Data
public class PageDTO implements Serializable {

    /** 订单号，模糊匹配 */
    private String number;

    /** 页码，从 1 开始 */
    private int page;

    /** 每页条数 */
    private int pageSize;
}
