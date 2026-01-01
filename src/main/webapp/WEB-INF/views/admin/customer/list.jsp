<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@include file="/common/taglib.jsp" %>
<c:url var="formUrl" value="/admin/customer-list"/>
<%--<c:url var="formAjax" value="/api/customer"/>--%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>

<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>
        <%--<spring:message code="label.user.list"/>--%>
        Danh sách người dùng
    </title>
</head>

<body>
<div class="main-content">

    <div class="main-content-inner">
        <div class="breadcrumbs" id="breadcrumbs">
            <script type="text/javascript">
                try {
                    ace.settings.check('breadcrumbs', 'fixed')
                } catch (e) {
                }
            </script>

            <ul class="breadcrumb">
                <li>
                    <i class="ace-icon fa fa-home home-icon"></i>
                    <a href="<c:url value="/admin/home"/>">
                        <%--<spring:message code="label.home"/>--%>
                        Trang chủ
                    </a>
                </li>
                <li class="active">
                    <%--<spring:message code="label.user.list"/>--%>
                    Quản Lý Khách Hàng
                </li>
            </ul>
            <!-- /.breadcrumb -->
        </div>
        <div class="page-content">
            <div class="row">
                <div class="col-xs-12">
                    <c:if test="${messageResponse!=null}">
                        <div class="alert alert-block alert-${alert}">
                            <button type="button" class="close" data-dismiss="alert">
                                <i class="ace-icon fa fa-times"></i>
                            </button>
                                ${messageResponse}
                        </div>
                    </c:if>
                    <!-- PAGE CONTENT BEGINS -->
                    <form:form id="listForm" modelAttribute="modelSearch" action="/admin/customer-list" method="GET">
                        <div class="row">
                            <div class="col-xs-12">
                                <div class="widget-box table-filter">
                                    <div class="widget-header">
                                        <h4 class="widget-title">Tìm kiếm</h4>
                                        <div class="widget-toolbar">
                                            <a href="#" data-action="collapse">
                                                <i class="ace-icon fa fa-chevron-up"></i>
                                            </a>
                                        </div>
                                    </div>

                                    <div class="widget-body">
                                        <div class="widget-main">
                                            <!-- ✅ Form Spring MVC -->
                                            <form:form modelAttribute="modelSearch" id="ListForm" method="GET">
                                                <div class="form-horizontal">
                                                    <div class="row">
                                                        <!-- Dòng 1 -->
                                                        <div class="col-xs-12">
                                                            <div class="col-xs-4">
                                                                <label class="name">Tên Khách Hàng</label>
                                                                <form:input path="fullName" class="form-control"/>
                                                            </div>

                                                            <div class="col-xs-4">
                                                                <label class="name">Di Động</label>
                                                                <form:input path="phone" class="form-control"/>
                                                            </div>

                                                            <div class="col-xs-4">
                                                                <label class="name">Email</label>
                                                                <form:input path="email" class="form-control"/>
                                                            </div>
                                                        </div>

                                                        <!-- Dòng 2 -->
                                                        <div class="col-xs-12">
                                                            <div class="col-xs-4">
                                                                <label class="name">Nhân viên</label>
                                                                <form:select path="staffId" class="form-control">
                                                                    <form:option
                                                                            value="">---Chọn Nhân viên---</form:option>
                                                                    <form:options items="${ListStaffs}"/>
                                                                </form:select>
                                                            </div>
                                                        </div>

                                                        <!-- Nút tìm kiếm -->
                                                        <div class="col-xs-12" style="margin-top: 15px">
                                                            <div class="col-xs-6">
                                                                <button class="btn btn-danger" id="btnSearchCustomer">
                                                                    Tìm kiếm
                                                                </button>
                                                            </div>
                                                        </div>
                                                    </div>
                                                </div>
                                            </form:form>
                                        </div>
                                    </div>
                                </div>
                                <security:authorize access="hasRole('MANAGER')">
                                <!-- Nút thêm / xóa khách hàng -->
                                <div class="pull-right">
                                    <a href="customer-edit" class="btn btn-info" title="Thêm khách hàng">
                                        <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16"
                                             fill="currentColor" class="bi bi-building-add" viewBox="0 0 16 16">
                                            <path
                                                    d="M12.5 16a3.5 3.5 0 1 0-7 0h7.5-5v1h1a.5.5 0 0 1 1 0v1h1a.5.5 0 0 1 1 0v-1h1a.5.5 0 0 1 1 0h-1v-1Z"/>
                                            <path d="M2 1a1 1 0 0 0-1 1v10h1V3h12v9h1V2a1 1 0 0 0-1-1H2Z"/>
                                            <path d="M4 2.5a.5.5 0 0 0-1 0v10a.5.5 0 0 0 1 0v-10Z"/>
                                        </svg>
                                    </a>

                                    <button class="btn btn-danger" title="Xóa khách hàng" id="btnDeleteAll">
                                        <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16"
                                             fill="currentColor" class="bi bi-building-dash" viewBox="0 0 16 16">
                                            <path
                                                    d="M12.5 16a3.5 3.5 0 1 0-7 0h7.5-5v1h1a.5.5 0 0 1 1 0v1h1a.5.5 0 0 1 1 0v-1h1a.5.5 0 0 1 1 0h-1v-1Z"/>
                                            <path d="M2 1a1 1 0 0 0-1 1v10h1V3h12v9h1V2a1 1 0 0 0-1-1H2Z"/>
                                            <path d="M4 2.5a.5.5 0 0 0-1 0v10a.5.5 0 0 0 1 0v-10Z"/>
                                        </svg>
                                    </button>
                                </div>
                                </security:authorize>
                            </div>
                        </div>
                    </form:form>
                    <%--                        bảng danh sách--%>
                    <div class="row" style="margin: 30px 0;">
                        <div class="col-xs-12" style="padding:0;">
                            <div class="table-responsive">

                                <display:table name="${model.listResult}" cellspacing="0" cellpadding="0"
                                               requestURI="/admin/customer-list"
                                               partialList="true" sort="external"
                                               size="${model.totalItems}"
                                               defaultsort="2" defaultorder="ascending"
                                               id="tableList"
                                               pagesize="${model.maxPageItems}"
                                               export="false"
                                               class="table table-fcv-ace table-striped table-bordered table-hover dataTable no-footer"
                                               style="margin: 3em 0 1.5em;">

                                    <display:column title="<fieldset class='form-group'>
                    <input type='checkbox' id='checkAll' class='check-box-element'>
                    </fieldset>"
                                                    class="center select-cell"
                                                    headerClass="center select-cell">
                                        <fieldset>
                                            <input type="checkbox" name="checkList" value="${tableList.id}"
                                                   id="checkbox_${tableList.id}" class="check-box-element"/>
                                        </fieldset>
                                    </display:column>

                                    <display:column headerClass="text-left" property="fullName" title="Tên khách hàng"/>
                                    <display:column headerClass="text-left" property="phone" title="Di động"/>
                                    <display:column headerClass="text-left" property="email" title="Email"/>
                                    <display:column headerClass="text-left" property="demand" title="Nhu cầu"/>
                                    <display:column headerClass="text-left" property="createdBy" title="Người thêm"/>

                                    <display:column
                                            headerClass="text-left"
                                            property="createdDate"
                                            title="Ngày thêm"
                                            format="{0,date,yyyy-MM-dd HH:mm:ss}"/>


                                    <!-- ✅ Cột status hiển thị text -->
                                    <display:column headerClass="text-left" property="status" title="Tình trạng"/>


                                    <display:column headerClass="col-actions" title="Thao tác">
                                        <div class="hidden-sm hidden-xs btn-group">
                                            <security:authorize access="hasRole('MANAGER')">
                                                <button class="btn btn-xs btn-success" title="Giao khách hàng"
                                                        onclick="assignmentCustomer(${tableList.id})">
                                                    <i class="ace-icon fa fa-check bigger-120"></i>
                                                </button>
                                            </security:authorize>

                                            <a class="btn btn-xs btn-info" title="Sửa thông tin"
                                               href="/admin/customer-edit-${tableList.id}">
                                                <i class="ace-icon fa fa-pencil bigger-120"></i>
                                            </a>

                                            <security:authorize access="hasRole('MANAGER')">
                                                <button class="btn btn-xs btn-danger" title="Xóa khách hàng"
                                                        onclick="deleteCustomer(${tableList.id})">
                                                    <i class="ace-icon fa fa-trash-o bigger-120"></i>
                                                </button>
                                            </security:authorize>
                                        </div>
                                    </display:column>

                                </display:table>
                            </div>
                        </div>
                    </div>

                    <%--hết bảng--%>
                </div>
            </div>
        </div>
    </div>


