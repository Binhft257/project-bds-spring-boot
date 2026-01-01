package com.javaweb.repository.custom.impl;

import com.javaweb.entity.BuildingEntity;
import com.javaweb.model.request.BuildingSearchRequest;
import com.javaweb.repository.BuildingRepositoryCustom;
import org.springframework.data.domain.Pageable;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.List;

public class BuildingRepositoryCustomImpl implements BuildingRepositoryCustom {
    public static void join(BuildingSearchRequest request, StringBuilder sql) {
        Long staffId= request.getStaffId();
        if(staffId!=null) {
            sql.append(" left join assignmentbuilding on b.id=assignmentbuilding.buildingid ");
        }

        Long areaTo=  request.getAreaTo();
        Long areaFrom= request.getAreaFrom();
        if(areaTo!=null|| areaFrom!=null) {
            sql.append(" left join rentarea on b.id=rentarea.buildingid ");
        }
    }

    public static void whereClause(BuildingSearchRequest request, StringBuilder where) {
        String name= request.getName();
        if(name!=null && !name.equals("")) {
            where.append(" and b.name like '%"+name+"%'");
        }
        Long floorArea= request.getFloorArea();
        if(floorArea!=null) {
            where.append(" and b.floorArea ="+floorArea);
        }
        String district= request.getDistrict();
        if(district!=null &&  !district.equals("")) {
            where.append(" and b.district = '" + district + "'");
        }
        String ward= request.getWard();
        if(ward!=null &&  !ward.equals("")) {
            where.append(" and b.ward like '%"+ward+"%'");
        }
        String street= request.getStreet();
        if(street!=null &&  !street.equals("")) {
            where.append(" and b.street like '%"+street+"%'");
        }
        Long numberOfBasement = request.getNumberOfBasement();
        if(numberOfBasement!=null) {
            where.append(" and b.numberOfBasement="+numberOfBasement);
        }
        String direction = request.getDirection();
        if(direction!=null &&  !direction.equals("")) {
            where.append(" and b.direction like '%"+direction+"%'");
        }
        Long level = request.getLevel();
        if(level!=null) {
            where.append(" and b.level="+level);
        }
        Long areaFrom = request.getAreaFrom();
        if(areaFrom!=null) {
            where.append(" and rentarea.value >="+ areaFrom);
        }
        Long areaTo = request.getAreaTo();
        if(areaTo!=null) {
            where.append(" and rentarea.value <="+ areaTo);
        }
        Long rentPriceFrom= request.getRentPriceFrom();
        if(rentPriceFrom!=null) {
            where.append(" and b.rentprice >="+ rentPriceFrom);
        }
        Long rentPriceTo= request.getRentPriceTo();
        if(rentPriceTo!=null) {
            where.append(" and b.rentprice <="+ rentPriceTo);
        }
        String managerName= request.getManagerName();
        if(managerName!=null && !managerName.equals("")) {
            where.append(" and b.managername like '%"+managerName+"%'");
        }
        String managerPhone= request.getManagerPhone();
        if(managerPhone!=null && !managerPhone.equals("")) {
            where.append(" and b.managerPhone = '" + managerPhone + "'");
        }
        Long staffId= request.getStaffId();
        if(staffId!=null) {
            where.append(" and assignmentbuilding.staffId = " + staffId);
        }
        List<String> typeCode = request.getTypeCode();
        if (typeCode != null && !typeCode.isEmpty()) {
            where.append(" AND (");
            for (int i = 0; i < typeCode.size(); i++) {
                String type = typeCode.get(i);
                where.append(" b.type LIKE '%" + type + "%' ");
                if (i != typeCode.size() - 1) {
                    where.append(" OR ");
                }
            }
            where.append(")");
        }

    }

    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public List<BuildingEntity> findAll(BuildingSearchRequest request) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT DISTINCT b.* FROM estateadvance.building b ");
        join(request,sql);
        StringBuilder where = new StringBuilder(" where 1=1 ");
        whereClause(request, where);
        sql.append(where);
        Query query= entityManager.createNativeQuery(sql.toString(),BuildingEntity.class);
        return query.getResultList();
    }

    @Override
    public List<BuildingEntity> findAllWithCondition(BuildingSearchRequest request, Pageable pageable) {
        StringBuilder sql = new StringBuilder("SELECT DISTINCT b.* FROM estateadvance.building b ");
        join(request, sql);

        StringBuilder where = new StringBuilder(" WHERE 1=1 ");
        whereClause(request, where);
        sql.append(where);

        // ✅ Thêm phân trang
        sql.append(" LIMIT ").append(pageable.getPageSize())
                .append(" OFFSET ").append(pageable.getOffset());

        Query query = entityManager.createNativeQuery(sql.toString(), BuildingEntity.class);
        return query.getResultList();
    }
    }

