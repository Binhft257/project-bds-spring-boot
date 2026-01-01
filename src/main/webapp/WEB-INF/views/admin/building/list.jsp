
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@include file="/common/taglib.jsp" %>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>
        <%--<spring:message code="label.user.list"/>--%>
        Danh sách tòa nhà
    </title>
</head>
<body>
<div class="main-content">
    <div class="main-content-inner">
        <div class="breadcrumbs" id="breadcrumbs">
            <script type="text/javascript">
                try {
                    ace.settings.check('breadcrumbs', 'fixed')
                } catch (e) {}
            </script>

            <ul class="breadcrumb">
                <li>
                    <i class="ace-icon fa fa-home home-icon"></i>
                    <a href="#">Home</a>
                </li>
                <li class="active">Danh sách tòa nhà</li>
            </ul><!-- /.breadcrumb -->

        </div>

        <div class="page-content">
            <div class="page-header">
                <h1>
                    Danh sách tòa nhà
                    <small>
                        <i class="ace-icon fa fa-angle-double-right"></i>
                        overview &amp; stats
                    </small>
                </h1>
            </div><!-- /.page-header -->

            <div class="row">
                <div class="col-xs-12">
                    <div class="widget-box ui-sortable-handle">
                        <div class="widget-header">
                            <h5 class="widget-title">Tìm kiếm</h5>

                            <div class="widget-toolbar">
                                <a href="#" data-action="collapse">
                                    <i class="ace-icon fa fa-chevron-up"></i>
                                </a>

                            </div>
                        </div>

                        <div class="widget-body" style="font-family: 'Times New Roman', Times, serif;">
                            <div class="widget-main">
                                <form:form id="listForm" modelAttribute="modelSearch" action="/admin/building-list" method="GET">
                                <div class="row">
                                    <div class="form-group">
                                        <div class="col-xs-12">
                                            <div class="col-xs-6">
                                                <label class="name">Tên tòa nhà</label>
                                                <form:input type="text" class="form-control" path="name" />
                                            </div>
                                            <div class="col-xs-6">
                                                <label class="name">Diện tích sàn</label>
                                                <form:input type="number" class="form-control" path="floorArea"/>
                                            </div>
                                        </div>
                                    </div>

                                        <div class="col-xs-12">
                                            <div class="col-xs-2">
                                                <label class="name">Quận</label>
                                                <form:select class="form-control" path="district">
                                                    <form:option value="">---Chọn Quận---</form:option>
                                                    <form:options items="${districtCode}"/>

                                                </form:select>
                                            </div>
                                            <div class="col-xs-5">
                                                <label class="name">Phường</label>
                                                <form:input type="text" class="form-control" path="ward"/>
                                            </div>
                                            <div class="col-xs-5">
                                                <label class="name">Đường</label>
                                                <form:input type="text" class="form-control" path="street" />
                                            </div>
                                        </div>


                                        <div class="col-xs-12">
                                            <div class="col-xs-4">
                                                <label class="name">Số tầng hầm</label>
                                                <form:input type="text" class="form-control" path="numberOfBasement" />
                                            </div>
                                            <div class="col-xs-4">
                                                <label class="name">Hướng</label>
                                                <form:input type="text" class="form-control" path="direction"/>
                                            </div>
                                            <div class="col-xs-4">
                                                <label class="name">Hạng</label>
                                                <form:input type="number" class="form-control" path="level"/>
                                            </div>
                                        </div>

                                        <div class="col-xs-12">
                                            <div class="col-xs-3">
                                                <label class="name">Diện tích từ</label>
                                                <form:input type="text" class="form-control" path="areaFrom"/>
                                            </div>
                                            <div class="col-xs-3">
                                                <label class="name">Diện tích đến</label>
                                                <form:input type="text" class="form-control" path="areaTo"/>
                                            </div>
                                            <div class="col-xs-3">
                                                <label class="name">Giá thuê từ</label>
                                                <form:input type="number" class="form-control" path="rentPriceFrom"/>
                                            </div>
                                            <div class="col-xs-3">
                                                <label class="name">Giá thuê đến</label>
                                                <form:input type="number" class="form-control" path="rentPriceTo"/>
                                            </div>
                                        </div>

                                        <div class="col-xs-12">
                                            <div class="col-xs-5">
                                                <label class="name">Tên quản Lý</label>
                                                <input type="text" class="form-control">
                                            </div>
                                            <div class="col-xs-5">
                                                <label class="name">Sdt quản lý</label>
                                                <input type="text" class="form-control">
                                            </div>

                                            <security:authorize access="hasRole('MANAGER')">
                                            <div class="col-xs-2">
                                                <label class="name">Nhân viên</label>
                                                <form:select class="form-control" path="staffId">
                                                    <option value="">---Chọn Nhân viên---</option>
                                                    <form:options items="${ListStaffs}"/>
                                                </form:select>
                                            </div>
                                            </security:authorize>
                                        </div>

                                        <div class="col-xs-12">
                                            <div class="col-xs-6">
                                                <form:checkboxes items="${buildingType}" path="typeCode"/>
                                            </div>
                                        </div>

                                        <div class="col-xs-12">
                                            <div class="col-xs-6">
                                                <button class="btn btn-danger" id="btnSearchBuilding">Tìm
                                                    kiếm</button>
                                            </div>
                                        </div>
                                    </div>
                                </form:form>
                                </div>
                        </div>
                        <security:authorize access="hasRole('MANAGER')">
                        <div class="pull-right">
                            <a href="building-edit">
                            <button class="btn btn-info" title="thêm tòa nhà">
                                <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16"
                                     fill="currentColor" class="bi bi-building-add" viewBox="0 0 16 16">
                                    <path
                                            d="M12.5 16a3.5 3.5 0 1 0-7 0h7.5-5v1h1a.5.5 0 0 1 1 0v1h1a.5.5 0 0 1 1 0v-1h1a.5.5 0 0 1 1 0h-1v-1Z" />
                                    <path d="M2 1a1 1 0 0 0-1 1v10h1V3h12v9h1V2a1 1 0 0 0-1-1H2Z" />
                                    <path d="M4 2.5a.5.5 0 0 0-1 0v10a.5.5 0 0 0 1 0v-10Z" />
                                </svg>
                            </button>
                            </a>

                            <button class="btn btn-danger" title="xóa tòa nhà" id="btnDeleteAll">
                                <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16"
                                     fill="currentColor" class="bi bi-building-dash" viewBox="0 0 16 16">
                                    <path
                                            d="M12.5 16a3.5 3.5 0 1 0-7 0h7.5-5v1h1a.5.5 0 0 1 1 0v1h1a.5.5 0 0 1 1 0v-1h1a.5.5 0 0 1 1 0h-1v-1Z" />
                                    <path d="M2 1a1 1 0 0 0-1 1v10h1V3h12v9h1V2a1 1 0 0 0-1-1H2Z" />
                                    <path d="M4 2.5a.5.5 0 0 0-1 0v10a.5.5 0 0 0 1 0v-10Z" />
                                </svg>
                            </button>
                        </div>
                        </security:authorize>
                    </div>
                </div>
            </div>

            <!-- Bảng danh sách -->
            <div class="row" style="margin: 30px 0px;">
    <div class="col-xs-12" style="padding:0;">
        <div class="table-responsive">

            <display:table name="${model.listResult}" cellspacing="0" cellpadding="0"
                           requestURI="${formUrl}" partialList="true" sort="external"
                           size="${model.totalItems}" defaultsort="2" defaultorder="ascending"
                           id="tableList" pagesize="${model.maxPageItems}"
                           export="false"
                           class="table table-fcv-ace table-striped table-bordered table-hover dataTable no-footer"
                           style="margin: 3em 0 1.5em;">

                <!-- Checkbox chọn tất cả -->
                <display:column title="<fieldset class='form-group'>
                    <input type='checkbox' id='checkAll' class='check-box-element'>
                    </fieldset>" class="center select-cell" headerClass="center select-cell">
                    <fieldset>
                        <input type="checkbox" name="checkList" value="${tableList.id}"
                               id="checkbox_${tableList.id}" class="check-box-element"/>
                    </fieldset>
                </display:column>

                <!-- Các cột thông tin -->
                <display:column headerClass="text-left" property="name" title="Tên tòa nhà"/>
                <display:column headerClass="text-left" property="address" title="Địa chỉ"/>
                <display:column headerClass="text-left" property="numberOfBasement" title="Số tầng hầm"/>
                <display:column headerClass="text-left" property="managerName" title="Tên quản lý"/>
                <display:column headerClass="text-left" property="managerPhone" title="SĐT quản lý"/>
                <display:column headerClass="text-left" property="floorArea" title="Diện tích sàn"/>
                <display:column headerClass="text-left" property="emptyArea" title="Diện tích trống"/>
                <display:column headerClass="text-left" property="rentArea" title="Diện tích thuê"/>
                <display:column headerClass="text-left" property="brokerageFee" title="Phí môi giới"/>

                <!-- Cột thao tác -->
                <display:column headerClass="col-actions" title="Thao tác">
                    <div class="hidden-sm hidden-xs btn-group">
                     <security:authorize access="hasRole('MANAGER')">
                        <button class="btn btn-xs btn-success" title="Giao tòa nhà"
                                onclick="assignmentBuilding(${tableList.id})">
                            <i class="ace-icon fa fa-check bigger-120"></i>
                        </button>
                        </security:authorize>

                        <a class="btn btn-xs btn-info" title="Sửa tòa nhà"
                           href="/admin/building-edit-${tableList.id}">
                            <i class="ace-icon fa fa-pencil bigger-120"></i>
                        </a>
                        <security:authorize access="hasRole('MANAGER')">
                        <button class="btn btn-xs btn-danger" title="Xóa tòa nhà"
                                id="btnDelete" onclick="deleteBuilding(${tableList.id})">
                            <i class="ace-icon fa fa-trash-o bigger-120"></i>
                        </button>
                        </security:authorize>
                    </div>
                </display:column>

            </display:table>

        </div>
    </div>
