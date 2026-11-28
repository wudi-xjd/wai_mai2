package itheima.demooo3.service;

import itheima.demooo3.dto.PageDTO;
import itheima.demooo3.result.PageResult;

public interface OrderService {

    PageResult page(PageDTO pageDTO);
}
