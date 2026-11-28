package itheima.demooo3.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import itheima.demooo3.dto.PageDTO;
import itheima.demooo3.entity.Order;
import itheima.demooo3.mapper.OrderMapper;
import itheima.demooo3.result.PageResult;
import itheima.demooo3.service.OrderService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    @Resource
    private OrderMapper orderMapper;

    @Override
    public PageResult page(PageDTO pageDTO) {
        PageHelper.startPage(pageDTO.getPage(), pageDTO.getPageSize());
        Page<Order> page = orderMapper.selectPage(pageDTO);
        return new PageResult(page.getTotal(), page.getResult());
    }
}
