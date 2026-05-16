package com.carbonx.service;

import com.carbonx.model.ColumnOrder;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

public interface ColumnOrderService {

    List<ColumnOrder> getColumnOrder(HttpServletRequest request, int scope, int entity);

    void addUpdateColumnOrder(HttpServletRequest request, List<ColumnOrder> columnsList, int scope, int entity);
}
