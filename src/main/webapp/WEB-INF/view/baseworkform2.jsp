<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="model.*,java.util.*"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
	List<BaseWorkInfo> list=(List<BaseWorkInfo>)request.getAttribute("list");
	BaseWorkInfo baseworkinfo=(BaseWorkInfo)request.getAttribute("baseworkinfo");
    
	String id = baseworkinfo == null ? "" : String.valueOf(baseworkinfo.getId());
	String flag = baseworkinfo == null ? "" : String.valueOf(baseworkinfo.getFlag());
	String status = baseworkinfo == null ? "" : String.valueOf(baseworkinfo.getStatus());
	String partname = baseworkinfo == null ? "" : baseworkinfo.getPartname();
	String workperformancedate = baseworkinfo == null ? "" : baseworkinfo.getWorkperformancedate();
	String workmannumber = baseworkinfo == null ? "" : String.valueOf(baseworkinfo.getWorkmannumber());
	String workinghours = baseworkinfo == null ? "" : baseworkinfo.getWorkinghours();
	String machinecode = baseworkinfo == null ? "" : baseworkinfo.getMachinecode();
	String materialgrade = baseworkinfo == null ? "" : baseworkinfo.getMaterialgrade();
	String materiallot = baseworkinfo == null ? "" : baseworkinfo.getMateriallot();
	String crushingmaterial = baseworkinfo == null ? "" : baseworkinfo.getCrushingmaterial();
	String numberofstartingshots = baseworkinfo == null ? "" : String.valueOf(baseworkinfo.getNumberofstartingshots());
	String numberofcompletedshots = baseworkinfo == null ? "" : String.valueOf(baseworkinfo.getNumberofcompletedshots());
	String differenceinnumberofshots = baseworkinfo == null ? "" : String.valueOf(baseworkinfo.getDifferenceinnumberofshots());
	String remarks = baseworkinfo == null ? "" : baseworkinfo.getRemarks();
	String arrangementnumber = baseworkinfo == null ? "" : String.valueOf(baseworkinfo.getArrangementnumber());
	String partnumber = baseworkinfo == null ? "" : baseworkinfo.getPartnumber();
	String arrangementnumber_R = baseworkinfo == null ? "" : String.valueOf(baseworkinfo.getArrangementnumber_R());
	String partnumber_R = baseworkinfo == null ? "" : baseworkinfo.getPartnumber_R();
	
	String err=(String)request.getAttribute("err");
	String msg=(String)request.getAttribute("msg");
	// セッションスコープからユーザー情報を取得
	User loginUser = (User) session.getAttribute("loginUser");
    // 検索キーワードを取得
    String searchKeyword = request.getParameter("searchKeyword");
%>

<!DOCTYPE html>
<html lang="ja">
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

<div class="container-fluid" style="margin-top:20px;">

<form id="Form" action="<%= request.getContextPath() %>/BaseWorkForm2" method="post" >

<header>
	<ul> 
	    <!-- loginUser分岐処理 -->
    	<li><a href="<%= request.getContextPath() %>/BaseWorkForm">新規入力ﾌｫｰﾑ </a></li>
    	<li><a href="<%= request.getContextPath() %>/BaseWorkForm2">新規入力ﾌｫｰﾑ L/R</a></li>
    	
    	<% if(loginUser != null) {%>
    	<li class="contact"><c:out value="${loginUser.name}"/>:ﾛｸﾞｲﾝ中</li>
    	<button type="button" class="btn btn-primary custom-btn" style="margin-left: 5px; margin-bottom: 5px; padding-top: 1px; padding-bottom: 1px;" id="toggle-language-btn" onclick="toggleLanguage()">Dịch văn bản</button>

    	<% } else { %>
    	<li class="contact"><c:out value="localuser"/>:ﾛｸﾞｲﾝ中</li>
    	<button type="button" class="btn btn-primary custom-btn" style="margin-left: 5px; margin-bottom: 5px; padding-top: 1px; padding-bottom: 1px;" id="toggle-language-btn" onclick="toggleLanguage()">Dịch văn bản</button>
    	<% } %>
	</ul>
</header>

 <!-- <label for="flag"><b>フラグ:　</b></label> -->
<input type="hidden" class="form-control" id="flag" name="flag" value="2"required>
 <!-- <label for="status"><b>状態:　</b></label> -->
<input type="hidden" class="form-control" id="status" name="status" value="未完了"required>


<div class="form-row">
  <div class="form-group col-sm-6">
    <label for="workperformancedate" class="required-label" id="workperformancedate_label"><b>作業実績日:</b></label>
    <input type="date" class="form-control" id="workperformancedate" name="workperformancedate" value="<%=workperformancedate%>"required>
 </div>
 <div class="form-group col-sm-6">
    <label for="workmannumber" class="required-label" id="workmannumber_label"><b>作業担当者:</b></label>
    <input type="number" class="form-control" id="workmannumber" name="workmannumber" value="<%=workmannumber%>" placeholder="作業担当者番号を入力してください" required>
  </div>
</div>

<div class="form-row">
	<div class="form-group col-sm-6">
    	<label for="arrangementnumber" class="required-label" id="arrangementnumber_label"><b>手配番号　:</b></label>
    	
    	<input 
      		type="number" class="form-control" id="arrangementnumber" 
      		name="arrangementnumber" placeholder="LH(LWR):手配番号を入力してください" required>
      	<input 
      		type="number" class="form-control" id="arrangementnumber_R" 
      		name="arrangementnumber_R" placeholder="RH(UPR):手配番号を入力してください" required>
      	<% if(loginUser != null) {%> ✅ 更新の際は、LH(LWR) RH(UPR)の手配番号を一度削除して再入力して下さい。 <% } %>
      </div>
