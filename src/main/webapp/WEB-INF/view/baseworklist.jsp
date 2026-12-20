<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="model.*,java.util.*"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
	List<BaseWorkInfo> list=(List<BaseWorkInfo>)request.getAttribute("list");
	BaseWorkInfo baseworkinfo = (BaseWorkInfo)request.getAttribute("baseworkinfo");
	
	String flag=baseworkinfo == null ? "":String.valueOf(baseworkinfo.getFlag());
	String status=baseworkinfo == null ? "":String.valueOf(baseworkinfo.getStatus());
	String arrangementnumber=baseworkinfo == null ? "":String.valueOf(baseworkinfo.getArrangementnumber());
	String workperformancedate=baseworkinfo == null ? "":baseworkinfo.getWorkperformancedate();
	String id=baseworkinfo==null ? "":String.valueOf(baseworkinfo.getId());
	String err=(String)request.getAttribute("err");
	String msg=(String)request.getAttribute("msg");
	
	// セッションスコープからユーザー情報を取得
	User loginUser = (User) session.getAttribute("loginUser");
    // 検索キーワードを取得
    String searchKeyword = request.getParameter("searchKeyword");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">

<!-- Bootstrap Icons（アイコンフォント）をCDNから読み込み -->
<!-- Bootstrap 4.0.0-beta のCSSをCDNから読み込み -->
<!-- アプリケーション固有のスタイルシート を読み込み（JSPのコンテキストパスを使用） -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
<link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0-beta/css/bootstrap.min.css" integrity="sha384-/Y6pD6FV/Vv2HJnA6t+vslU6fwYXjCFtcEpHbNJ0lyAFsXTsjBbfaDjzALeQsN6M" crossorigin="anonymous">
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/CommonBase.css">

<title>IntegratedEdition_DailyMoldingWork</title>
</head>
<body>

<div class="container-fluid" style="margin-top: 40px;">

<% if(err !=null){%>
<div class="alert alert-danger d-flex align-items-start" role="alert">
  <i class="bi bi-info-circle-fill custom-alert-icon"></i>　　
  <div class="custom-alert-text">
  <%=err %>
  </div>
</div>
<% } %>
<% if(msg != null) { %>
<div class="alert alert-success d-flex align-items-start" role="alert">
  <i class="bi bi-info-circle-fill custom-alert-icon"></i>　　
  <div class="custom-alert-text">
  <%=msg %>
  </div>
</div>
<% } %>

<div class="container-fluid" style="margin-top: 40px;">

<form action="<%= request.getContextPath() %>/BaseWorkList" method="post" >

<header>
	<ul> 
	    <!-- loginUser分岐処理 -->
    	<% if(loginUser != null) {%>
    	<li><a href="<%= request.getContextPath() %>/BacklogList">注文残ﾘｽﾄ</a></li>
    	<li class="contact"><c:out value="${loginUser.name}"/>:ログイン中</li>
    	<% } else { %>
    	<li class="contact"><c:out value="localuser"/>:ログイン中</li>
    	<% } %>
	</ul>
</header>

<form action="<%= request.getContextPath() %>/BaseWorkList" method="GET" class="mt-4 form-inline custom-margin">
  <input type="hidden" name="action" value="searchKeyword">
  <div class="form-row align-items-center">
    <div class="form-group mr-3">
      <input type="text" id="searchInput" name="searchKeyword" class="form-control" style="width: 600px; margin-top: 10px;" placeholder="検索キーワードを入力してください">
    </div>
    <div class="form-group mx-sm-3">
      <button type="submit" class="btn btn-primary" style="margin-top: 10px;">検索</button>
    </div>
  </div>
</form>

