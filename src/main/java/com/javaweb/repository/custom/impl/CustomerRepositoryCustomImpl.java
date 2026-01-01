package com.javaweb.repository.custom.impl;

import com.javaweb.entity.BuildingEntity;
import com.javaweb.entity.CustomerEntity;
import com.javaweb.model.request.CustomerSearchRequest;
import com.javaweb.repository.CustomerRepositoryCustom;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.List;
@Repository
public class CustomerRepositoryCustomImpl implements CustomerRepositoryCustom {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<CustomerEntity> getCustomerWithCondition(Pageable pageable, CustomerSearchRequest customerSearchRequest) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT DISTINCT c.* FROM estateadvance.customer c ");
        StringBuilder where = new StringBuilder(" where is_active=1 ");
        String fullName = customerSearchRequest.getFullName();
        String phone = customerSearchRequest.getPhone();
        String email = customerSearchRequest.getEmail();
        Long staffId= customerSearchRequest.getStaffId();
        if(staffId!=null) {
            sql.append(" left join assignmentcustomer on c.id=assignmentcustomer.customerid ");
            where.append(" and assignmentcustomer.staffid = " + staffId);
        }
        if(fullName!=null &&  !fullName.equals("")) {
            where.append(" and c.fullname like '%"+fullName+"%'");
        }
        if(phone!=null &&  !phone.equals("")) {
            where.append(" and c.phone like '%"+phone+"%'");
        }
        if(email!=null &&  !email.equals("")) {
            where.append(" and c.email like '%"+email+"%'");
        }
        sql.append(where);

        // ✅ Thêm phân trang
        if (pageable != null) {
            sql.append(" LIMIT ").append(pageable.getPageSize())
                    .append(" OFFSET ").append(pageable.getOffset());
        }

        Query query = entityManager.createNativeQuery(sql.toString(), CustomerEntity.class);
        return query.getResultList();
    }
}