</div>

<div class="form-row">
  <div class="form-group col-sm-6">
    <label for="partnumber" class="required-label" id="partnumber_label"><b>品番　　　:</b></label>
    <input 
      type="text" class="form-control" id="partnumber" name="partnumber" placeholder="LH(LWR):手配番号入力後、手配番号と合致する品番が表示されます" required readonly >
     <div id="partnumber_errmessage" style="color: red; display: none;">LH(LWR):手配番号と合致する品番がありません</div>
    <input 
      type="text" class="form-control" id="partnumber_R" name="partnumber_R" placeholder="RH(UPR):手配番号入力後、手配番号と合致する品番が表示されます" required readonly >
     <div id="partnumber_R_errmessage" style="color: red; display: none;">RH(UPR):手配番号と合致する品番がありません</div>
     <% if(loginUser != null) {%> ✅ 手配番号を再入力した際、LH(LWR) RH(UPR)の品番が更新されたか確認して下さい。 <% } %>
  </div>

  <div class="form-group col-sm-6">
    <label for="partname" class="required-label" id="partname_label"><b>品名　　　:</b></label>
    <input 
      type="text" class="form-control" id="partname" name="partname" placeholder="LH(LWR):手配番号入力後、手配番号と合致する品名が表示されます"  required disabled >
     <div id="partname_errmessage" style="color: red; display: none;">LH(LWR):手配番号と合致する品名がありません</div>
     <input 
      type="text" class="form-control" id="partname_R" name="partname_R" placeholder="RH(UPR):手配番号入力後、手配番号と合致する品名が表示されます"  required disabled >
     <div id="partname_R_errmessage" style="color: red; display: none;">RH(UPR):手配番号と合致する品名がありません</div>
     <% if(loginUser != null) {%> ✅ 手配番号を再入力した際、品名 が更新されたか確認して下さい。 <% } %>
  </div>
</div>

<div class="form-row">
  <div class="form-group col-sm-6">
 	<label for="machinecode" class="required-label" id="machinecode_label"><b>機械ｺｰﾄﾞ　:</b></label>
 		<select id="machinecode" class="form-control" name="machinecode" value="<%=machinecode%>" required>
 		<option  id="machinecode_comment" value=''>機械ｺｰﾄﾞを選択してください</option>
        <option value="RD1">RD1</option>	
        <option value="RD2">RD2</option>	
        <option value="RD3">RD3</option>	
        <option value="RD8">RD8</option>	
        <option value="RD9">RD9</option>	
        <option value="RR2">RR2</option>	
        <option value="RR3">RR3</option>	
        <option value="RR5">RR5</option>	
        <option value="RR6">RR6</option>	
        <option value="RR7">RR7</option>	
        <option value="RR8">RR8</option>	
        <option value="RR9">RR9</option>	
        <option value="RR10">RR10</option>
        <option value="R-11">R-11</option>	
        <option value="R-12">R-12</option>	
        <option value="R-13">R-13</option>
    </select>
 </div>
</div>

<div class="form-group">
	<p class="required-label" id="workinghours_label"><b>昼夜勤区分:</b></p>
	<div class="radio-inline">
		<input type="radio" name="workinghours" id="radio1a" value="日勤" required>
        <label for="radio1a" id="radio1a_label">昼勤</label>
        <input type="radio" name="workinghours" id="radio1b" value="夜勤" required>
        <label for="radio1b" id="radio1b_label">夜勤</label>
    </div>
</div>

<div class="form-row">
  <div class="form-group col-sm-6">
    <label for="materialgrade" class="required-label" id="materialgrade_label"><b>材料ｸﾞﾚｰﾄﾞ:</b></label>
    <input type="text" class="form-control" id="materialgrade" name="materialgrade" value="<%=materialgrade%>" placeholder="材料ｸﾞﾚｰﾄﾞを入力してください" required>
 </div>
 <div class="form-group col-sm-6">
    <label for="materiallot" class="required-label" id="materiallot_label"><b>材料ﾛｯﾄ　:</b></label>
    <input type="text" class="form-control" id="materiallot" name="materiallot" value="<%=materiallot%>" placeholder="材料ﾛｯﾄを入力してください" required>
  </div>
</div>

<div class="form-group">
	<p class="required-label" id="crushingmaterial_label"><b>粉砕材　　:</b></p>
	<div class="radio-inline">
		<input type="radio" name="crushingmaterial" id="radio1c" value="未使用" required>
        <label for="radio1c" id="radio1c_label">未使用</label>
        <input type="radio" name="crushingmaterial" id="radio1d" value="使用" required>
        <label for="radio1d" id="radio1d_label">使用</label>
    </div>
</div>

<div class="form-row">
  <div class="form-group col-sm-6">
    <label for="numberofstartingshots" class="" id="numberofstartingshots_label"><b>開始ｼｮｯﾄ数:</b></label>
    <input type="number" min="0" oninput="validateInput(this)" class="form-control" id="numberofstartingshots" name="numberofstartingshots" value="<%=numberofstartingshots%>" placeholder="開始ｼｮｯﾄ数を入力してください">
 </div>
 <div class="form-group col-sm-6">
    <label for="numberofcompletedshots" class="" id="numberofcompletedshots_label"><b>終了ｼｮｯﾄ数:</b></label>
    <input type="number" min="0" oninput="validateInput(this)" class="form-control" id="numberofcompletedshots" name="numberofcompletedshots" value="<%=numberofcompletedshots%>" placeholder="終了ｼｮｯﾄ数を入力してください">
  </div>
