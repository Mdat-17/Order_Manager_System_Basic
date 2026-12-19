package com.example.order_manager_system.utils;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageRequest;

public class PaginationUtils {
    private static final int DEFAULT_PAGE_NUMBER = 0;
    private static final int DEFAULT_PAGE_SIZE = 10;
    private static final int MAX_PAGE_SIZE = 100;

    //dùng public static để file khác chỉ việc PaginationUtils.buildPageRequest(tham số) để sử dụng
    public static Pageable buildPageRequest(Integer pageNumber, Integer pageSize){
        int queryPageNumber = DEFAULT_PAGE_NUMBER;
        int queryPageSize = DEFAULT_PAGE_SIZE;

        if(pageNumber != null && pageNumber >=0){
            queryPageNumber = pageNumber;
        }

        if(pageSize != null && pageSize >0){
            queryPageSize = pageSize;
        }

        if(queryPageSize > MAX_PAGE_SIZE){
            queryPageSize = MAX_PAGE_SIZE;
        }

        Sort sort = Sort.by(
            Sort.Order.asc("amount")
        );

        return PageRequest.of(queryPageNumber, queryPageSize, sort);
    }
}
