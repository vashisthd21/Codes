package com.carbonx.service.impl;

import com.carbonx.exception.CarbonXException;
import com.carbonx.model.ColumnOrder;
import com.carbonx.repository.ColumnOrderRepository;
import com.carbonx.service.ColumnOrderService;
import com.carbonx.utils.CarbonXUtils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;
import java.util.List;

@Service
public class ColumnOrderServiceImpl implements ColumnOrderService {

    @Autowired
    private ColumnOrderRepository columnOrderRepository;

    @Value("${api.base.url}")
    private String baseUrl;

    private String getUserId(HttpServletRequest request) {
        String userId = null;
        String token = null;
        CarbonXUtils carbonXUtils = new CarbonXUtils();
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        }
        if (token != null) {
            JSONObject claim = carbonXUtils.decodeToken(token, baseUrl);
            if (claim.has("user_id")) {
                userId = claim.getString("user_id");
            } else {
                throw new CarbonXException("Used Id not found");
            }
        } else {
            throw new CarbonXException("token not found");
        }
        return userId;
    }

    @Override
    public List<ColumnOrder> getColumnOrder(HttpServletRequest request, int scope, int entity) {
        String userId = getUserId(request);
        return columnOrderRepository.findByUserIdAndScopeAndEntityOrderByColumnOrder(userId, scope, entity);
    }

    @Override
    @Transactional
    public void addUpdateColumnOrder(HttpServletRequest request, List<ColumnOrder> columnsList, int scope, int entity) {
        try {
            String userId = getUserId(request);

            columnOrderRepository.deleteByUserId(userId);
            for (ColumnOrder cO : columnsList) {
                cO.setUserId(userId);
                cO.setScope(scope);
                cO.setEntity(entity);
            }
            columnOrderRepository.saveAll(columnsList);
        } catch (CarbonXException exception) {
            throw exception;
        } catch (Exception exception) {
            throw new CarbonXException("Unknown error occurred");
        }
    }
}