</div>

<div class="form-row">
  <div class="form-group col-sm-6">
    <label for="differenceinnumberofshots" class="" id="differenceinnumberofshots_label"><b>ｼｮｯﾄ数差　:</b></label>
    <input type="number" min="0" oninput="validateInput(this)" class="form-control" id="differenceinnumberofshots" name="differenceinnumberofshots" value="<%=differenceinnumberofshots%>" placeholder="ｼｮｯﾄ数差が自動計算されます"  readonly>
 </div>
</div>

<div class="form-group">
  <label for="remarks" id="remarks_label"><b>備考　　　:</b></label>
  <input type="text" class="form-control" id="remarks" name="remarks" value="<%=remarks%>">
</div>

<%if(!id.isEmpty()) {%>
<input type="hidden" name="id" value="<%=id %>">
<%} %>

<button type="submit" class="btn btn-primary custom-btn" id="registration" onclick="submitForm(event)"><%=id.isEmpty()?"登録":"更新" %></button>
 
<footer class="mt-5">
    <ul class="d-flex justify-content-between align-items-center">
        <li><a href="<%= request.getContextPath() %>/BaseWorkList">戻る</a></li>
    </ul>
	
</footer>
 
</form>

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

<!-- 入力数値の制限 -->
function validateInput(input) {
    if (parseInt(input.value) <= 0 || isNaN(input.value)) {
        input.value = 0;
    }
}

<!-- 入力数値(浮動小数点)の制限 -->
function validateInput_floatingpoint(input) {
    const value = parseFloat(input.value);
    if (isNaN(value) || value <= 0.0) {
        input.value = 0.0;
    }
}

<!-- 手配番号の入力文字数制限 -->
document.getElementById('arrangementnumber').addEventListener('input', function() {
    var input = this.value;
    var maxLength = 6;
    if (input.length > maxLength) {
        this.value = input.slice(0, maxLength); // 6文字以上の部分を削除
        alert('入力できる最大文字数は6文字です。'); // アラートを表示
    }
});

<!-- 作業担当者の入力文字数制限 -->
document.getElementById('workmannumber').addEventListener('input', function() {
    var input = this.value;
    var maxLength = 3;
    if (input.length > maxLength) {
        this.value = input.slice(0, maxLength); // 3文字以上の部分を削除
        alert('入力できる最大文字数は3文字です。'); // アラートを表示
    }
});


<!-- 品番:初期値に基づいて分岐 -->
document.addEventListener('DOMContentLoaded', function () {
	var partnumberValue = '<%=partnumber%>';
    var selectElement = document.getElementsByName('partnumber')[0]; 

    // 初期値が空の場合は何も選択しない
    if (!partnumberValue) {
        selectElement.value = '';
    } else {
        // 初期値が存在する場合は対応するオプションを選択
        selectElement.value = partnumberValue;
    }
});

<!-- 品名:初期値に基づいて分岐 -->
document.addEventListener('DOMContentLoaded', function () {
	var partnameValue = '<%=partname%>';
    var selectElement = document.getElementsByName('partname')[0]; 

    // 初期値が空の場合は何も選択しない
    if (!partnameValue) {
        selectElement.value = '';
    } else {
        // 初期値が存在する場合は対応するオプションを選択
        selectElement.value = partnameValue;
    }
});

<!-- 手配番号と品番チェックの紐付け表示処理 -->
document.getElementById("arrangementnumber").addEventListener("change", function() {
  
  const arrangementnumber = this.value.trim();
  const partnumberInput = document.getElementById("partnumber");
  const partnumberErrMessage = document.getElementById("partnumber_errmessage");
  const partnameInput = document.getElementById("partname");
  const partnameErrMessage = document.getElementById("partname_errmessage");
  
  console.log("Selected arrangementnumber:", arrangementnumber);

  partnumberInput.value = "LH(LWR):手配番号入力後、手配番号と合致する品番が表示されます"; // 初期化
  partnumberInput.disabled = true; // デフォルトで無効
  partnumberErrMessage.style.display = "none";   // エラーメッセージ非表示

  partnameInput.value = "LH(LWR):手配番号入力後、手配番号と合致する品名が表示されます"; // 初期化
  partnameInput.disabled = true; // デフォルトで無効
  partnameErrMessage.style.display = "none";   // エラーメッセージ非表示
  
  if (arrangementnumber) {
      fetch('BaseWorkForm2', {
          method: 'POST',
          headers: { 'Content-Type': 'application/x-www-form-urlencoded; charset=UTF-8' },
          body: new URLSearchParams({ 'arrangementnumber': arrangementnumber })
      })
      .then(response => {
          if (!response.ok) throw new Error('Network response was not ok');
          return response.json();
      })
      .then(data => {
          console.log("Parsed response data:", data[0].partnumber);
          
          if (Array.isArray(data) && data.length > 0) {
          	partnumberInput.value = data[0].partnumber; // ✅ 最初のデータを partnumber に格納
          	partnumberErrMessage.style.display = "none"; // エラー非表示
          	
          	partnameInput.value = data[0].partname; // ✅ 最初のデータを partname に格納
          	partnameErrMessage.style.display = "none"; // エラー非表示
              
          } else {
          	partnumberInput.value = "";
          	partnumberErrMessage.style.display = "block"; // エラー表示
          	
          	partnameInput.value = "";
          	partnameErrMessage.style.display = "block"; // エラー表示
              
          }
      })
      .catch(error => {
          console.error('エラー:', error);
          partnumberInput.value = "";
          partnumberInput.disabled = true; // エラー時も無効化
          partnumberErrMessage.style.display = "block";

          partnameInput.value = "";
          partnameInput.disabled = true; // エラー時も無効化
          partnameErrMessage.style.display = "block";
      });
  }
});

