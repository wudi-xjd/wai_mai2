package itheima.demooo3.controller;

import itheima.demooo3.dto.PageDTO;
import itheima.demooo3.result.PageResult;
import itheima.demooo3.result.Result;
import itheima.demooo3.service.OrderService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @Resource
    private OrderService orderService;

    @GetMapping("/orders")
    public Result<PageResult> page(@RequestParam(defaultValue = "1") int page,
                                   @RequestParam(defaultValue = "10") int size) {
        PageDTO pageDTO = new PageDTO();
        pageDTO.setPage(page);
        pageDTO.setPageSize(size);
        return Result.success(orderService.page(pageDTO));
    }
}
