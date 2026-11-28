package itheima.demooo3.mapper;

import com.github.pagehelper.Page;
import itheima.demooo3.dto.PageDTO;
import itheima.demooo3.entity.Order;
import org.apache.ibatis.annotations.Mapper;

/**
 * 订单 Mapper，SQL 写在 resources/mapper/OrderMapper.xml
 */
@Mapper
public interface OrderMapper {

    Page<Order> selectPage(PageDTO pageDTO);
}