<!-- 手配番号と品番チェックの紐付け表示処理_R -->
document.getElementById("arrangementnumber_R").addEventListener("change", function() {
  
  const arrangementnumber_R = this.value.trim();
  const partnumber_RInput = document.getElementById("partnumber_R");
  const partnumber_RErrMessage = document.getElementById("partnumber_R_errmessage");
  const partname_RInput = document.getElementById("partname_R");
  const partname_RErrMessage = document.getElementById("partname_R_errmessage");
  
  console.log("Selected arrangementnumber_R:", arrangementnumber_R);

  partnumber_RInput.value = "RH(UPR):手配番号入力後、手配番号と合致する品番が表示されます"; // 初期化
  partnumber_RInput.disabled = true; // デフォルトで無効
  partnumber_RErrMessage.style.display = "none";   // エラーメッセージ非表示

  partname_RInput.value = "RH(UPR):手配番号入力後、手配番号と合致する品名が表示されます"; // 初期化
  partname_RInput.disabled = true; // デフォルトで無効
  partname_RErrMessage.style.display = "none";   // エラーメッセージ非表示
  
  if (arrangementnumber_R) {
      fetch('BaseWorkForm2', {
          method: 'POST',
          headers: { 'Content-Type': 'application/x-www-form-urlencoded; charset=UTF-8' },
          body: new URLSearchParams({ 'arrangementnumber_R': arrangementnumber_R })
      })
      .then(response => {
          if (!response.ok) throw new Error('Network response was not ok');
          return response.json();
      })
      .then(data => {
          console.log("Parsed response data:", data[0].partnumber_R);
          
          if (Array.isArray(data) && data.length > 0) {
          	partnumber_RInput.value = data[0].partnumber_R; // ✅ 最初のデータを partnumber_R に格納
          	partnumber_RErrMessage.style.display = "none"; // エラー非表示
          	
          	partname_RInput.value = data[0].partname_R; // ✅ 最初のデータを partname_R に格納
          	partname_RErrMessage.style.display = "none"; // エラー非表示
              
          } else {
          	partnumber_RInput.value = "";
          	partnumber_RErrMessage.style.display = "block"; // エラー表示
          	
          	partname_RInput.value = "";
          	partname_RErrMessage.style.display = "block"; // エラー表示
              
          }
      })
      .catch(error => {
          console.error('エラー:', error);
          partnumber_RInput.value = "";
          partnumber_RInput.disabled = true; // エラー時も無効化
          partnumber_RErrMessage.style.display = "block";

          partname_RInput.value = "";
          partname_RInput.disabled = true; // エラー時も無効化
          partname_RErrMessage.style.display = "block";
      });
  }
});

<!-- 機械コード:初期値に基づいて分岐 -->
document.addEventListener('DOMContentLoaded', function () {
	var machinecodeValue = '<%=machinecode%>';
    var selectElement = document.getElementsByName('machinecode')[0]; 

    // 初期値が空の場合は何も選択しない
    if (!machinecodeValue) {
        selectElement.value = '';
    } else {
        // 初期値が存在する場合は対応するオプションを選択
        selectElement.value = machinecodeValue;
    }
});

<!-- 日勤夜勤区分:初期値に基づいて分岐 -->
var workinghoursValue = '<%=workinghours%>';

if (!workinghoursValue) {
	document.getElementById('radio1a').checked = false;
    document.getElementById('radio1b').checked = false;
} else if(workinghoursValue === '日勤') {
    document.getElementById('radio1a').checked = true;
} else if(workinghoursValue === '夜勤'){
	document.getElementById('radio1b').checked = true;
}

<!-- 粉砕材:初期値に基づいて分岐 -->
var crushingmaterialValue = '<%=crushingmaterial%>';

if (!crushingmaterialValue) {
	document.getElementById('radio1c').checked = false;
    document.getElementById('radio1d').checked = false;
} else if(crushingmaterialValue === '未使用') {
    document.getElementById('radio1c').checked = true;
} else if(crushingmaterialValue === '使用'){
	document.getElementById('radio1d').checked = true;
}

<!-- 開始ｼｮｯﾄ数:初期値に基づいて分岐 -->
document.addEventListener('DOMContentLoaded', function () {
	var numberofstartingshotsValue = '<%=numberofstartingshots%>';
    var selectElement = document.getElementsByName('numberofstartingshots')[0]; 

    // 初期値が空の場合は何も選択しない
    if (!numberofstartingshotsValue) {
        selectElement.value = '0';
    } else {
        // 初期値が存在する場合は対応するオプションを選択
        selectElement.value = numberofstartingshotsValue;
    }
});

<!-- 開始ｼｮｯﾄ数の入力制限 -->
document.getElementById('numberofstartingshots').addEventListener('input', function () {
    let value = this.value;

    // 0以上の整数のみを許可
    if (!/^\d*$/.test(value)) {
        alert('0以上の数値のみ入力できます。');
        this.value = '';
        return;
    }
});