<%-- テーブル --%>
<% if (list != null && !list.isEmpty()) { %>
    <form method="post" action="<%= request.getContextPath() %>/BaseWorkList">
    
    	<button type="submit" name="action" value="baseworkform" class="btn btn-primary" style="margin-right: 10px;">
            新規作成
        </button>
        	
        <button type="submit" name="action" value="deleteSelected" class="btn btn-danger" style="margin-right: 10px;" onclick="return confirm('選択した項目を削除してよろしいですか？');">
            選択項目 削除
        </button>
        	
        <% if(loginUser != null) {%>
        	<button type="submit" name="action" value="downloadSelected" class="btn btn-success" style="margin-right: 10px;" onclick="return confirmAndDisableSelected();">
        		選択項目 CSV
        	</button>

    	<% } %>
    	
        <table class="table table-striped mt-4">
            <thead>
                <tr>
                    <th><input type="checkbox" id="selectAll" onclick="toggleSelectAll(this)"> 全選択</th>
                    <th>状態</th>
                    <th>作業実績日</th>
                    <th>手配番号</th>
                    <th>日勤夜勤区分</th>
                    <th>備考</th>
                    
                    <% if(loginUser != null) {%>                   	
                    	<th>--------------操作項目-------------</th>
                    <% } else {%>
                    	<th>----------操作項目---------</th>
                    <% } %>
                    
                </tr>
            </thead>
            <tbody>
                <% for (BaseWorkInfo b : list) { %>
                <tr>
                    <td><input type="checkbox" name="selectedIds" value="<%= b.getId() %>"></td>
                    <td style="display: none;">
                    	<input type="hidden" name="flag_<%= b.getId() %>" value="<%= b.getFlag() %>">
                    	</td>
                    <td style="color: <%= "完了".equals(b.getStatus()) ? "green" : "red" %>; font-weight: bold;">
                    	<%= b.getStatus() %>
                    </td>
                    <td><%= b.getWorkperformancedate() %></td>
                    <td><%= b.getArrangementnumber() %></td>
                    <td><%= b.getWorkinghours() %></td>
                    <td><%= b.getRemarks() %></td>
                    <td>
                        <% if(b.getFlag() == 1) { %>
                            <a href="<%= request.getContextPath() %>/BaseWorkForm?action=update&id=<%=String.valueOf(b.getId()) %>" class="btn btn-primary">表題</a>
                            <a href="<%= request.getContextPath() %>/HourlyWorkForm?action=update&id=<%=String.valueOf(b.getId()) %>" class="btn btn-primary">実績</a>
                        <% } else if(b.getFlag() == 2) { %>
                            <a href="<%= request.getContextPath() %>/BaseWorkForm2?action=update&id=<%=String.valueOf(b.getId()) %>" class="btn btn-primary">表題</a>
                            <a href="<%= request.getContextPath() %>/HourlyWorkForm2?action=update&id=<%=String.valueOf(b.getId()) %>" class="btn btn-primary">実績</a>
                        <% } %>
                        
                        <% if (b.getFlag() == 1 || b.getFlag() == 2) { %>
                            <a href="<%= request.getContextPath() %>/ResultForm?action=<%= b.getFlag() == 1 ? "result" : "result2" %>&id=<%= b.getId() %>" 
                            	id="resultBtn_<%= b.getId() %>" class="btn btn-primary" '<%= b.getId() %>');">
                            	結果
                            </a>
                        <% } %>
                        
                        <% if(loginUser != null) {%>
                        	<% if (b.getFlag() == 1 || b.getFlag() == 2) { %>
                            	<a href="<%= request.getContextPath() %>/BaseWorkList?action=<%= b.getFlag() == 1 ? "download" : "download2" %>&id=<%= b.getId() %>" 
                            		id="downloadBtn_<%= b.getId() %>" class="btn btn-success" data-status="<%= b.getStatus() %>" onclick="return confirmDownload('ダウンロードしてよろしいですか？', '<%= b.getId() %>');">
                            		CSV
                            	</a>
                            <% } %>
                        <% } %>
                    </td>
                </tr>
                <% } %>
            </tbody>
        </table>
    </form>
<% } %>

<footer class="mt-5">
    <ul class="d-flex justify-content-between align-items-center">
        <li><a href="<%= request.getContextPath() %>/Logout">Logout</a></li>
        <div>
            <form action="<%= request.getContextPath() %>/InventoryLogList" method="POST" enctype="multipart/form-data" class="form-inline">
            	<% if(loginUser != null) {%>
            		<button type="submit" class="btn btn-danger mr-2" name="action" value="downloadSelected" 
            			style="margin-right: 5px; margin-bottom: 5px; padding-top: 1px; padding-bottom: 1px;" 
            			onclick="return confirm('選択した項目をﾀﾞｳﾝﾛｰﾄﾞしてよろしいですか？');">
            			ﾀﾞｳﾝﾛｰﾄﾞ
            		</button>
            	<% } %>
            </form>
        </div>
    </ul>
</footer>
</form>
</tr>


<script>
const forms=document.getElementsByClassName("form-control");
const alerts=document.getElementsByClassName("alert");
for(let i=0;i<forms.length;i++){
	forms[i].addEventListener("focus",()=>{
		for(let j=0;j<alerts.length;j++){
			alerts[j].style.display="none";
		}
	});
}