</div>

            <!-- Hết bảng danh sách -->
        </div><!-- /.page-content -->
    </div>
</div><!-- /.main-content -->
<div class="modal fade" id="assignmentBuildingModal" role="dialog">
    <div class="modal-dialog">

        <!-- Modal content-->
        <div class="modal-content">
            <div class="modal-header">
                <h4 class="modal-title">Danh sách nhân viên</h4>
                <button type="button" class="close" data-dismiss="modal"
                        style="position: absolute; right: 1rem; top: 1rem;">&times;</button>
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
                <input type="hidden" id="buildingId" name="buildingId" value="">
            </div>

            <div class="modal-footer">
                <button type="button" class="btn btn-default" data-dismiss="modal" id="btnAssignmentBuilding">Giao
                    tòa nhà</button>
                <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
            </div>
        </div>

    </div>
</div>
<script>
        function assignmentBuilding(buildingId) {
            // Gán id vào hidden
            $('#buildingId').val(buildingId);
            staffs(buildingId);
            $('#assignmentBuildingModal').modal();
        }

    $('#btnAssignmentBuilding').click(function (e) {
        e.preventDefault();
        var data = {};
        data["buildingId"] = $('#buildingId').val();
        var staffs = $('#staffList').find('tbody input[type= checkbox]:checked').map(function () {
            return $(this).val();
        }).get();
        data["staffs"]= staffs;
        $.ajax({
            type: "POST",
            url : "/api/building/assignment",
            data: JSON.stringify(data),
            contentType: "application/json",
            dataType: "json",
            success: function (respond){
                alert("Thêm thành cog");
                window.location.href = "/admin/building-list";
            },
            error: function(respond){
                console.log("fail");
                console.log(respond);
            }
        });
    })

    function staffs(buildingId) {
        $.ajax({
            url: "/api/building/" + buildingId + "/staffs",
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
                window.location.href = '<c:url value="/admin/building-list?message=error"/>';
                console.log(response);
            }
        });
    }

</script>

<script>
    $('#btnSearchBuilding').click(function (e) {
        e.preventDefault();
        $('#listForm').submit();
    });

    function deleteBuilding(data){
        var id =[data];
        deleteBuildings(id);
    }
    $('#btnDeleteAll').click(function(e){
        e.preventDefault();
        var id = $('#table').find('tbody input[type= checkbox]:checked').map(function () {
            return $(this).val();
        }).get();
        deleteBuildings(id);
    });

    function deleteBuildings(id){
        $.ajax({
            type: "DELETE",
            url : "/api/building",
            data: JSON.stringify(id),
            contentType: "application/json",
            dataType: "json",
            success: function (respond){
                alert("Xóa thành công");
                window.location.href = "/admin/building-list";
            },
            error: function(respond){
                console.log("fail");
                console.log(respond);
            }
        });
    }
</script>

</body>

</html>