<!-- 終了ｼｮｯﾄ数:初期値に基づいて分岐 -->
document.addEventListener('DOMContentLoaded', function () {
	var numberofcompletedshotsValue = '<%=numberofcompletedshots%>';
    var selectElement = document.getElementsByName('numberofcompletedshots')[0]; 

    // 初期値が空の場合は何も選択しない
    if (!numberofcompletedshotsValue) {
        selectElement.value = '0';
    } else {
        // 初期値が存在する場合は対応するオプションを選択
        selectElement.value = numberofcompletedshotsValue;
    }
});

<!-- 終了ｼｮｯﾄ数の入力制限 -->
document.getElementById('numberofcompletedshots').addEventListener('input', function () {
    let value = this.value;

    // 0以上の整数のみを許可
    if (!/^\d*$/.test(value)) {
        alert('0以上の数値のみ入力できます。');
        this.value = '';
        return;
    }
});

//ｼｮｯﾄ数差の合計を計算する関数
function calculateDifference() {
    const startVal = document.getElementById("numberofstartingshots").value;
    const completedVal = document.getElementById("numberofcompletedshots").value;

    let difference = 0;

    if (!isNaN(startVal) && startVal !== "" && !isNaN(completedVal) && completedVal !== "") {
    	// 差（開始 - 完了）を計算
        difference = parseInt(completedVal) - parseInt(startVal);
    }

    document.getElementById("differenceinnumberofshots").value = difference;
}

<!-- ｼｮｯﾄ数差:初期値に基づいて分岐 -->
document.addEventListener('DOMContentLoaded', function () {
	var differenceinnumberofshotsValue = '<%=differenceinnumberofshots%>';
    var selectElement = document.getElementsByName('differenceinnumberofshots')[0]; 

    // 初期値が空の場合は何も選択しない
    if (!differenceinnumberofshotsValue) {
        selectElement.value = '0';
    } else {
        // 初期値が存在する場合は対応するオプションを選択
        selectElement.value = differenceinnumberofshotsValue;
    }
});

<!-- ｼｮｯﾄ数差の入力制限 -->
document.getElementById('differenceinnumberofshots').addEventListener('input', function () {
    let value = this.value;

    // 0以上の整数のみを許可
    if (!/^\d*$/.test(value)) {
        alert('0以上の数値のみ入力できます。');
        this.value = '';
        return;
    }
});

// ページが読み込まれたらイベントを設定
document.addEventListener("DOMContentLoaded", function() {
    document.getElementById("numberofstartingshots").addEventListener("input", calculateDifference);
    document.getElementById("numberofcompletedshots").addEventListener("input", calculateDifference);
});


<!-- disabled 属性を解除してフォームを送信 -->
//ボタンがクリックされたときに実行される関数
function submitForm(event) {
  const form = document.getElementById('Form');

  // バリデーションを実行
  if (!form.checkValidity()) {
    form.reportValidity();  // ブラウザ標準のエラーメッセージを表示
    return;  // 送信しない
  }

  // disabled属性を解除
  document.getElementById('partnumber').removeAttribute('disabled');
  document.getElementById('partname').removeAttribute('disabled');
  document.getElementById('differenceinnumberofshots').removeAttribute('disabled');

  // 通常のフォーム送信（バリデーションOKなら送信）
  form.submit();
}

<!-- 状態の入力制御 -->
document.addEventListener('DOMContentLoaded', function () {
    var partnameValue = document.getElementById("partname").value.trim();
    var partname_RValue = document.getElementById("partname_R").value.trim();
    var partnumberValue = document.getElementById("partnumber").value.trim();
    var partnumber_RValue = document.getElementById("partnumber_R").value.trim();
    var workperformancedateValue = document.getElementById("workperformancedate").value.trim();
    var workmannumberValue = document.getElementById("workmannumber").value.trim();
    var workinghoursChecked = document.querySelector('input[name="workinghours"]:checked');
    var machinecodeValue = document.getElementById("machinecode").value.trim();
    var materialgradeValue = document.getElementById("materialgrade").value.trim();
    var materiallotValue = document.getElementById("materiallot").value.trim();
    var crushingmaterialChecked = document.querySelector('input[name="crushingmaterial"]:checked');
    var numberofstartingshotsValue = document.getElementById("numberofstartingshots").value.trim();
    var numberofcompletedshotsValue = document.getElementById("numberofcompletedshots").value.trim();
    var differenceinnumberofshotsValue = document.getElementById("differenceinnumberofshots").value.trim();

    var statusInput = document.getElementById("status");

    // すべての値が空でない・未選択でないかチェック
    if (
        partnameValue !== "" &&
        partname_RValue !== "" &&
        partnumberValue !== "" &&
        partnumber_RValue !== "" &&
        workperformancedateValue !== "" &&
        workmannumberValue !== "" &&
        workinghoursChecked &&
        machinecodeValue !== "" &&
        materialgradeValue !== "" &&
        materiallotValue !== "" &&
        crushingmaterialChecked &&
        numberofstartingshotsValue !== "0" &&
        numberofcompletedshotsValue !== "0" &&
        differenceinnumberofshotsValue !== "0"
    ) {
        statusInput.value = "完了";
    } else {
        statusInput.value = "未完了";
    }
});