</div>
<div class="modal fade" id="assignmentCustomerModal" role="dialog">
    <div class="modal-dialog">

        <!-- Modal content-->
        <div class="modal-content">
            <div class="modal-header">
                <h4 class="modal-title">Danh sách nhân viên</h4>
                <button type="button" class="close" data-dismiss="modal"
                        style="position: absolute; right: 1rem; top: 1rem;">&times;
                </button>
            </div>
            <div class="modal-body">
                <table class="table table-striped table-bordered table-hover" id="staffList"
                       style="text-align: center;">
                    <thead>
                    <tr>

                        <th style="text-align: center;">Chọn</th>
                        <th style="text-align: center;">Tên nhân viên</th>
                    </tr>
                    </thead>

                    <tbody>

                    </tbody>
                </table>
                <input type="hidden" id="customerId" name="customerId" value="">
            </div>

            <div class="modal-footer">
                <button type="button" class="btn btn-default" data-dismiss="modal" id="btnAssignmentCustomer">Giao
                    tòa nhà
                </button>
                <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
            </div>
        </div>

    </div>
</div>
<script type="text/javascript">
    $('#btnSearchCustomer').click(function (e) {
        e.preventDefault();
        $('#listForm').submit();
    });

    function assignmentCustomer(customerId) {
        // Gán id vào hidden
        $('#customerId').val(customerId);
        staffs(customerId);
        $('#assignmentCustomerModal').modal();
    }

    $('#btnAssignmentCustomer').click(function (e) {
        e.preventDefault();
        var data = {};
        data["customerId"] = $('#customerId').val();
        var staffs = $('#staffList').find('tbody input[type= checkbox]:checked').map(function () {
            return $(this).val();
        }).get();
        data["staffs"] = staffs;
        $.ajax({
            type: "POST",
            url: "/api/customer/assignment",
            data: JSON.stringify(data),
            contentType: "application/json",
            dataType: "json",
            success: function (respond) {
                alert("Thêm thành cog");
                window.location.href = "/admin/customer-list";
            },
            error: function (respond) {
                console.log("fail");
                console.log(respond);
            }
        });
    })

    function staffs(customerId) {
        $.ajax({
            url: "/api/customer/" + customerId + "/staffs",
            type: "GET",
            // data: JSON.stringify(data),
            // contentType:"application/json",
            dataType: 'json',
            success: function (response) {
                var row = '';
                $.each(response.data, function (index, item) {
                    row += '<tr>';
                    row += '<td class="text-center"><input type="checkbox" value=' + item.staffId +
                        ' id="checkbox_' + item.staffId + '" class="check-box-element" ' + item.checked + '></td>';
                    row += '<td class="text-center">' + item.fullName + '</td>';
                    row += '</tr>';
                });
                $('#staffList tbody').html(row);
                console.info("Successss");
            },
            error: function (response) {
                console.log("failed");
                window.location.href = '<c:url value="/admin/customer-list?message=error"/>';
                console.log(response);
            }
        });
    }

    function deleteCustomer(data) {
        var id = [data];
        deleteCustomers(id);
    }

    $('#btnDeleteAll').click(function (e) {
        e.preventDefault();
        var id = $('#tableList').find('tbody input[type= checkbox]:checked').map(function () {
            return $(this).val();
        }).get();
        deleteCustomers(id);
    });

    function deleteCustomers(id) {
        $.ajax({
            type: "DELETE",
            url: "/api/customer",
            data: JSON.stringify(id),
            contentType: "application/json",
            dataType: "json",
            success: function (respond) {
                alert("Xóa thành công");
                window.location.href = "/admin/customer-list";
            },
            error: function (respond) {
                console.log("fail");
                console.log(respond);
            }
        });
    }
</script>
</body>

</html>