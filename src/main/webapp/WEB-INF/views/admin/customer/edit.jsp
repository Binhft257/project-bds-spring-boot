<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 9/25/2025
  Time: 7:02 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@include file="/common/taglib.jsp" %>

<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>
        <%--<spring:message code="label.user.list"/>--%>
        Thông tin khách hàng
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
                    <a href="#">Home</a>
                </li>
                <li class="active">Thông tin khách hàng</li>
            </ul><!-- /.breadcrumb -->
        </div>

        <div class="page-content">
            <div class="page-header">
                <h1>
                    Thông tin khách hàng
                    <small>
                        <i class="ace-icon fa fa-angle-double-right"></i>
                        overview &amp; stats
                    </small>
                </h1>
            </div><!-- /.page-header -->

            <div class="row" style="font-family: 'Times New Roman', Times, serif; margin-bottom: 60px">
                <form:form modelAttribute="customerEdit" id="listForm" method="POST">
                    <div class="col-xs-12">
                        <form:hidden path="id"/>

                        <div class="form-group">
                            <label class="col-xs-3">Tên khách hàng</label>
                            <div class="col-xs-9">
                                <form:input class="form-control" type="text" path="fullName"/>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-xs-3">Số điện thoại</label>
                            <div class="col-xs-9">
                                <form:input class="form-control" type="text" path="phone"/>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-xs-3">Email</label>
                            <div class="col-xs-9">
                                <form:input class="form-control" type="email" path="email"/>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-xs-3">Tên công ty</label>
                            <div class="col-xs-9">
                                <form:input class="form-control" type="text" path="companyName"/>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-xs-3">Nhu cầu</label>
                            <div class="col-xs-9">
                                <form:input class="form-control" type="text" path="demand"/>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-xs-3">Tình trạng</label>
                            <div class="col-xs-9">
                                <form:input class="form-control" type="text" path="status"/>
                            </div>
                        </div>


                        <div class="form-group">
                            <label class="col-xs-3"></label>
                            <div class="col-xs-9">
                                <c:if test="${not empty customerEdit.id}">
                                    <button type="button" class="btn btn-primary" id="btnAddOrUpdateCustomer">
                                        Cập nhật khách hàng
                                    </button>
                                    <button type="button" class="btn btn-default" id="btnCancel">Hủy thao tác</button>
                                </c:if>

                                <c:if test="${empty customerEdit.id}">
                                    <button type="button" class="btn btn-primary" id="btnAddOrUpdateCustomer">
                                        Thêm khách hàng mới
                                    </button>
                                    <button type="button" class="btn btn-default" id="btnCancel">Hủy thao tác</button>
                                </c:if>
                            </div>
                        </div>
                    </div>
                </form:form>
            </div>


            <c:forEach var="item" items="${transactionType}">
                <div class="col-xs-12">
                    <h3 class="header smaller lighter blue">${item.value}</h3>

                    <button class="btn btn-primary"
                            onclick="transactionType('${item.key}', ${customerEdit.id})">
                        <i class="fa fa-paper-plane"></i> Add
                    </button>

                    <!-- ✅ DisplayTag lo phần bảng luôn -->
                    <display:table name="${transactionMap[item.key]}" id="tran"
                                   class="table table-striped table-bordered table-hover"
                                   requestURI="">
                        <display:column headerClass="text-left" property="createdDate" title="Ngày tạo"
                                        format="{0,date,yyyy-MM-dd HH:mm:ss}"/>
                        <display:column headerClass="text-left" property="createdBy" title="Người tạo"/>
                        <display:column headerClass="text-left" property="modifiedDate" title="Ngày sửa"
                                        format="{0,date,yyyy-MM-dd HH:mm:ss}"/>
                        <display:column headerClass="text-left" property="modifiedBy" title="Người sửa"/>
                        <display:column headerClass="text-left" property="note" title="Chi tiết giao dịch"/>
                        <display:column title="Thao tác">
                            <div class="btn-group">
                                <!-- Nút sửa -->
                                <button class="btn btn-info btn-sm" title="Sửa" onclick="edit(${tran.id})">
                                    <i class="fa fa-pencil"></i>
                                </button>

                                <!-- Nút xóa -->
                                <button class="btn btn-danger btn-sm" title="Xóa"
                                        onclick="deleteTransaction(${tran.id})">
                                    <i class="fa fa-trash"></i>
                                </button>
                            </div>
                        </display:column>

                    </display:table>
                </div>
            </c:forEach>


        </div><!-- /.page-content -->
    </div>