<!-- ベトナム語と日本語切替 -->
function toggleLanguage() {

	var workperformancedate_label = document.getElementById("workperformancedate_label");
    // 作業実績日_ラベルの翻訳変換
    if (workperformancedate_label.textContent === "作業実績日:") {
    	workperformancedate_label.textContent = "Ngày làm:";
    	workperformancedate_label.style.fontWeight = "bold";
    } else {
    	workperformancedate_label.textContent = "作業実績日:";
    	workperformancedate_label.style.fontWeight = "bold";
    }

    var workmannumber_label = document.getElementById("workmannumber_label");
    var workmannumber = document.getElementById("workmannumber");
    // 作業担当者_ラベルの翻訳変換
    if (workmannumber_label.textContent === "作業担当者:") {
    	workmannumber_label.textContent = "Mã số của người làm:";
    	workmannumber_label.style.fontWeight = "bold";
    } else {
    	workmannumber_label.textContent = "作業担当者:";
    	workmannumber_label.style.fontWeight = "bold";
    }
    // 作業担当者_メッセージの翻訳変換
    if (workmannumber.placeholder  === "作業担当者番号を入力してください") {
    	workmannumber.placeholder  = "Hãy nhập mã số của người làm";
    } else {
    	workmannumber.placeholder  = "作業担当者番号を入力してください";
    }
    
	var arrangementnumber_label = document.getElementById("arrangementnumber_label");
	var arrangementnumber = document.getElementById("arrangementnumber");
	var arrangementnumber_R = document.getElementById("arrangementnumber_R");
	// 手配番号_ラベルの翻訳変換
	if (arrangementnumber_label.textContent === "手配番号　:") {
		arrangementnumber_label.textContent = "Mã số chuẩn bị, sắp xếp:";
		arrangementnumber_label.style.fontWeight = "bold";
	} else {
		arrangementnumber_label.textContent = "手配番号　:";
		arrangementnumber_label.style.fontWeight = "bold";
	}
	// 手配番号_メッセージの翻訳変換
	if (arrangementnumber.placeholder  === "LH(LWR):手配番号を入力してください") {
    	arrangementnumber.placeholder  = "LH(LWR):Hãy nhập mã 手配番号";
    } else {
    	arrangementnumber.placeholder  = "LH(LWR):手配番号を入力してください";
    }
	// 手配番号R_メッセージの翻訳変換
	if (arrangementnumber_R.placeholder  === "RH(UPR):手配番号を入力してください") {
		arrangementnumber_R.placeholder  = "RH(UPR):Hãy nhập mã 手配番号";
    } else {
    	arrangementnumber_R.placeholder  = "RH(UPR):手配番号を入力してください";
    }

	var partnumber_label = document.getElementById("partnumber_label");
	var partnumber = document.getElementById("partnumber");
	var partnumber_R = document.getElementById("partnumber_R");
	// 品番_ラベルの翻訳変換
	if (partnumber_label.textContent === "品番　　　:") {
		partnumber_label.textContent = "Mã số sản phẩm:";
		partnumber_label.style.fontWeight = "bold";
	} else {
		partnumber_label.textContent = "品番　　　:";
		partnumber_label.style.fontWeight = "bold";
	}
	// 品番_メッセージの翻訳変換
	if (partnumber.placeholder  === "LH(LWR):手配番号入力後、手配番号と合致する品番が表示されます") {
		partnumber.placeholder  = "LH(LWR):Sau khi nhập số đơn hàng, số sản phẩm khớp với số đơn hàng sẽ được hiển thị.";
    } else {
    	partnumber.placeholder  = "LH(LWR):手配番号入力後、手配番号と合致する品番が表示されます";
    }
	// 品番R_メッセージの翻訳変換
	if (partnumber_R.placeholder  === "RH(UPR):手配番号入力後、手配番号と合致する品番が表示されます") {
		partnumber_R.placeholder  = "RH(UPR):Sau khi nhập số đơn hàng, số sản phẩm khớp với số đơn hàng sẽ được hiển thị.";
    } else {
    	partnumber_R.placeholder  = "RH(UPR):手配番号入力後、手配番号と合致する品番が表示されます";
    }

	// 品番が見つからない場合のメッセージの翻訳
	const partnumberErrMessage = document.getElementById("partnumber_errmessage");
	if (partnumberErrMessage) {
	    if (partnumberErrMessage.innerText === "LH(LWR):手配番号と合致する品番がありません") {
	    	partnumberErrMessage.innerText = "LH(LWR):Không có số sản phẩm khớp với số đơn hàng.";
	    } else {
	    	partnumberErrMessage.innerText = "LH(LWR):手配番号と合致する品番がありません";
	    }
	}
	
	// 品番Rが見つからない場合のメッセージの翻訳
	const partnumber_RErrMessage = document.getElementById("partnumber_R_errmessage");
	if (partnumber_RErrMessage) {
	    if (partnumber_RErrMessage.innerText === "RH(UPR):手配番号と合致する品番がありません") {
	    	partnumber_RErrMessage.innerText = "RH(UPR):Không có số sản phẩm khớp với số đơn hàng.";
	    } else {
	    	partnumber_RErrMessage.innerText = "RH(UPR):手配番号と合致する品番がありません";
	    }
	}
	
	var partname_label = document.getElementById("partname_label");
	var partname = document.getElementById("partname");
	var partname_R = document.getElementById("partname_R");
	// 品名_ラベルの翻訳変換
	if (partname_label.textContent === "品名　　　:") {
		partname_label.textContent = "Tên sản phẩm:";
		partname_label.style.fontWeight = "bold";
	} else {
		partname_label.textContent = "品名　　　:";
		partname_label.style.fontWeight = "bold";
	}
	// 品名メッセージの翻訳変換
	if (partname.placeholder  === "LH(LWR):手配番号入力後、手配番号と合致する品名が表示されます") {
		partname.placeholder  = "LH(LWR):Sau khi nhập số đơn hàng, tên mặt hàng trùng với số đơn hàng sẽ được hiển thị.";
    } else {
    	partname.placeholder  = "LH(LWR):手配番号入力後、手配番号と合致する品名が表示されます";
    }
	// 品名R_メッセージの翻訳変換
	if (partname_R.placeholder  === "RH(UPR):手配番号入力後、手配番号と合致する品名が表示されます") {
		partname_R.placeholder  = "RH(UPR):Sau khi nhập số đơn hàng, tên mặt hàng trùng với số đơn hàng sẽ được hiển thị.";
    } else {
    	partname_R.placeholder  = "RH(UPR):手配番号入力後、手配番号と合致する品名が表示されます";
    }
	// 品名が見つからない場合のメッセージの翻訳
	const partnameErrMessage = document.getElementById("partnameErrMessage");
	if (partnameErrMessage) {
	    if (partnameErrMessage.innerText === "LH(LWR):手配番号と合致する品名がありません") {
	    	partnameErrMessage.innerText = "LH(LWR):Không có tên mặt hàng nào khớp với số đơn hàng.";
	    } else {
	    	partnameErrMessage.innerText = "LH(LWR):手配番号と合致する品名がありません";
	    }
	}
	// 品名R_が見つからない場合のメッセージの翻訳
	const partname_RErrMessage = document.getElementById("partname_RErrMessage");
	if (partname_RErrMessage) {
	    if (partname_RErrMessage.innerText === "RH(UPR):手配番号と合致する品名がありません") {
	    	partname_RErrMessage.innerText = "RH(UPR):Không có tên mặt hàng nào khớp với số đơn hàng.";
	    } else {
	    	partname_RErrMessage.innerText = "RH(UPR):手配番号と合致する品名がありません";
	    }
	}

	// 機械コード_ラベルの翻訳変換
    if (machinecode_label.textContent === "機械ｺｰﾄﾞ　:") {
	  	machinecode_label.textContent = "Mã của máy làm:";
	  	machinecode_label.style.fontWeight = "bold";
    } else {
	  	machinecode_label.textContent = "機械ｺｰﾄﾞ　:";
	  	machinecode_label.style.fontWeight = "bold";
    }
    // 機械コードコメント_メッセージの翻訳変換
    if (machinecode_comment.textContent  === "機械ｺｰﾄﾞを選択してください") {
    	machinecode_comment.textContent = "Hãy lựa chọn mã của máy làm";
    	machinecode_comment.style.fontWeight = "bold";
    } else {
    	machinecode_comment.textContent  = "機械ｺｰﾄﾞを選択してください";
    }

    var workinghours_label = document.getElementById("workinghours_label");
    var radio1a_label = document.getElementById("radio1a_label");
    var radio1b_label = document.getElementById("radio1b_label");
     // 昼夜勤区分ラベルの翻訳変換
    if (workinghours_label.textContent === "昼夜勤区分:") {
    	workinghours_label.textContent = "Phân chia ca làm sáng tối:";
    	workinghours_label.style.fontWeight = "bold";
    } else {
    	workinghours_label.textContent = "昼夜勤区分:";
    	workinghours_label.style.fontWeight = "bold";
    }
    // 日勤_ラベルの翻訳変換
    if (radio1a_label.textContent === "昼勤") {
	   radio1a_label.textContent = "Ca ngày";
    } else {
	   radio1a_label.textContent = "昼勤";
    }
    // 夜勤_ラベルの翻訳変換
    if (radio1b_label.textContent === "夜勤") {
	  	radio1b_label.textContent = "Ca đêm";
    } else {
	  	radio1b_label.textContent = "夜勤";
    }

    var materialgrade_label = document.getElementById("materialgrade_label");
    var materialgrade = document.getElementById("materialgrade");
 	// 材料ｸﾞﾚｰﾄﾞ_ラベルの翻訳変換
    if (materialgrade_label.textContent === "材料ｸﾞﾚｰﾄﾞ:") {
    	materialgrade_label.textContent = "Cấp vật liệu:";
    	materialgrade_label.style.fontWeight = "bold";
    } else {
    	materialgrade_label.textContent = "材料ｸﾞﾚｰﾄﾞ:";
    	materialgrade_label.style.fontWeight = "bold";
    }
    // 材料ｸﾞﾚｰﾄﾞコメント_メッセージの翻訳変換
    if (materialgrade.placeholder  === "材料ｸﾞﾚｰﾄﾞを入力してください") {
    	materialgrade.placeholder  = "Vui lòng chọn loại vật liệu";
    } else {
    	materialgrade.placeholder  = "材料ｸﾞﾚｰﾄﾞを入力してください";
    }

    var materiallot_label = document.getElementById("materiallot_label");
    var materiallot = document.getElementById("materiallot");
	// 材料ﾛｯﾄ_ラベルの翻訳変換
    if (materiallot_label.textContent === "材料ﾛｯﾄ　:") {
    	materiallot_label.textContent = "Lô vật liệu:";
    	materiallot_label.style.fontWeight = "bold";
    } else {
    	materiallot_label.textContent = "材料ﾛｯﾄ　:";
    	materiallot_label.style.fontWeight = "bold";
    }
	 // 材料ﾛｯﾄコメント_メッセージの翻訳変換
    if (materiallot.placeholder  === "材料ﾛｯﾄを入力してください") {
    	materiallot.placeholder  = "Vui lòng nhập lô vật liệu";
    } else {
    	materiallot.placeholder  = "材料ﾛｯﾄを入力してください";
    }

    var crushingmaterial_label = document.getElementById("crushingmaterial_label");
    var radio1c_label = document.getElementById("radio1c_label");
    var radio1d_label = document.getElementById("radio1d_label");
     // 粉砕材ラベルの翻訳変換
    if (crushingmaterial_label.textContent === "粉砕材　　:") {
    	crushingmaterial_label.textContent = "Vật liệu nghiền nát:";
    	crushingmaterial_label.style.fontWeight = "bold";
    } else {
    	crushingmaterial_label.textContent = "粉砕材　　:";
    	crushingmaterial_label.style.fontWeight = "bold";
    }
    // 未使用_ラベルの翻訳変換
    if (radio1c_label.textContent === "未使用") {
	   radio1c_label.textContent = "Chưa sử dụng";
    } else {
	   radio1c_label.textContent = "未使用";
    }
    // 使用_ラベルの翻訳変換
    if (radio1d_label.textContent === "使用") {
	  	radio1d_label.textContent = "sử dụng";
    } else {
	  	radio1d_label.textContent = "使用";
    }
    
    var numberofstartingshots_label = document.getElementById("numberofstartingshots_label");
    var numberofstartingshots = document.getElementById("numberofstartingshots");
	// 開始ｼｮｯﾄ数_ラベルの翻訳変換
    if (numberofstartingshots_label.textContent === "開始ｼｮｯﾄ数:") {
    	numberofstartingshots_label.textContent = "Bắt đầu cú đánh:";
    	numberofstartingshots_label.style.fontWeight = "bold";
    } else {
    	numberofstartingshots_label.textContent = "開始ｼｮｯﾄ数:";
    	numberofstartingshots_label.style.fontWeight = "bold";
    }
	 // 開始ｼｮｯﾄ数コメント_メッセージの翻訳変換
    if (numberofstartingshots.placeholder  === "開始ｼｮｯﾄ数を入力してください") {
    	numberofstartingshots.placeholder  = "Vui lòng nhập số cú đánh bắt đầu";
    } else {
    	numberofstartingshots.placeholder  = "開始ｼｮｯﾄ数を入力してください";
    }

    var numberofcompletedshots_label = document.getElementById("numberofcompletedshots_label");
    var numberofcompletedshots = document.getElementById("numberofcompletedshots");
	// 終了ｼｮｯﾄ数_ラベルの翻訳変換
    if (numberofcompletedshots_label.textContent === "終了ｼｮｯﾄ数:") {
    	numberofcompletedshots_label.textContent = "Số lần bắn cuối cùng:";
    	numberofcompletedshots_label.style.fontWeight = "bold";
    } else {
    	numberofcompletedshots_label.textContent = "終了ｼｮｯﾄ数:";
    	numberofcompletedshots_label.style.fontWeight = "bold";
    }
	 // 終了ｼｮｯﾄ数コメント_メッセージの翻訳変換
    if (numberofcompletedshots.placeholder  === "終了ｼｮｯﾄ数を入力してください") {
    	numberofcompletedshots.placeholder  = "Vui lòng nhập số cảnh quay kết thúc";
    } else {
    	numberofcompletedshots.placeholder  = "終了ｼｮｯﾄ数を入力してください";
    }

    var differenceinnumberofshots_label = document.getElementById("differenceinnumberofshots_label");
    var differenceinnumberofshots = document.getElementById("differenceinnumberofshots");
	// ｼｮｯﾄ数差_ラベルの翻訳変換
    if (differenceinnumberofshots_label.textContent === "ｼｮｯﾄ数差　:") {
    	differenceinnumberofshots_label.textContent = "Chênh lệch số lần bắn:";
    	differenceinnumberofshots_label.style.fontWeight = "bold";
    } else {
    	differenceinnumberofshots_label.textContent = "ｼｮｯﾄ数差　:";
    	differenceinnumberofshots_label.style.fontWeight = "bold";
    }
	 // ｼｮｯﾄ数差コメント_メッセージの翻訳変換
    if (differenceinnumberofshots.placeholder  === "ｼｮｯﾄ数差が自動計算されます") {
    	differenceinnumberofshots.placeholder  = "Sự khác biệt về số lần bắn được tính toán tự động.";
    } else {
    	differenceinnumberofshots.placeholder  = "ｼｮｯﾄ数差が自動計算されます";
    }

	// 備考_ラベルの翻訳変換
	var remarks_label = document.getElementById("remarks_label");
	if (remarks_label.textContent === "備考　　　:") {
		remarks_label.textContent = "Ghi chú:";
		remarks_label.style.fontWeight = "bold";
	} else {
		remarks_label.textContent = "備考　　　:";
		remarks_label.style.fontWeight = "bold";
	}
    
    // 翻訳ボタン_表示の翻訳変換
    var toggleBtn = document.getElementById('toggle-language-btn');
    if (toggleBtn.textContent === "Dịch văn bản") {
	  toggleBtn.textContent = '翻訳'; 
    } else {
	  toggleBtn.textContent = "Dịch văn bản";
    }

    // 登録ボタン_表示の翻訳変換
    var registrationBtn = document.getElementById('registration');
    if (registrationBtn.textContent === "Đăng kí") {
    	registrationBtn.textContent = '登録'; 
    } else {
    	registrationBtn.textContent = "Đăng kí";
    }

    // スタイルの切り替え
    var labels = document.querySelectorAll('.required-label');
    labels.forEach(function(label) {
        label.classList.toggle('required-label_vn');
    });
}


</script>
</body>