<!-- ダウンロードを確認する関数  -->
function confirmDownload(message, id) {
    // 確認ダイアログを表示し、結果を取得する
    var confirmed = confirm(message);
    // ダウンロードがキャンセルされた場合はfalseを返す
    if (!confirmed) {
        return false;
    }
    // ボタンを非アクティブにする
    var downloadBtn = document.getElementById('downloadBtn_' + id);
    if (downloadBtn) {
        downloadBtn.classList.add('disabled');
        downloadBtn.classList.remove('btn-success');
        downloadBtn.classList.add('btn-dark');
        downloadBtn.style.backgroundColor = 'black';
    }
    // ボタンの状態をセッションストレージに記録する
    sessionStorage.setItem('downloadBtnDisabled_' + id, 'true');
    return true;
}

<!-- ページロード時にボタンの状態を復元する  -->
window.onload = function() {
    <% for(BaseWorkInfo b : list) { %>
        var isDisabled_<%= b.getId() %> = sessionStorage.getItem('downloadBtnDisabled_<%= b.getId() %>');
        if (isDisabled_<%= b.getId() %> === 'true') {
            var downloadBtn_<%= b.getId() %> = document.getElementById('downloadBtn_<%= b.getId() %>');
            if (downloadBtn_<%= b.getId() %>) {
                downloadBtn_<%= b.getId() %>.classList.add('disabled');
                downloadBtn_<%= b.getId() %>.classList.remove('btn-success');
                downloadBtn_<%= b.getId() %>.classList.add('btn-dark');
                downloadBtn_<%= b.getId() %>.style.backgroundColor = 'black';
            }
        }
    <% } %>
};

<!-- チェックボックスの全選択/全解除用  -->
function toggleSelectAll(source) {
    const checkboxes = document.getElementsByName('selectedIds');
    for (let i = 0; i < checkboxes.length; i++) {
      checkboxes[i].checked = source.checked;
    }
  }

<!-- 状態によるダウンロード可否機能関数  -->
document.addEventListener("DOMContentLoaded", function() {
    const buttons = document.querySelectorAll("a[id^='downloadBtn_']");

    buttons.forEach(function(button) {
        const status = button.getAttribute("data-status");

        if (status !== "完了") {
            // クラスで見た目変更（Bootstrap）
            button.classList.remove("btn-success");
            button.classList.add("btn-dark", "disabled");
            button.style.backgroundColor = "black";

            // 実行不能にするためにhrefを無効化
            button.removeAttribute("href");
            button.removeAttribute("onclick");
            button.style.pointerEvents = "none"; // マウスイベントも禁止
            button.style.opacity = "0.5"; // 見た目をさらに無効っぽく
        }
    });
});

<!-- チェックが1つもない場合に警告を表示する関数  -->
function validateSelection() {
  const checkboxes = document.querySelectorAll('input[name="selectedIds"]:checked');
  if (checkboxes.length === 0) {
    alert('少なくとも1つの項目を選択してください。');
    return false;  // フォーム送信を中止
  }
  return true;  // フォーム送信を実行
}

<!-- チェックボックスのダウンロードを確認する関数  -->
function confirmAndDisableSelected() {
    // 確認ダイアログを表示
    var confirmed = confirm('選択した項目をダウンロードしてよろしいですか？');
    
    // ユーザーがキャンセルした場合は処理を終了
    if (!confirmed) {
        return false;
    }
    
    // チェックされたチェックボックスを取得
    var selectedCheckboxes = document.querySelectorAll('input[name="selectedIds"]:checked');
    
    selectedCheckboxes.forEach(function(checkbox) {
        // チェックボックスの値（id）を取得し、それに対応するボタンを無効化
        var id = checkbox.value;
        var downloadBtn = document.getElementById('downloadBtn_' + id);
        
        if (downloadBtn) {
            // ボタンを無効化し、スタイルを変更
            downloadBtn.classList.add('disabled');
            downloadBtn.classList.remove('btn-success');
            downloadBtn.classList.add('btn-dark');
            downloadBtn.style.backgroundColor = 'black';
            
            // 状態をセッションストレージに記録
            sessionStorage.setItem('downloadBtnDisabled_' + id, 'true');
        }
    });
    
    return true; // ダウンロード処理を続行
}

<!-- ページロード時にボタンの状態を復元する  -->
window.onload = function() {
    // すべての商品IDに対応するボタンの状態を確認して復元
    var allProducts = document.querySelectorAll('input[name="selectedIds"]');
    allProducts.forEach(function(product) {
        var id = product.value;
        var isDisabled = sessionStorage.getItem('downloadBtnDisabled_' + id);
        if (isDisabled === 'true') {
            var downloadBtn = document.getElementById('downloadBtn_' + id);
            if (downloadBtn) {
                downloadBtn.classList.add('disabled');
                downloadBtn.classList.remove('btn-success');
                downloadBtn.classList.add('btn-dark');
                downloadBtn.style.backgroundColor = 'black';
            }
        }
    });
};

</script>
</body>