</div><!-- /.main-content -->
<!-- Modal Nhập giao dịch -->
<div id="transactionModal" class="modal fade" tabindex="-1" role="dialog">
    <div class="modal-dialog" role="document">
        <div class="modal-content">
            <div class="modal-header">
                <h4 class="modal-title" id="transactionModalTitle">Nhập giao dịch</h4>
            </div>
            <div class="modal-body">
                <form id="transactionForm">
                    <div class="form-group">
                        <label>Chi tiết giao dịch</label>
                        <textarea id="transactionNote" name="note" class="form-control" rows="3"></textarea>
                    </div>
                    <input type="hidden" id="transactionId">
                    <input type="hidden" id="transactionCode">
                    <input type="hidden" id="transactionCustomerId">
                </form>
            </div>
            <div class="modal-footer">
                    <button type="button" class="btn btn-primary" id="btnSaveTransaction">Lưu giao dịch</button>
                    <button type="button" class="btn btn-default" data-dismiss="modal">Đóng</button>
            </div>
        </div>
    </div>
</div>


<script>
    $('#btnAddOrUpdateCustomer').click(function () {
        var data = {};
        var formData = $('#listForm').serializeArray();

        $.each(formData, function (i, v) {
            data[v.name] = v.value;
        });
        // Gọi API một lần
        $.ajax({
            type: "POST",
            url: "/api/customer",
            data: JSON.stringify(data),
            contentType: "application/json",
            dataType: "json",
            success: function (respond) {
                if (respond.id == '${customerEdit.id}') {
                    alert("Cập nhật khách hàng thành công!");
                } else {
                    alert("Thêm khách hàng thành công!");
                }
                window.location.href = "/admin/customer-list"; // chuyển về danh sách
            },
            error: function (xhr) {
                alert(xhr.responseText); // Hiển thị thông báo lỗi từ backend
            }
        });
    });

    function transactionType(code, customerId) {
        $('#transactionCode').val(code);
        $('#transactionCustomerId').val(customerId);
        $('#transactionModal').modal();
    }

    function edit(data) {
        // Gán id vào hidden
        $('#transactionId').val(data);
        $('#transactionModal').modal();
    }

    $('#btnSaveTransaction').click(function (e) {
        e.preventDefault();

        var data = {};
        var id = $('#transactionId').val();
        var code = $('#transactionCode').val();
        var customerId = $('#transactionCustomerId').val();
        var note = $('#transactionNote').val();

        if (id) {
            // Nếu có id ⇒ sửa
            data["id"] = id;
        } else {
            // Nếu thêm mới ⇒ cần code và customerId
            if (!code || !customerId) {
                alert("Thiếu mã giao dịch hoặc khách hàng!");
                return;
            }
            data["code"] = code;
            data["customerId"] = customerId;
        }

        // note là bắt buộc
        data["note"] = note;

        $.ajax({
            type: "POST", // luôn POST, backend tự xử lý thêm/sửa
            url: "/api/transaction",
            data: JSON.stringify(data),
            contentType: "application/json",
            dataType: "json",
            success: function (respond) {
                alert("Lưu giao dịch thành công!");
                $('#transactionModal').modal('hide');
                location.reload();
            },
            error: function (respond) {
                console.log("❌ Lỗi khi lưu giao dịch");
                console.log(respond);
                alert("Có lỗi khi lưu giao dịch!");
            }
        });
    });
    function deleteTransaction(data){
        var id= [data];
        $.ajax({
            type: "DELETE",
            url: "/api/transaction",
            data: JSON.stringify(id),
            contentType: "application/json",
            dataType: "json",
            success: function (respond) {
                alert("Xóa thành công");
                location.reload();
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