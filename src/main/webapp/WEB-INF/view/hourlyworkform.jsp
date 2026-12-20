<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="model.*,java.util.*"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%	// HourlyWorkInfo オブジェクトから 値を取得
	List<HourlyWorkInfo> hourlyworklist=(List<HourlyWorkInfo>)request.getAttribute("hourlyworklist");
	HourlyWorkInfo hourlyworkinfo=(HourlyWorkInfo)request.getAttribute("hourlyworkinfo");
	
	String id = hourlyworkinfo == null ? "" : String.valueOf(hourlyworkinfo.getId());
	String baseworkinfo_id = hourlyworkinfo == null ? "0" : String.valueOf(hourlyworkinfo.getBaseworkinfo_id());
	String achinemoldtrouble = hourlyworkinfo == null ? "0" : String.valueOf(hourlyworkinfo.getAchinemoldtrouble());
	String breaktime = hourlyworkinfo == null ? "0" : String.valueOf(hourlyworkinfo.getBreaktime());
	String starttime = hourlyworkinfo == null ? "" : String.valueOf(hourlyworkinfo.getStarttime());
	String endtime = hourlyworkinfo == null ? "" : String.valueOf(hourlyworkinfo.getEndtime());

	String workmantime = hourlyworkinfo == null ? "0" : String.valueOf(hourlyworkinfo.getWorkmantime());
	String machinetime = hourlyworkinfo == null ? "0" : String.valueOf(hourlyworkinfo.getMachinetime());
	String defectclassificationcode1 = hourlyworkinfo == null ? "" : hourlyworkinfo.getDefectclassificationcode1();
	String numberdefects1 = hourlyworkinfo == null ? "0" : String.valueOf(hourlyworkinfo.getNumberdefects1());
	String defectclassificationcode2 = hourlyworkinfo == null ? "" : hourlyworkinfo.getDefectclassificationcode2();
	String numberdefects2 = hourlyworkinfo == null ? "0" : String.valueOf(hourlyworkinfo.getNumberdefects2());
	String defectclassificationcode3 = hourlyworkinfo == null ? "" : hourlyworkinfo.getDefectclassificationcode3();
	String numberdefects3 = hourlyworkinfo == null ? "0" : String.valueOf(hourlyworkinfo.getNumberdefects3());
	String defectclassificationcode4 = hourlyworkinfo == null ? "" : hourlyworkinfo.getDefectclassificationcode4();
	String numberdefects4 = hourlyworkinfo == null ? "" : hourlyworkinfo.getNumberdefects4();
	String defectclassificationcode5 = hourlyworkinfo == null ? "" : hourlyworkinfo.getDefectclassificationcode5();
	String numberdefects5 = hourlyworkinfo == null ? "" : hourlyworkinfo.getNumberdefects5();
	String defectclassificationcode6 = hourlyworkinfo == null ? "" : hourlyworkinfo.getDefectclassificationcode6();
	String numberdefects6 = hourlyworkinfo == null ? "" : hourlyworkinfo.getNumberdefects6();
	String defectclassificationcode7 = hourlyworkinfo == null ? "" : hourlyworkinfo.getDefectclassificationcode7();
	String numberdefects7 = hourlyworkinfo == null ? "" : hourlyworkinfo.getNumberdefects7();
	String defectclassificationcode8 = hourlyworkinfo == null ? "" : hourlyworkinfo.getDefectclassificationcode8();
	String numberdefects8 = hourlyworkinfo == null ? "" : hourlyworkinfo.getNumberdefects8();
	String defectclassificationcode9 = hourlyworkinfo == null ? "" : hourlyworkinfo.getDefectclassificationcode9();
	String numberdefects9 = hourlyworkinfo == null ? "" : hourlyworkinfo.getNumberdefects9();

	String productloss = hourlyworkinfo == null ? "0" : String.valueOf(hourlyworkinfo.getProductloss());
	String numberdefects = hourlyworkinfo == null ? "0" : String.valueOf(hourlyworkinfo.getNumberdefects());
	String numbernodefectiveproducts = hourlyworkinfo == null ? "0" : String.valueOf(hourlyworkinfo.getNumbernodefectiveproducts());
	String totalnumbers = hourlyworkinfo == null ? "0" : String.valueOf(hourlyworkinfo.getTotalnumbers());
	
	// BaseWorkInfo オブジェクトから 値を取得
	List<BaseWorkInfo> baseworklist=(List<BaseWorkInfo>)request.getAttribute("baseworklist");
	BaseWorkInfo baseworkinfo=(BaseWorkInfo)request.getAttribute("baseworkinfo");
	
	String arrangementnumber = baseworkinfo == null ? "" : String.valueOf(baseworkinfo.getArrangementnumber());
	String partname = baseworkinfo == null ? "" : baseworkinfo.getPartname();
	String partnumber = baseworkinfo == null ? "" : baseworkinfo.getPartnumber();
	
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

<div class="container-fluid" style="margin-top:20px;">

<div class="alert alert-success d-flex align-items-start" role="alert">
  <i class="bi bi-info-circle-fill custom-alert-icon"></i>　　
  <div class="custom-alert-text">
      <i class="bi bi-check-circle-fill text-success"></i>
      <span id="arrangementnumber_label">手配番号：</span>
      <strong><%= arrangementnumber %>　</strong>
      <i class="bi bi-box-seam text-primary"></i>
      <span id="partnumber_label">品番：</span>
      <strong><%= partnumber %></strong>　　　
      <span id="msg_label">の実績入力をしてください。</span>
  </div>
</div>
<% } %>

<form id="myForm" action="<%= request.getContextPath() %>/HourlyWorkForm" method="post" >

<header>
	<ul> 
	    <!-- loginUser分岐処理 -->
    	<% if(loginUser != null) {%>
    	<li class="contact"><c:out value="${loginUser.name}"/>:ﾛｸﾞｲﾝ中</li>
    	<button type="button" class="btn btn-primary custom-btn" style="margin-left: 5px; margin-bottom: 5px; padding-top: 1px; padding-bottom: 1px;" id="toggle-language-btn" onclick="toggleLanguage()">Dịch văn bản</button>

    	<% } else { %>
    	<li class="contact"><c:out value="localuser"/>:ﾛｸﾞｲﾝ中</li>
    	<button type="button" class="btn btn-primary custom-btn" style="margin-left: 5px; margin-bottom: 5px; padding-top: 1px; padding-bottom: 1px;" id="toggle-language-btn" onclick="toggleLanguage()">Dịch văn bản</button>
    	<% } %>
	</ul>
</header>

<!-- <label for="id"><b>id:　</b></label> -->
<%if(!id.isEmpty()) {%><input type="hidden" name="id" value="<%=id %>"><%} %>
<!-- <label for="baseworkinfo_id"><b>baseworkinfoテーブルid:　</b></label> -->
<%if(!baseworkinfo_id.isEmpty()) {%><input type="hidden" name="baseworkinfo_id" value="<%=baseworkinfo_id %>"><%} %>

<input type="hidden" id="baseworkinfo_id" value="<%= baseworkinfo_id %>">
<!-- <label for="sparepartnumber1"><b>予備品番1:　</b></label> -->
<input type="hidden" class="form-control" id="sparepartnumber1" name="sparepartnumber1" value="">
<!-- <label for="sparepartnumber2"><b>予備品番2:　</b></label> -->
<input type="hidden" class="form-control" id="sparepartnumber2" name="sparepartnumber2" value="">
<!-- <label for="sparepartnumber3"><b>予備品番3:　</b></label> -->
<input type="hidden" class="form-control" id="sparepartnumber3" name="sparepartnumber3" value="">
<!-- <label for="sparenumberdefects1"><b>予備不良数1:　</b></label> -->
<input type="hidden" class="form-control" id="sparenumberdefects1" name="sparenumberdefects1" value="">
<!-- <label for="sparenumberdefects2"><b>予備不良数2:　</b></label> -->
<input type="hidden" class="form-control" id="sparenumberdefects2" name="sparenumberdefects2" value="">
<!-- <label for="sparenumberdefects3"><b>予備不良数3:　</b></label> -->
<input type="hidden" class="form-control" id="sparenumberdefects3" name="sparenumberdefects3" value="">

<!-- <label for="workmantime_R"><b>作業工数_R:　</b></label> -->
<input type="hidden" class="form-control" id="workmantime_R" name="workmantime_R" value="0">
<!-- <label for="machinetime_R"><b>機械時間_R:　</b></label> -->
<input type="hidden" class="form-control" id="machinetime_R" name="machinetime_R" value="0">
<!-- <label for="defectclassificationcode1_R"><b>不良分類コード1_R:　</b></label> -->
<input type="hidden" class="form-control" id="defectclassificationcode1_R" name="defectclassificationcode1_R" value="">
<!-- <label for="numberdefects1_R"><b>不良数1_R:　</b></label> -->
<input type="hidden" class="form-control" id="numberdefects1_R" name="numberdefects1_R" value="0">
<!-- <label for="defectclassificationcode2_R"><b>不良分類コード2_R:　</b></label> -->
<input type="hidden" class="form-control" id="defectclassificationcode2_R" name="defectclassificationcode2_R" value="">
<!-- <label for="numberdefects2_R"><b>不良数2_R:　</b></label> -->
<input type="hidden" class="form-control" id="numberdefects2_R" name="numberdefects2_R" value="0">
<!-- <label for="defectclassificationcode3_R"><b>不良分類コード3_R:　</b></label> -->
<input type="hidden" class="form-control" id="defectclassificationcode3_R" name="defectclassificationcode3_R" value="">
<!-- <label for="numberdefects3_R"><b>不良数3_R:　</b></label> -->
<input type="hidden" class="form-control" id="numberdefects3_R" name="numberdefects3_R" value="0">
<!-- <label for="defectclassificationcode4_R"><b>不良分類コード4_R:　</b></label> -->
<input type="hidden" class="form-control" id="defectclassificationcode4_R" name="defectclassificationcode4_R" value="">
<!-- <label for="numberdefects4_R"><b>不良数4_R:　</b></label> -->
<input type="hidden" class="form-control" id="numberdefects4_R" name="numberdefects4_R" value="">
<!-- <label for="defectclassificationcode5_R"><b>不良分類コード5_R:　</b></label> -->
<input type="hidden" class="form-control" id="defectclassificationcode5_R" name="defectclassificationcode5_R" value="">
<!-- <label for="numberdefects5_R"><b>不良数5_R:　</b></label> -->
<input type="hidden" class="form-control" id="numberdefects5_R" name="numberdefects5_R" value="">
<!-- <label for="defectclassificationcode6_R"><b>不良分類コード6_R:　</b></label> -->
<input type="hidden" class="form-control" id="defectclassificationcode6_R" name="defectclassificationcode6_R" value="">
<!-- <label for="numberdefects6_R"><b>不良数6_R:　</b></label> -->
<input type="hidden" class="form-control" id="numberdefects6_R" name="numberdefects6_R" value="">
<!-- <label for="defectclassificationcode7_R"><b>不良分類コード7_R:　</b></label> -->
<input type="hidden" class="form-control" id="defectclassificationcode7_R" name="defectclassificationcode7_R" value="">
<!-- <label for="numberdefects7_R"><b>不良数7_R:　</b></label> -->
<input type="hidden" class="form-control" id="numberdefects7_R" name="numberdefects7_R" value="">
<!-- <label for="defectclassificationcode8_R"><b>不良分類コード8_R:　</b></label> -->
<input type="hidden" class="form-control" id="defectclassificationcode8_R" name="defectclassificationcode8_R" value="">
<!-- <label for="numberdefects8_R"><b>不良数8_R:　</b></label> -->
<input type="hidden" class="form-control" id="numberdefects8_R" name="numberdefects8_R" value="">
<!-- <label for="defectclassificationcode9_R"><b>不良分類コード9_R:　</b></label> -->
<input type="hidden" class="form-control" id="defectclassificationcode9_R" name="defectclassificationcode9_R" value="">
<!-- <label for="numberdefects9_R"><b>不良数9_R:　</b></label> -->
<input type="hidden" class="form-control" id="numberdefects\9_R" name="numberdefects9_R" value="">

<!-- <label for="productloss_R"><b>製品ロス_R:　</b></label> -->
<input type="hidden" class="form-control" id="productloss_R" name="productloss_R" value="0">
<!-- <label for="numberdefects_R"><b>不良数_R:　</b></label> -->
<input type="hidden" class="form-control" id="numberdefects_R" name="numberdefects_R" value="0">
<!-- <label for="numbernodefectiveproducts_R"><b>良品数_R:　</b></label> -->
<input type="hidden" class="form-control" id="numbernodefectiveproducts_R" name="numbernodefectiveproducts_R" value="0">
<!-- <label for="totalnumbers_R"><b>合計数_R:　</b></label> -->
<input type="hidden" class="form-control" id="totalnumbers_R" name="totalnumbers_R" value="0">

<!-- <label for="sparepartnumber1_R"><b>予備品番1_R:　</b></label> -->
<input type="hidden" class="form-control" id="sparepartnumber1_R" name="sparepartnumber1_R" value="">
<!-- <label for="sparepartnumber2_R"><b>予備品番2_R:　</b></label> -->
<input type="hidden" class="form-control" id="sparepartnumber2_R" name="sparepartnumber2_R" value="">
<!-- <label for="sparepartnumber3_R"><b>予備品番3_R:　</b></label> -->
<input type="hidden" class="form-control" id="sparepartnumber3_R" name="sparepartnumber3_R" value="">
<!-- <label for="sparenumberdefects1_R"><b>予備不良数1_R:　</b></label> -->
<input type="hidden" class="form-control" id="sparenumberdefects1_R" name="sparenumberdefects1_R" value="">
<!-- <label for="sparenumberdefects2_R"><b>予備不良数2_R:　</b></label> -->
<input type="hidden" class="form-control" id="sparenumberdefects2_R" name="sparenumberdefects2_R" value="">
<!-- <label for="sparenumberdefects3_R"><b>予備不良数3_R:　</b></label> -->
<input type="hidden" class="form-control" id="sparenumberdefects3_R" name="sparenumberdefects3_R" value="">

<div class="form-row">
  <div class="form-group col-sm-6">
    <label for="timeslot" id="timeslot_label"><b>時間帯:</b></label>
    <select class="form-control" id="timeslot" name="timeslot" required>
      <option value="" disabled selected>時間帯を選択してください</option>
      <% for (int h = 0; h < 24; h++) {
           String start = String.format("%02d:00", h);
           String end = (h == 23) ? "24:00" : String.format("%02d:00", h + 1);
      %>
        <option value="<%= start %>|<%= end %>"><%= start %>〜<%= end %></option>
      <% } %>
    </select>

    <!-- 実際に送信されるパラメータ -->
    <input type="hidden" name="starttime" id="starttime">
    <input type="hidden" name="endtime" id="endtime">
    <input type="hidden" name="prevstarttime" id="prevstarttime">
    <input type="hidden" name="prevendtime" id="prevendtime">
  </div>
</div>


<div class="form-row">
  <div class="form-group col-sm-6">
    <label for="achinemoldtrouble" class="required-label" id="achinemoldtrouble_label"><b>ﾄﾗﾌﾞﾙ時間:</b></label>
    <input type="number" step="0.01" oninput="validateInput_floatingpoint(this)" onchange="changeForm()" class="form-control" id="achinemoldtrouble" name="achinemoldtrouble" value="<%=achinemoldtrouble%>" required>
 </div>
 <div class="form-group col-sm-6">
    <label for="breaktime" class="required-label" id="breaktime_label"><b>休憩時間:</b></label>
    <input type="number" step="0.01" oninput="validateInput_floatingpoint(this)" onchange="changeForm()" class="form-control" id="breaktime" name="breaktime" value="<%=breaktime%>"required>
  </div>
</div>

<div class="form-row">
  <div class="form-group col-sm-6">
    <label for="workmantime" class="required-label" id="workmantime_label"><b>作業工数: </b></label>
    <input type="number" step="0.01" oninput="validateInput_floatingpoint(this)" onchange="changeForm()" class="form-control" id="workmantime" name="workmantime" value="<%=workmantime%>" required>
 </div>
 <div class="form-group col-sm-6">
 	<label for="machinetime" class="required-label" id="machinetime_label"><b>機械時間:</b></label>
 	<input type="number" step="0.01" oninput="validateInput(this)" onchange="changeForm()" class="form-control" id="machinetime" name="machinetime" value="<%=machinetime%>" required>
 </div>
</div>

<div class="form-row">
  <div class="form-group col-sm-6">
 	<label for="numbernodefectiveproducts" class="required-label" id="numbernodefectiveproducts_label"><b>良品数:　 </b></label>
 	<input type="number" step="1.0" oninput="validateInput(this)" onchange="changeForm()" class="form-control" id="numbernodefectiveproducts" name="numbernodefectiveproducts" value="<%=numbernodefectiveproducts%>" placeholder required>
 </div>
</div>

<div class="form-row">
  <div class="form-group col-sm-6">
 	<label for="defectclassificationcode1" class="required-label" id="defectclassificationcode1_label"><b>不良分類コード1:</b></label>
 	<input type="text" class="form-control" id="defectclassificationcode1" name="defectclassificationcode1" value="1010:強制廃棄"required readonly>
 </div>
 <div class="form-group col-sm-6">
 	<label for="numberdefects1" class="required-label" id="numberdefects1_label"><b>不良数1:</b></label>
 	<input type="number" step="1.0" oninput="validateInput(this)" onchange="changeForm()" class="form-control defect-number" id="numberdefects1" name="numberdefects1" value="<%=numberdefects1%>" required>
 </div>
</div>
 <div class="form-row">
  <div class="form-group col-sm-6">
 	<label for="defectclassificationcode2" class="required-label" id="defectclassificationcode2_label"><b>不良分類コード2:</b></label>
 	<input type="text" class="form-control" id="defectclassificationcode2" name="defectclassificationcode2" value="1043:捨てｼｮｯﾄ"required readonly>
 </div>
 <div class="form-group col-sm-6">
 	<label for="numberdefects2" class="required-label" id="numberdefects2_label"><b>不良数2:</b></label>
 	<input type="number" step="1.0" oninput="validateInput(this)" onchange="changeForm()" class="form-control defect-number" id="numberdefects2" name="numberdefects2" value="<%=numberdefects2%>" required>
 </div>
</div>
 <div class="form-row">
  <div class="form-group col-sm-6">
 	<label for="defectclassificationcode3" class="required-label" id="defectclassificationcode3_label"><b>不良分類コード3:</b></label>
 	<input type="text" class="form-control" id="defectclassificationcode3" name="defectclassificationcode3" value="1047:検査ｻﾝﾌﾟﾙ破棄"required readonly>
 </div>
 <div class="form-group col-sm-6">
 	<label for="numberdefects3" class="required-label" id="numberdefects3_label"><b>不良数3:</b></label>
 	<input type="number" step="1.0" oninput="validateInput(this)" onchange="changeForm()" class="form-control defect-number" id="numberdefects3" name="numberdefects3" value="<%=numberdefects3%>" required>
 </div>
</div>

<div class="form-row">
  <div class="form-group col-sm-6">
 	<label for="defectclassificationcode4" id="defectclassificationcode4_label"><b>不良分類コード4:</b></label>
 		<select class="form-control" onchange="changeForm()" name="defectclassificationcode4" id="defectclassificationcode4">
        <option value=""></option>
        <option value="1001">1001:異物(黒･混入･ｱｸﾘﾙ･樹脂ｶｽ)</option>
        <option value="1002">1002:ｼｮｰﾄ</option>
        <option value="1003">1003:ﾃｶﾘ</option>
        <option value="1004">1004:ｷｬﾋﾞﾄﾗﾚ</option>
        <option value="1005">1005:ｷｽﾞ</option>
        <option value="1006">1006:ｳｴﾙﾄﾞ</option>
        <option value="1007">1007:ﾊﾞﾘ</option>
        <option value="1008">1008:ﾜﾚ</option>
        <option value="1009">1009:ﾋｹ</option>
        <!-- <option value="1010">1010:強制廃棄</option> -->
        <option value="1011">1011:ﾌﾗｯｼｭ</option>
        <option value="1012">1012:ｷﾎｳ､ｴｱ</option>
        <!-- <option value="1013">1013:ｺﾞﾑ流れ</option> -->
        <!-- <option value="1014">1014:ｺﾞﾑ付着</option> -->
        <option value="1015">1015:ﾔｹ</option>
        <option value="1016">1016:欠け</option>
        <option value="1017">1017:その他</option>
        <option value="1019">1019:油汚れ･油ｸﾓﾘ表面･裏面</option>
        <option value="1020">1020:ｹﾞｰﾄ凹凸</option>
        <option value="1021">1021:ｶﾞｽｸﾓﾘ</option>
        <option value="1022">1022:ﾑﾗ</option>
        <option value="1023">1023:白化</option>
        <option value="1024">1024:剥離</option>
        <option value="1025">1025:糸引き</option>
        <option value="1026">1026:ﾍｺﾐ</option>
        <!-- <option value="1027">1027:異物(毛)</option> -->
        <!-- <option value="1028">1028:予備に本体材料付着</option> -->
        <!-- <option value="1029">1029:異物(予備ﾊﾞﾘ､ｶｽ)</option> -->
        <option value="1030">1030:変形</option>
        <option value="1031">1031:ｱｸ</option>
        <option value="1032">1032:寸法不良</option>
        <!-- <option value="1033">1033:ｱﾊﾞﾀ</option> -->
        <!-- <option value="1034">1034:端子変形</option> -->
        <!-- <option value="1035">1035:界面不良</option> -->
        <!-- <option value="1036">1036:ﾛｸﾛ不良</option> -->
        <option value="1037">1037:一次成形不良</option>
        <option value="1038">1038:汚れ</option>
        <option value="1039">1039:仕上げﾐｽ</option>
        <!-- <option value="1040">1040:ﾌｨﾙﾑ貼りﾐｽ</option> -->
        <!-- <option value="1041">1041:ﾛｯｸｱｳﾄ</option> -->
        <option value="1042">1042:ｼﾙﾊﾞｰ</option>
        <!--<option value="1043">1043:捨てｼｮｯﾄ</option> -->
        <option value="1044">1044:ｺﾝﾍﾞｱ落下</option>
        <option value="1045">1045:BH後不良</option>
        <option value="1046">1046:凸加工不良</option>
        <!--<option value="1047">1047:検査ｻﾝﾌﾟﾙ破棄</option> -->
        <!-- <option value="1048">1048:溶着不良(浮き･段差)</option> -->
        <option value="1062">1062:異物（金属）</option>
        
    </select>
 </div>
 <div class="form-group col-sm-6">
 	<label for="numberdefects4" id="numberdefects4_label"><b>不良数4:</b></label>
 	<input type="number" step="1.0" oninput="validateInput(this)" onchange="changeForm()" class="form-control defect-number" id="numberdefects4" name="numberdefects4" value="<%=numberdefects4%>">
 </div>
</div>
<div class="form-row">
  <div class="form-group col-sm-6">
 	<label for="defectclassificationcode5" id="defectclassificationcode5_label"><b>不良分類コード5:</b></label>
 		<select class="form-control" onchange="changeForm()" name="defectclassificationcode5" id="defectclassificationcode5">
        <option value=""></option>
        <option value="1001">1001:異物(黒･混入･ｱｸﾘﾙ･樹脂ｶｽ)</option>
        <option value="1002">1002:ｼｮｰﾄ</option>
        <option value="1003">1003:ﾃｶﾘ</option>
        <option value="1004">1004:ｷｬﾋﾞﾄﾗﾚ</option>
        <option value="1005">1005:ｷｽﾞ</option>
        <option value="1006">1006:ｳｴﾙﾄﾞ</option>
        <option value="1007">1007:ﾊﾞﾘ</option>
        <option value="1008">1008:ﾜﾚ</option>
        <option value="1009">1009:ﾋｹ</option>
        <!-- <option value="1010">1010:強制廃棄</option> -->
        <option value="1011">1011:ﾌﾗｯｼｭ</option>
        <option value="1012">1012:ｷﾎｳ､ｴｱ</option>
        <!-- <option value="1013">1013:ｺﾞﾑ流れ</option> -->
        <!-- <option value="1014">1014:ｺﾞﾑ付着</option> -->
        <option value="1015">1015:ﾔｹ</option>
        <option value="1016">1016:欠け</option>
        <option value="1017">1017:その他</option>
        <option value="1019">1019:油汚れ･油ｸﾓﾘ表面･裏面</option>
        <option value="1020">1020:ｹﾞｰﾄ凹凸</option>
        <option value="1021">1021:ｶﾞｽｸﾓﾘ</option>
        <option value="1022">1022:ﾑﾗ</option>
        <option value="1023">1023:白化</option>
        <option value="1024">1024:剥離</option>
        <option value="1025">1025:糸引き</option>
        <option value="1026">1026:ﾍｺﾐ</option>
        <!-- <option value="1027">1027:異物(毛)</option> -->
        <!-- <option value="1028">1028:予備に本体材料付着</option> -->
        <!-- <option value="1029">1029:異物(予備ﾊﾞﾘ､ｶｽ)</option> -->
        <option value="1030">1030:変形</option>
        <option value="1031">1031:ｱｸ</option>
        <option value="1032">1032:寸法不良</option>
        <!-- <option value="1033">1033:ｱﾊﾞﾀ</option> -->
        <!-- <option value="1034">1034:端子変形</option> -->
        <!-- <option value="1035">1035:界面不良</option> -->
        <!-- <option value="1036">1036:ﾛｸﾛ不良</option> -->
        <option value="1037">1037:一次成形不良</option>
        <option value="1038">1038:汚れ</option>
        <option value="1039">1039:仕上げﾐｽ</option>
        <!-- <option value="1040">1040:ﾌｨﾙﾑ貼りﾐｽ</option> -->
        <!-- <option value="1041">1041:ﾛｯｸｱｳﾄ</option> -->
        <option value="1042">1042:ｼﾙﾊﾞｰ</option>
        <!--<option value="1043">1043:捨てｼｮｯﾄ</option> -->
        <option value="1044">1044:ｺﾝﾍﾞｱ落下</option>
        <option value="1045">1045:BH後不良</option>
        <option value="1046">1046:凸加工不良</option>
        <!--<option value="1047">1047:検査ｻﾝﾌﾟﾙ破棄</option> -->
        <!-- <option value="1048">1048:溶着不良(浮き･段差)</option> -->
        <option value="1062">1062:異物（金属）</option>
        
    </select>
 </div>
 <div class="form-group col-sm-6">
 	<label for="numberdefects5" id="numberdefects5_label"><b>不良数5:</b></label>
 	<input type="number" step="1.0" oninput="validateInput(this)" onchange="changeForm()" class="form-control defect-number" id="numberdefects5" name="numberdefects5" value="<%=numberdefects5%>">
 </div>
</div>
<div class="form-row">
  <div class="form-group col-sm-6">
 	<label for="defectclassificationcode6" id="defectclassificationcode6_label"><b>不良分類コード6:</b></label>
 		<select class="form-control" onchange="changeForm()" name="defectclassificationcode6" id="defectclassificationcode6">
        <option value=""></option>
        <option value="1001">1001:異物(黒･混入･ｱｸﾘﾙ･樹脂ｶｽ)</option>
        <option value="1002">1002:ｼｮｰﾄ</option>
        <option value="1003">1003:ﾃｶﾘ</option>
        <option value="1004">1004:ｷｬﾋﾞﾄﾗﾚ</option>
        <option value="1005">1005:ｷｽﾞ</option>
        <option value="1006">1006:ｳｴﾙﾄﾞ</option>
        <option value="1007">1007:ﾊﾞﾘ</option>
        <option value="1008">1008:ﾜﾚ</option>
        <option value="1009">1009:ﾋｹ</option>
        <!-- <option value="1010">1010:強制廃棄</option> -->
        <option value="1011">1011:ﾌﾗｯｼｭ</option>
        <option value="1012">1012:ｷﾎｳ､ｴｱ</option>
        <!-- <option value="1013">1013:ｺﾞﾑ流れ</option> -->
        <!-- <option value="1014">1014:ｺﾞﾑ付着</option> -->
        <option value="1015">1015:ﾔｹ</option>
        <option value="1016">1016:欠け</option>
        <option value="1017">1017:その他</option>
        <option value="1019">1019:油汚れ･油ｸﾓﾘ表面･裏面</option>
        <option value="1020">1020:ｹﾞｰﾄ凹凸</option>
        <option value="1021">1021:ｶﾞｽｸﾓﾘ</option>
        <option value="1022">1022:ﾑﾗ</option>
        <option value="1023">1023:白化</option>
        <option value="1024">1024:剥離</option>
        <option value="1025">1025:糸引き</option>
        <option value="1026">1026:ﾍｺﾐ</option>
        <!-- <option value="1027">1027:異物(毛)</option> -->
        <!-- <option value="1028">1028:予備に本体材料付着</option> -->
        <!-- <option value="1029">1029:異物(予備ﾊﾞﾘ､ｶｽ)</option> -->
        <option value="1030">1030:変形</option>
        <option value="1031">1031:ｱｸ</option>
        <option value="1032">1032:寸法不良</option>
        <!-- <option value="1033">1033:ｱﾊﾞﾀ</option> -->
        <!-- <option value="1034">1034:端子変形</option> -->
        <!-- <option value="1035">1035:界面不良</option> -->
        <!-- <option value="1036">1036:ﾛｸﾛ不良</option> -->
        <option value="1037">1037:一次成形不良</option>
        <option value="1038">1038:汚れ</option>
        <option value="1039">1039:仕上げﾐｽ</option>
        <!-- <option value="1040">1040:ﾌｨﾙﾑ貼りﾐｽ</option> -->
        <!-- <option value="1041">1041:ﾛｯｸｱｳﾄ</option> -->
        <option value="1042">1042:ｼﾙﾊﾞｰ</option>
        <!--<option value="1043">1043:捨てｼｮｯﾄ</option> -->
        <option value="1044">1044:ｺﾝﾍﾞｱ落下</option>
        <option value="1045">1045:BH後不良</option>
        <option value="1046">1046:凸加工不良</option>
        <!--<option value="1047">1047:検査ｻﾝﾌﾟﾙ破棄</option> -->
        <!-- <option value="1048">1048:溶着不良(浮き･段差)</option> -->
        <option value="1062">1062:異物（金属）</option>
        
    </select>
 </div>
 <div class="form-group col-sm-6">
 	<label for="numberdefects6" id="numberdefects6_label"><b>不良数6:</b></label>
 	<input type="number" step="1.0" oninput="validateInput(this)" onchange="changeForm()" class="form-control defect-number" id="numberdefects6" name="numberdefects6" value="<%=numberdefects6%>">
 </div>
</div>
<div class="form-row">
  <div class="form-group col-sm-6">
 	<label for="defectclassificationcode7" id="defectclassificationcode7_label"><b>不良分類コード7:</b></label>
 		<select class="form-control" onchange="changeForm()" name="defectclassificationcode7" id="defectclassificationcode7">
        <option value=""></option>
        <option value="1001">1001:異物(黒･混入･ｱｸﾘﾙ･樹脂ｶｽ)</option>
        <option value="1002">1002:ｼｮｰﾄ</option>
        <option value="1003">1003:ﾃｶﾘ</option>
        <option value="1004">1004:ｷｬﾋﾞﾄﾗﾚ</option>
        <option value="1005">1005:ｷｽﾞ</option>
        <option value="1006">1006:ｳｴﾙﾄﾞ</option>
        <option value="1007">1007:ﾊﾞﾘ</option>
        <option value="1008">1008:ﾜﾚ</option>
        <option value="1009">1009:ﾋｹ</option>
        <!-- <option value="1010">1010:強制廃棄</option> -->
        <option value="1011">1011:ﾌﾗｯｼｭ</option>
        <option value="1012">1012:ｷﾎｳ､ｴｱ</option>
        <!-- <option value="1013">1013:ｺﾞﾑ流れ</option> -->
        <!-- <option value="1014">1014:ｺﾞﾑ付着</option> -->
        <option value="1015">1015:ﾔｹ</option>
        <option value="1016">1016:欠け</option>
        <option value="1017">1017:その他</option>
        <option value="1019">1019:油汚れ･油ｸﾓﾘ表面･裏面</option>
        <option value="1020">1020:ｹﾞｰﾄ凹凸</option>
        <option value="1021">1021:ｶﾞｽｸﾓﾘ</option>
        <option value="1022">1022:ﾑﾗ</option>
        <option value="1023">1023:白化</option>
        <option value="1024">1024:剥離</option>
        <option value="1025">1025:糸引き</option>
        <option value="1026">1026:ﾍｺﾐ</option>
        <!-- <option value="1027">1027:異物(毛)</option> -->
        <!-- <option value="1028">1028:予備に本体材料付着</option> -->
        <!-- <option value="1029">1029:異物(予備ﾊﾞﾘ､ｶｽ)</option> -->
        <option value="1030">1030:変形</option>
        <option value="1031">1031:ｱｸ</option>
        <option value="1032">1032:寸法不良</option>
        <!-- <option value="1033">1033:ｱﾊﾞﾀ</option> -->
        <!-- <option value="1034">1034:端子変形</option> -->
        <!-- <option value="1035">1035:界面不良</option> -->
        <!-- <option value="1036">1036:ﾛｸﾛ不良</option> -->
        <option value="1037">1037:一次成形不良</option>
        <option value="1038">1038:汚れ</option>
        <option value="1039">1039:仕上げﾐｽ</option>
        <!-- <option value="1040">1040:ﾌｨﾙﾑ貼りﾐｽ</option> -->
        <!-- <option value="1041">1041:ﾛｯｸｱｳﾄ</option> -->
        <option value="1042">1042:ｼﾙﾊﾞｰ</option>
        <!--<option value="1043">1043:捨てｼｮｯﾄ</option> -->
        <option value="1044">1044:ｺﾝﾍﾞｱ落下</option>
        <option value="1045">1045:BH後不良</option>
        <option value="1046">1046:凸加工不良</option>
        <!--<option value="1047">1047:検査ｻﾝﾌﾟﾙ破棄</option> -->
        <!-- <option value="1048">1048:溶着不良(浮き･段差)</option> -->
        <option value="1062">1062:異物（金属）</option>
        
    </select>
 </div>
 <div class="form-group col-sm-6">
 	<label for="numberdefects7" id="numberdefects7_label"><b>不良数7:</b></label>
 	<input type="number" step="1.0" oninput="validateInput(this)" onchange="changeForm()" class="form-control defect-number" id="numberdefects7" name="numberdefects7" value="<%=numberdefects7%>">
 </div>
</div>
<div class="form-row">
  <div class="form-group col-sm-6">
 	<label for="defectclassificationcode8" id="defectclassificationcode8_label"><b>不良分類コード8:</b></label>
 		<select class="form-control" onchange="changeForm()" name="defectclassificationcode8" id="defectclassificationcode8">
        <option value=""></option>
         <option value="1001">1001:異物(黒･混入･ｱｸﾘﾙ･樹脂ｶｽ)</option>
        <option value="1002">1002:ｼｮｰﾄ</option>
        <option value="1003">1003:ﾃｶﾘ</option>
        <option value="1004">1004:ｷｬﾋﾞﾄﾗﾚ</option>
        <option value="1005">1005:ｷｽﾞ</option>
        <option value="1006">1006:ｳｴﾙﾄﾞ</option>
        <option value="1007">1007:ﾊﾞﾘ</option>
        <option value="1008">1008:ﾜﾚ</option>
        <option value="1009">1009:ﾋｹ</option>
        <!-- <option value="1010">1010:強制廃棄</option> -->
        <option value="1011">1011:ﾌﾗｯｼｭ</option>
        <option value="1012">1012:ｷﾎｳ､ｴｱ</option>
        <!-- <option value="1013">1013:ｺﾞﾑ流れ</option> -->
        <!-- <option value="1014">1014:ｺﾞﾑ付着</option> -->
        <option value="1015">1015:ﾔｹ</option>
        <option value="1016">1016:欠け</option>
        <option value="1017">1017:その他</option>
        <option value="1019">1019:油汚れ･油ｸﾓﾘ表面･裏面</option>
        <option value="1020">1020:ｹﾞｰﾄ凹凸</option>
        <option value="1021">1021:ｶﾞｽｸﾓﾘ</option>
        <option value="1022">1022:ﾑﾗ</option>
        <option value="1023">1023:白化</option>
        <option value="1024">1024:剥離</option>
        <option value="1025">1025:糸引き</option>
        <option value="1026">1026:ﾍｺﾐ</option>
        <!-- <option value="1027">1027:異物(毛)</option> -->
        <!-- <option value="1028">1028:予備に本体材料付着</option> -->
        <!-- <option value="1029">1029:異物(予備ﾊﾞﾘ､ｶｽ)</option> -->
        <option value="1030">1030:変形</option>
        <option value="1031">1031:ｱｸ</option>
        <option value="1032">1032:寸法不良</option>
        <!-- <option value="1033">1033:ｱﾊﾞﾀ</option> -->
        <!-- <option value="1034">1034:端子変形</option> -->
        <!-- <option value="1035">1035:界面不良</option> -->
        <!-- <option value="1036">1036:ﾛｸﾛ不良</option> -->
        <option value="1037">1037:一次成形不良</option>
        <option value="1038">1038:汚れ</option>
        <option value="1039">1039:仕上げﾐｽ</option>
        <!-- <option value="1040">1040:ﾌｨﾙﾑ貼りﾐｽ</option> -->
        <!-- <option value="1041">1041:ﾛｯｸｱｳﾄ</option> -->
        <option value="1042">1042:ｼﾙﾊﾞｰ</option>
        <!--<option value="1043">1043:捨てｼｮｯﾄ</option> -->
        <option value="1044">1044:ｺﾝﾍﾞｱ落下</option>
        <option value="1045">1045:BH後不良</option>
        <option value="1046">1046:凸加工不良</option>
        <!--<option value="1047">1047:検査ｻﾝﾌﾟﾙ破棄</option> -->
        <!-- <option value="1048">1048:溶着不良(浮き･段差)</option> -->
        <option value="1062">1062:異物（金属）</option>
        
    </select>
 </div>
 <div class="form-group col-sm-6">
 	<label for="numberdefects8" id="numberdefects8_label"><b>不良数8:</b></label>
 	<input type="number" step="1.0" oninput="validateInput(this)" onchange="changeForm()" class="form-control defect-number" id="numberdefects8" name="numberdefects8" value="<%=numberdefects8%>">
 </div>
</div>
<div class="form-row">
  <div class="form-group col-sm-6">
 	<label for="defectclassificationcode9" id="defectclassificationcode9_label"><b>不良分類コード9:</b></label>
 		<select class="form-control" onchange="changeForm()" name="defectclassificationcode9" id="defectclassificationcode9">
        <option value=""></option>
        <option value="1001">1001:異物(黒･混入･ｱｸﾘﾙ･樹脂ｶｽ)</option>
        <option value="1002">1002:ｼｮｰﾄ</option>
        <option value="1003">1003:ﾃｶﾘ</option>
        <option value="1004">1004:ｷｬﾋﾞﾄﾗﾚ</option>
        <option value="1005">1005:ｷｽﾞ</option>
        <option value="1006">1006:ｳｴﾙﾄﾞ</option>
        <option value="1007">1007:ﾊﾞﾘ</option>
        <option value="1008">1008:ﾜﾚ</option>
        <option value="1009">1009:ﾋｹ</option>
        <!-- <option value="1010">1010:強制廃棄</option> -->
        <option value="1011">1011:ﾌﾗｯｼｭ</option>
        <option value="1012">1012:ｷﾎｳ､ｴｱ</option>
        <!-- <option value="1013">1013:ｺﾞﾑ流れ</option> -->
        <!-- <option value="1014">1014:ｺﾞﾑ付着</option> -->
        <option value="1015">1015:ﾔｹ</option>
        <option value="1016">1016:欠け</option>
        <option value="1017">1017:その他</option>
        <option value="1019">1019:油汚れ･油ｸﾓﾘ表面･裏面</option>
        <option value="1020">1020:ｹﾞｰﾄ凹凸</option>
        <option value="1021">1021:ｶﾞｽｸﾓﾘ</option>
        <option value="1022">1022:ﾑﾗ</option>
        <option value="1023">1023:白化</option>
        <option value="1024">1024:剥離</option>
        <option value="1025">1025:糸引き</option>
        <option value="1026">1026:ﾍｺﾐ</option>
        <!-- <option value="1027">1027:異物(毛)</option> -->
        <!-- <option value="1028">1028:予備に本体材料付着</option> -->
        <!-- <option value="1029">1029:異物(予備ﾊﾞﾘ､ｶｽ)</option> -->
        <option value="1030">1030:変形</option>
        <option value="1031">1031:ｱｸ</option>
        <option value="1032">1032:寸法不良</option>
        <!-- <option value="1033">1033:ｱﾊﾞﾀ</option> -->
        <!-- <option value="1034">1034:端子変形</option> -->
        <!-- <option value="1035">1035:界面不良</option> -->
        <!-- <option value="1036">1036:ﾛｸﾛ不良</option> -->
        <option value="1037">1037:一次成形不良</option>
        <option value="1038">1038:汚れ</option>
        <option value="1039">1039:仕上げﾐｽ</option>
        <!-- <option value="1040">1040:ﾌｨﾙﾑ貼りﾐｽ</option> -->
        <!-- <option value="1041">1041:ﾛｯｸｱｳﾄ</option> -->
        <option value="1042">1042:ｼﾙﾊﾞｰ</option>
        <!--<option value="1043">1043:捨てｼｮｯﾄ</option> -->
        <option value="1044">1044:ｺﾝﾍﾞｱ落下</option>
        <option value="1045">1045:BH後不良</option>
        <option value="1046">1046:凸加工不良</option>
        <!--<option value="1047">1047:検査ｻﾝﾌﾟﾙ破棄</option> -->
        <!-- <option value="1048">1048:溶着不良(浮き･段差)</option> -->
        <option value="1062">1062:異物（金属）</option>
        
    </select>
 </div>
 <div class="form-group col-sm-6">
 	<label for="numberdefects9" id="numberdefects9_label"><b>不良数9:</b></label>
 	<input type="number" step="1.0" oninput="validateInput(this)" onchange="changeForm()" class="form-control defect-number" id="numberdefects9" name="numberdefects9" value="<%=numberdefects9%>">
 </div>
</div>

<div class="form-row">
  <div class="form-group col-sm-6">
 	<label for="productloss" class="required-label" id="productloss_label"><b>製品ﾛｽ:</b></label>
 	<input type="number" step="1.0" oninput="validateInput(this)" onchange="changeForm()" class="form-control" id="productloss" name="productloss" value="<%=productloss%>"required readonly>
 </div>
 <div class="form-group col-sm-6">
 	<label for="numberdefects" class="required-label" id="numberdefects_label"><b>不良数:</b></label>
 	<input type="number" step="1.0" oninput="validateInput(this)" onchange="changeForm()" class="form-control" id="numberdefects" name="numberdefects" value="<%=numberdefects%>" required readonly>
 </div>
</div>

<div class="form-row">
  <div class="form-group col-sm-6">
   	<label for="totalnumbers" class="required-label" id="totalnumbers_label"><b>合計数:</b></label>
 	<input type="number" step="1.0" oninput="validateInput(this)"onchange="changeForm()" class="form-control" id="totalnumbers" name="totalnumbers" value="<%=totalnumbers%>" required readonly>
 </div>
</div>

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

<!-- 自動で現在の時間帯を選択 -->
window.addEventListener("DOMContentLoaded", function () {
	  const select = document.getElementById("timeslot");
	  const startInput = document.getElementById("starttime");
	  const endInput = document.getElementById("endtime");

	  function updateHiddenInputs() {
	    const [start, end] = select.value.split("|");
	    startInput.value = start;
	    endInput.value = end;
	  }

	  select.addEventListener("change", updateHiddenInputs);

	  // ページ読み込み時に現在時刻に合わせて自動選択
	  const now = new Date();
	  const hour = now.getHours().toString().padStart(2, '0');
	  for (let i = 0; i < select.options.length; i++) {
	    if (select.options[i].value.startsWith(hour + ":")) {
	      select.selectedIndex = i;
	      updateHiddenInputs();  // ← これでhidden要素も更新される
	      break;
	    }
	  }
	});

<!-- 不良分類コード:フォーム送信時に入力フィールドの値を変更 -->
document.addEventListener("DOMContentLoaded", function() {
  // 入力フィールドの要素を取得
  var inputField1 = document.getElementById("defectclassificationcode1");
  var inputField2 = document.getElementById("defectclassificationcode2");
  var inputField3 = document.getElementById("defectclassificationcode3");
  
  // 送信時に値を変更するイベントリスナーを追加
  inputField1.form.addEventListener("submit", function(event) {
    // 値を "1010:強制廃棄" から ":1010" に変更
    inputField1.value = "1010";
  });

  inputField2.form.addEventListener("submit", function(event) {
    // 値を "1043:捨てｼｮｯﾄ"から ":1043" に変更
    inputField2.value = "1043";
  });

  inputField3.form.addEventListener("submit", function(event) {
    // 値を "1047:検査ｻﾝﾌﾟﾙ破棄" から ":1047" に変更
    inputField3.value = "1047";
  });
});

<!-- 不良分類コード4:初期値に基づいて分岐 -->
document.addEventListener('DOMContentLoaded', function () {
	var defectclassificationcode4Value = '<%=defectclassificationcode4%>';
    var selectElement = document.getElementsByName('defectclassificationcode4')[0]; 

    // 初期値が空の場合は何も選択しない
    if (!defectclassificationcode4Value) {
        selectElement.value = '';
    } else {
        // 初期値が存在する場合は対応するオプションを選択
        selectElement.value = defectclassificationcode4Value;
    }
});

<!-- 不良分類コード5:初期値に基づいて分岐 -->
document.addEventListener('DOMContentLoaded', function () {
	var defectclassificationcode5Value = '<%=defectclassificationcode5%>';
    var selectElement = document.getElementsByName('defectclassificationcode5')[0]; 

    // 初期値が空の場合は何も選択しない
    if (!defectclassificationcode5Value) {
        selectElement.value = '';
    } else {
        // 初期値が存在する場合は対応するオプションを選択
        selectElement.value = defectclassificationcode5Value;
    }
});

<!-- 不良分類コード6:初期値に基づいて分岐 -->
document.addEventListener('DOMContentLoaded', function () {
	var defectclassificationcode6Value = '<%=defectclassificationcode6%>';
    var selectElement = document.getElementsByName('defectclassificationcode6')[0]; 

    // 初期値が空の場合は何も選択しない
    if (!defectclassificationcode6Value) {
        selectElement.value = '';
    } else {
        // 初期値が存在する場合は対応するオプションを選択
        selectElement.value = defectclassificationcode6Value;
    }
});

<!-- 不良分類コード7:初期値に基づいて分岐 -->
document.addEventListener('DOMContentLoaded', function () {
	var defectclassificationcode7Value = '<%=defectclassificationcode7%>';
    var selectElement = document.getElementsByName('defectclassificationcode7')[0]; 

    // 初期値が空の場合は何も選択しない
    if (!defectclassificationcode7Value) {
        selectElement.value = '';
    } else {
        // 初期値が存在する場合は対応するオプションを選択
        selectElement.value = defectclassificationcode7Value;
    }
});

<!-- 不良分類コード8:初期値に基づいて分岐 -->
document.addEventListener('DOMContentLoaded', function () {
	var defectclassificationcode8Value = '<%=defectclassificationcode8%>';
    var selectElement = document.getElementsByName('defectclassificationcode8')[0]; 

    // 初期値が空の場合は何も選択しない
    if (!defectclassificationcode8Value) {
        selectElement.value = '';
    } else {
        // 初期値が存在する場合は対応するオプションを選択
        selectElement.value = defectclassificationcode8Value;
    }
});

<!-- 不良分類コード9:初期値に基づいて分岐 -->
document.addEventListener('DOMContentLoaded', function () {
	var defectclassificationcode9Value = '<%=defectclassificationcode9%>';
    var selectElement = document.getElementsByName('defectclassificationcode9')[0]; 

    // 初期値が空の場合は何も選択しない
    if (!defectclassificationcode9Value) {
        selectElement.value = '';
    } else {
        // 初期値が存在する場合は対応するオプションを選択
        selectElement.value = defectclassificationcode9Value;
    }
});

<!-- 不良分類コード4 & 不良数4:入力制御 -->
document.addEventListener('DOMContentLoaded', function () {
    // 不良分類コード4と不良数4の初期値を取得
    var defectClassificationCode4Select = document.getElementsByName('defectclassificationcode4')[0];
    var numberDefects4Input = document.getElementById('numberdefects4');

    // 不良分類コード4が変更されたときのイベントリスナーを追加
    defectClassificationCode4Select.addEventListener('input', function () {
        // 不良分類コード4の選択値を取得
        var selectedDefectClassificationCode4 = defectClassificationCode4Select.value;

        // 不良分類コード4が選択された場合、関連する不良数4の入力を必須にする
        if (selectedDefectClassificationCode4) {
            numberDefects4Input.required = true;
        } else {
            // 不良分類コード4が未選択になった場合、関連する不良数4の入力を必須解除
            numberDefects4Input.required = false;
        }
    });

    // 不良数4が変更されたときのイベントリスナーを追加
    numberDefects4Input.addEventListener('input', function () {
        // 不良数4の入力値を取得
        var inputNumberDefects4 = numberDefects4Input.value;

        // 不良数4が入力された場合、関連する不良分類コード4の選択を必須にする
        if (inputNumberDefects4) {
            defectClassificationCode4Select.required = true;
        } else {
            // 不良数4が未入力になった場合、関連する不良分類コード4の選択を必須解除
            defectClassificationCode4Select.required = false;
        }
    });

    // 初期値が存在する場合は初回チェックを行う
    if (defectClassificationCode4Select.value) {
        numberDefects4Input.required = true;
    }

    if (numberDefects4Input.value) {
        defectClassificationCode4Select.required = true;
    }
});

<!-- 不良分類コード5 & 不良数5:入力制御 -->
document.addEventListener('DOMContentLoaded', function () {
    // 不良分類コード5と不良数5の初期値を取得
    var defectClassificationCode5Select = document.getElementsByName('defectclassificationcode5')[0];
    var numberDefects5Input = document.getElementById('numberdefects5');

    // 不良分類コード5が変更されたときのイベントリスナーを追加
    defectClassificationCode5Select.addEventListener('input', function () {
        // 不良分類コード5の選択値を取得
        var selectedDefectClassificationCode5 = defectClassificationCode5Select.value;

        // 不良分類コード5が選択された場合、関連する不良数5の入力を必須にする
        if (selectedDefectClassificationCode5) {
            numberDefects5Input.required = true;
        } else {
            // 不良分類コード5が未選択になった場合、関連する不良数5の入力を必須解除
            numberDefects5Input.required = false;
        }
    });

    // 不良数5が変更されたときのイベントリスナーを追加
    numberDefects5Input.addEventListener('input', function () {
        // 不良数5の入力値を取得
        var inputNumberDefects5 = numberDefects5Input.value;

        // 不良数5が入力された場合、関連する不良分類コード5の選択を必須にする
        if (inputNumberDefects5) {
            defectClassificationCode5Select.required = true;
        } else {
            // 不良数5が未入力になった場合、関連する不良分類コード5の選択を必須解除
            defectClassificationCode5Select.required = false;
        }
    });

    // 初期値が存在する場合は初回チェックを行う
    if (defectClassificationCode5Select.value) {
        numberDefects5Input.required = true;
    }

    if (numberDefects5Input.value) {
        defectClassificationCode5Select.required = true;
    }
});

<!-- 不良分類コード6 & 不良数6:入力制御 -->
document.addEventListener('DOMContentLoaded', function () {
    // 不良分類コード6と不良数6の初期値を取得
    var defectClassificationCode6Select = document.getElementsByName('defectclassificationcode6')[0];
    var numberDefects6Input = document.getElementById('numberdefects6');

    // 不良分類コード6が変更されたときのイベントリスナーを追加
    defectClassificationCode6Select.addEventListener('input', function () {
        // 不良分類コード6の選択値を取得
        var selectedDefectClassificationCode6 = defectClassificationCode6Select.value;

        // 不良分類コード6が選択された場合、関連する不良数6の入力を必須にする
        if (selectedDefectClassificationCode6) {
            numberDefects6Input.required = true;
        } else {
            // 不良分類コード6が未選択になった場合、関連する不良数6の入力を必須解除
            numberDefects6Input.required = false;
        }
    });

    // 不良数6が変更されたときのイベントリスナーを追加
    numberDefects6Input.addEventListener('input', function () {
        // 不良数6の入力値を取得
        var inputNumberDefects6 = numberDefects6Input.value;

        // 不良数6が入力された場合、関連する不良分類コード6の選択を必須にする
        if (inputNumberDefects6) {
            defectClassificationCode6Select.required = true;
        } else {
            // 不良数6が未入力になった場合、関連する不良分類コード6の選択を必須解除
            defectClassificationCode6Select.required = false;
        }
    });

    // 初期値が存在する場合は初回チェックを行う
    if (defectClassificationCode6Select.value) {
        numberDefects6Input.required = true;
    }

    if (numberDefects6Input.value) {
        defectClassificationCode6Select.required = true;
    }
});

<!-- 不良分類コード7 & 不良数7:入力制御 -->
document.addEventListener('DOMContentLoaded', function () {
    // 不良分類コード7と不良数7の初期値を取得
    var defectClassificationCode7Select = document.getElementsByName('defectclassificationcode7')[0];
    var numberDefects7Input = document.getElementById('numberdefects7');

    // 不良分類コード7が変更されたときのイベントリスナーを追加
    defectClassificationCode7Select.addEventListener('input', function () {
        // 不良分類コード7の選択値を取得
        var selectedDefectClassificationCode7 = defectClassificationCode7Select.value;

        // 不良分類コード7が選択された場合、関連する不良数7の入力を必須にする
        if (selectedDefectClassificationCode7) {
            numberDefects7Input.required = true;
        } else {
            // 不良分類コード7が未選択になった場合、関連する不良数7の入力を必須解除
            numberDefects7Input.required = false;
        }
    });

    // 不良数7が変更されたときのイベントリスナーを追加
    numberDefects7Input.addEventListener('input', function () {
        // 不良数7の入力値を取得
        var inputNumberDefects7 = numberDefects7Input.value;

        // 不良数7が入力された場合、関連する不良分類コード7の選択を必須にする
        if (inputNumberDefects7) {
            defectClassificationCode7Select.required = true;
        } else {
            // 不良数7が未入力になった場合、関連する不良分類コード7の選択を必須解除
            defectClassificationCode7Select.required = false;
        }
    });

    // 初期値が存在する場合は初回チェックを行う
    if (defectClassificationCode7Select.value) {
        numberDefects7Input.required = true;
    }

    if (numberDefects7Input.value) {
        defectClassificationCode7Select.required = true;
    }
});

<!-- 不良分類コード8 & 不良数8:入力制御 -->
document.addEventListener('DOMContentLoaded', function () {
    // 不良分類コード8と不良数8の初期値を取得
    var defectClassificationCode8Select = document.getElementsByName('defectclassificationcode8')[0];
    var numberDefects8Input = document.getElementById('numberdefects8');

    // 不良分類コード8が変更されたときのイベントリスナーを追加
    defectClassificationCode8Select.addEventListener('input', function () {
        // 不良分類コード8の選択値を取得
        var selectedDefectClassificationCode8 = defectClassificationCode8Select.value;

        // 不良分類コード8が選択された場合、関連する不良数8の入力を必須にする
        if (selectedDefectClassificationCode8) {
            numberDefects8Input.required = true;
        } else {
            // 不良分類コード8が未選択になった場合、関連する不良数8の入力を必須解除
            numberDefects8Input.required = false;
        }
    });

    // 不良数8が変更されたときのイベントリスナーを追加
    numberDefects8Input.addEventListener('input', function () {
        // 不良数8の入力値を取得
        var inputNumberDefects8 = numberDefects8Input.value;

        // 不良数8が入力された場合、関連する不良分類コード8の選択を必須にする
        if (inputNumberDefects8) {
            defectClassificationCode8Select.required = true;
        } else {
            // 不良数8が未入力になった場合、関連する不良分類コード8の選択を必須解除
            defectClassificationCode8Select.required = false;
        }
    });

    // 初期値が存在する場合は初回チェックを行う
    if (defectClassificationCode8Select.value) {
        numberDefects8Input.required = true;
    }

    if (numberDefects8Input.value) {
        defectClassificationCode8Select.required = true;
    }
});

<!-- 不良分類コード9 & 不良数9:入力制御 -->
document.addEventListener('DOMContentLoaded', function () {
    // 不良分類コード9と不良数9の初期値を取得
    var defectClassificationCode9Select = document.getElementsByName('defectclassificationcode9')[0];
    var numberDefects9Input = document.getElementById('numberdefects9');

    // 不良分類コード9が変更されたときのイベントリスナーを追加
    defectClassificationCode9Select.addEventListener('input', function () {
        // 不良分類コード9の選択値を取得
        var selectedDefectClassificationCode9 = defectClassificationCode9Select.value;

        // 不良分類コード9が選択された場合、関連する不良数9の入力を必須にする
        if (selectedDefectClassificationCode9) {
            numberDefects9Input.required = true;
        } else {
            // 不良分類コード9が未選択になった場合、関連する不良数9の入力を必須解除
            numberDefects9Input.required = false;
        }
    });

    // 不良数9が変更されたときのイベントリスナーを追加
    numberDefects9Input.addEventListener('input', function () {
        // 不良数9の入力値を取得
        var inputNumberDefects9 = numberDefects9Input.value;

        // 不良数9が入力された場合、関連する不良分類コード9の選択を必須にする
        if (inputNumberDefects9) {
            defectClassificationCode9Select.required = true;
        } else {
            // 不良数9が未入力になった場合、関連する不良分類コード9の選択を必須解除
            defectClassificationCode9Select.required = false;
        }
    });

    // 初期値が存在する場合は初回チェックを行う
    if (defectClassificationCode9Select.value) {
        numberDefects9Input.required = true;
    }

    if (numberDefects9Input.value) {
        defectClassificationCode9Select.required = true;
    }
});

// 重複を防ぐための関数
function preventDuplicate(selection) {
    // 選択された値
    var selectedValue = selection.value;
    // 他のセレクトボックスを取得
    var selects = document.querySelectorAll('select');
    // ループして選択された値と重複するかチェック
    for (var i = 0; i < selects.length; i++) {
        // 自身以外のセレクトボックスをチェック
        if (selects[i] !== selection && selects[i].value === selectedValue) {
            alert("同じ不良分類コードが複数選択されています。重複を避けてください。");
            // 選択を解除する
            selection.value = "";
            return;
        }
    }
}

// defectclassificationcode4〜9 の各フィールドに「変更イベントリスナー」を追加する
for (var i = 4; i <= 9; i++) {
    // 各要素のIDを取得
    var element = document.getElementById("defectclassificationcode" + i);

    // 要素が存在する場合のみイベントリスナーを追加（null対策）
    if (element) {
        element.addEventListener('change', function () {
            // 変更された要素を preventDuplicate 関数に渡して重複チェックを行う
            preventDuplicate(this);
        });
    }
}

<!-- 不良数1から9までのフィールドに入力があると自動的に合計値が計算され、不良数フィールドに反映 -->
document.addEventListener("DOMContentLoaded", function () {

    // 不良数1～3の合計を「製品ﾛｽ」フィールドに反映する関数
    function calculateProductLoss() {
        var total = 0;
        for (var i = 1; i <= 3; i++) {
            // 各入力フィールドから値を取得し、数値に変換
            var val = parseInt(document.getElementById("numberdefects" + i).value, 10);
            if (!isNaN(val)) {
                total += val; // 合計に加算
            }
        }
        // 合計を「productloss」フィールドにセット
        document.getElementById("productloss").value = total;
    }

    // 不良数4～9の合計を「不良数」フィールドに反映する関数
    function calculateDefectTotal() {
        var total = 0;
        for (var i = 4; i <= 9; i++) {
            // 各入力フィールドから値を取得し、数値に変換
            var val = parseInt(document.getElementById("numberdefects" + i).value, 10);
            if (!isNaN(val)) {
                total += val; // 合計に加算
            }
        }
        // 合計を「numberdefects」フィールドにセット
        document.getElementById("numberdefects").value = total;
    }

    // 不良数1～3の各フィールドに入力イベントリスナーを設定
    for (var i = 1; i <= 3; i++) {
        document.getElementById("numberdefects" + i).addEventListener("input", calculateProductLoss);
    }

    // 不良数4～9の各フィールドに入力イベントリスナーを設定
    for (var i = 4; i <= 9; i++) {
        document.getElementById("numberdefects" + i).addEventListener("input", calculateDefectTotal);
    }
});

<!-- 製品ロス,不良数,合計数 フィールドに入力があると自動的に合計値が計算され、合計数フィールドに反映 -->
document.addEventListener("DOMContentLoaded", function () {

    // 各フィールドの値を合計して「totalnumbers」に反映する関数
    function calculateTotalNumbers() {
        var total = 0;
        
        for (var i = 1; i <= 9; i++) {
            // 各入力フィールドから値を取得し、数値に変換
            var val = parseInt(document.getElementById("numberdefects" + i).value, 10);
            if (!isNaN(val)) {
                total += val; // 合計に加算
            }
        }
        
        // 「numbernodefectiveproducts」の値を取得し、数値に変換
        var numbernodefectiveproductsval = parseInt(document.getElementById("numbernodefectiveproducts").value, 10);
        if (!isNaN(numbernodefectiveproductsval)) {
            total += numbernodefectiveproductsval; // 合計に加算
        }

        // 合計値を「totalnumbers」フィールドに設定
        document.getElementById("totalnumbers").value = total;
    }
    
	// 不良数1～9の各フィールドに入力イベントリスナーを設定
	for (var i = 1; i <= 9; i++) {
    	document.getElementById("numberdefects" + i).addEventListener("input", calculateTotalNumbers);
	}
    // 各フィールドに「入力イベント」があったときに合計を再計算
    document.getElementById("numbernodefectiveproducts").addEventListener("input", calculateTotalNumbers);
    
});

<!-- disabled 属性を解除してフォームを送信 -->
//ボタンがクリックされたときに実行される関数
function submitForm() {
// disabled属性を解除する
document.getElementById('defectclassificationcode1').removeAttribute('disabled');
document.getElementById('defectclassificationcode2').removeAttribute('disabled');
document.getElementById('defectclassificationcode3').removeAttribute('disabled');
document.getElementById('productloss').removeAttribute('disabled');
document.getElementById('numberdefects').removeAttribute('disabled');
document.getElementById('totalnumbers').removeAttribute('disabled');

// フォームを送信する
document.getElementById('myForm').submit();
}

<!-- 時間帯表示変更による表示変更 -->
document.addEventListener("DOMContentLoaded", function () {
  const timeslotSelect = document.getElementById("timeslot");
  const form = document.getElementById("myForm");
  const startInput = document.getElementById("starttime");
  const endInput = document.getElementById("endtime");
  const prevStartInput = document.getElementById("prevstarttime");
  const prevEndInput = document.getElementById("prevendtime");
  const baseworkinfoInput = document.getElementById("baseworkinfo_id");

  if (!form || !timeslotSelect || !startInput || !endInput || !baseworkinfoInput) {
    console.error("必要な要素が取得できませんでした");
    return;
  }

  let previousValue = timeslotSelect.value;
  let previousStart = null;
  let previousEnd = null;

  if (previousValue) {
    [previousStart, previousEnd] = previousValue.split("|");
    prevStartInput.value = previousStart;
    prevEndInput.value = previousEnd;
    startInput.value = previousStart;
    endInput.value = previousEnd;
  }

  timeslotSelect.addEventListener("change", function () {
    const newValue = timeslotSelect.value;
    if (newValue === previousValue) return;

    const [newStart, newEnd] = newValue.split("|");

    prevStartInput.value = previousStart;
    prevEndInput.value = previousEnd;

    startInput.value = newStart;
    endInput.value = newEnd;

    previousStart = newStart;
    previousEnd = newEnd;
    previousValue = newValue;

    const formData = new URLSearchParams(new FormData(form));
    formData.append("action", "changeTime");

    fetch(form.action, {
      method: 'POST',
      body: formData,
      headers: { 'Content-Type': 'application/x-www-form-urlencoded' }
    })
    .then(res => res.json())
    .then(data => {
      const setVal = (id, val) => {
        const el = document.getElementById(id);
        if (el) el.value = val ?? "";
      };

      // 通常フィールド
      setVal("achinemoldtrouble", data.achinemoldtrouble);
      setVal("breaktime", data.breaktime);
      setVal("workmantime", data.workmantime);
      setVal("machinetime", data.machinetime);
      setVal("defectclassificationcode1", data.defectclassificationcode1);
      setVal("numberdefects1", data.numberdefects1);
      setVal("defectclassificationcode2", data.defectclassificationcode2);
      setVal("numberdefects2", data.numberdefects2);
      setVal("defectclassificationcode3", data.defectclassificationcode3);
      setVal("numberdefects3", data.numberdefects3);
      setVal("defectclassificationcode4", data.defectclassificationcode4);
      setVal("numberdefects4", data.numberdefects4);
      setVal("defectclassificationcode5", data.defectclassificationcode5);
      setVal("numberdefects5", data.numberdefects5);
      setVal("defectclassificationcode6", data.defectclassificationcode6);
      setVal("numberdefects6", data.numberdefects6);
      setVal("defectclassificationcode7", data.defectclassificationcode7);
      setVal("numberdefects7", data.numberdefects7);
      setVal("defectclassificationcode8", data.defectclassificationcode8);
      setVal("numberdefects8", data.numberdefects8);
      setVal("defectclassificationcode9", data.defectclassificationcode9);
      setVal("numberdefects9", data.numberdefects9);
      setVal("productloss", data.productloss);
      setVal("numberdefects", data.numberdefects);
      setVal("numbernodefectiveproducts", data.numbernodefectiveproducts);
      setVal("totalnumbers", data.totalnumbers);
      setVal("sparepartnumber1", data.sparepartnumber1);
      setVal("sparepartnumber2", data.sparepartnumber2);
      setVal("sparepartnumber3", data.sparepartnumber3);
      setVal("sparenumberdefects1", data.sparenumberdefects1);
      setVal("sparenumberdefects2", data.sparenumberdefects2);
      setVal("sparenumberdefects3", data.sparenumberdefects3);

      // _R付きフィールド
      setVal("workmantime_R", data.workmantime_R);
      setVal("machinetime_R", data.machinetime_R);
      setVal("defectclassificationcode1_R", data.defectclassificationcode1_R);
      setVal("numberdefects1_R", data.numberdefects1_R);
      setVal("defectclassificationcode2_R", data.defectclassificationcode2_R);
      setVal("numberdefects2_R", data.numberdefects2_R);
      setVal("defectclassificationcode3_R", data.defectclassificationcode3_R);
      setVal("numberdefects3_R", data.numberdefects3_R);
      setVal("defectclassificationcode4_R", data.defectclassificationcode4_R);
      setVal("numberdefects4_R", data.numberdefects4_R);
      setVal("defectclassificationcode5_R", data.defectclassificationcode5_R);
      setVal("numberdefects5_R", data.numberdefects5_R);
      setVal("defectclassificationcode6_R", data.defectclassificationcode6_R);
      setVal("numberdefects6_R", data.numberdefects6_R);
      setVal("defectclassificationcode7_R", data.defectclassificationcode7_R);
      setVal("numberdefects7_R", data.numberdefects7_R);
      setVal("defectclassificationcode8_R", data.defectclassificationcode8_R);
      setVal("numberdefects8_R", data.numberdefects8_R);
      setVal("defectclassificationcode9_R", data.defectclassificationcode9_R);
      setVal("numberdefects9_R", data.numberdefects9_R);
      setVal("productloss_R", data.productloss_R);
      setVal("numberdefects_R", data.numberdefects_R);
      setVal("numbernodefectiveproducts_R", data.numbernodefectiveproducts_R);
      setVal("totalnumbers_R", data.totalnumbers_R);
      setVal("sparepartnumber1_R", data.sparepartnumber1_R);
      setVal("sparepartnumber2_R", data.sparepartnumber2_R);
      setVal("sparepartnumber3_R", data.sparepartnumber3_R);
      setVal("sparenumberdefects1_R", data.sparenumberdefects1_R);
      setVal("sparenumberdefects2_R", data.sparenumberdefects2_R);
      setVal("sparenumberdefects3_R", data.sparenumberdefects3_R);

      console.log("全フィールドの画面反映完了");
    })
    .catch(err => {
      console.error("通信エラー", err);
    });
  });
});

// idや時間が変わったらAjaxでサーバーにリクエスト
function changeForm() {
  const form = document.getElementById("myForm");
  const formData = new URLSearchParams(new FormData(form));
  formData.append("action", "changeForm"); // actionを明示的に付ける

  fetch('HourlyWorkForm?action=changeForm', {
	    method: 'POST',
	    body: formData
	})
	.then(response => {
	    if (!response.ok) {
	        throw new Error("サーバーエラー: " + response.status);
	    }
	    return response.json();
	})
	.then(data => {
	    if (data.status === "success") {
	        console.log("更新成功");
	    } else {
	        console.warn("更新失敗", data);
	    }
	})
	.catch(error => {
	    console.error("通信エラー", error);
	});

}

<!-- ベトナム語と日本語切替 -->
function toggleLanguage() {

	// 手配番号_ラベルの翻訳変換
	var arrangementnumber_label = document.getElementById("arrangementnumber_label");
	if (arrangementnumber_label.textContent === "手配番号：") {
		arrangementnumber_label.textContent = "Số đơn hàng:";
		arrangementnumber_label.style.fontWeight = "bold";
	} else {
		arrangementnumber_label.textContent = "手配番号：";
		arrangementnumber_label.style.fontWeight = "bold";
	}
	
	// 品番_ラベルの翻訳変換
	var partnumber_label = document.getElementById("partnumber_label");
	if (partnumber_label.textContent === "品番：") {
		partnumber_label.textContent = "Mã số sản phẩm:";
		partnumber_label.style.fontWeight = "bold";
	} else {
		partnumber_label.textContent = "品番：";
		partnumber_label.style.fontWeight = "bold";
	}
	
	// メッセージ_ラベルの翻訳変換
	var msg_label = document.getElementById("msg_label");
	if (msg_label.textContent === "の実績入力をしてください。") {
		msg_label.textContent = "Vui lòng nhập thành tích của bạn.";
		msg_label.style.fontWeight = "bold";
	} else {
		msg_label.textContent = "の実績入力をしてください。";
		msg_label.style.fontWeight = "bold";
	}
	
	// 時間帯_ラベルの翻訳変換
	var timeslot_label = document.getElementById("timeslot_label");
	if (timeslot_label.textContent === "時間帯:") {
		timeslot_label.textContent = "Múi giờ:";
		timeslot_label.style.fontWeight = "bold";
	} else {
		timeslot_label.textContent = "時間帯:";
		timeslot_label.style.fontWeight = "bold";
	}
	
	// トラブル時間_ラベルの翻訳変換
	var achinemoldtrouble_label = document.getElementById("achinemoldtrouble_label");
	if (achinemoldtrouble_label.textContent === "ﾄﾗﾌﾞﾙ時間:") {
		achinemoldtrouble_label.textContent = "Thời gian rắc rối:";
		achinemoldtrouble_label.style.fontWeight = "bold";
	} else {
		achinemoldtrouble_label.textContent = "ﾄﾗﾌﾞﾙ時間:";
		achinemoldtrouble_label.style.fontWeight = "bold";
	}

	// 休憩時間_ラベルの翻訳変換
	var breaktime_label = document.getElementById("breaktime_label");
	if (breaktime_label.textContent === "休憩時間:") {
		breaktime_label.textContent = "Giờ nghỉ giải lao:";
		breaktime_label.style.fontWeight = "bold";
	} else {
		breaktime_label.textContent = "休憩時間:";
		breaktime_label.style.fontWeight = "bold";
	}	

    // 作業工数_ラベルの翻訳変換
    var workmantime_label = document.getElementById("workmantime_label");
    if (workmantime_label.textContent === "作業工数: ") {
    	workmantime_label.textContent = "Giờ làm việc:";
    	workmantime_label.style.fontWeight = "bold";
    } else {
    	workmantime_label.textContent = "作業工数: ";
    	workmantime_label.style.fontWeight = "bold";
    }
 
    // 機械時間_ラベルの翻訳変換
    var machinetime_label = document.getElementById("machinetime_label");
    if (machinetime_label.textContent === "機械時間:") {
	  	machinetime_label.textContent = "Thời gian máy làm việc:";
	  	machinetime_label.style.fontWeight = "bold";
    } else {
	  	machinetime_label.textContent = "機械時間:";
	  	machinetime_label.style.fontWeight = "bold";
    }
    
    // 良品数_ラベルの翻訳変換
    var numbernodefectiveproducts_label = document.getElementById("numbernodefectiveproducts_label");
    if (numbernodefectiveproducts_label.textContent === "良品数:　 ") {
    	numbernodefectiveproducts_label.textContent = "Số hàng tốt:";
    	numbernodefectiveproducts_label.style.fontWeight = "bold";
    } else {
    	numbernodefectiveproducts_label.textContent = "良品数:　 ";
    	numbernodefectiveproducts_label.style.fontWeight = "bold";
    }

 	// 不良分類コード1_ラベルの翻訳変換
    var defectclassificationcode1_label = document.getElementById("defectclassificationcode1_label");
    if (defectclassificationcode1_label && defectclassificationcode1_label.textContent === "不良分類コード1:") {
    	defectclassificationcode1_label.textContent = "Mã phân loại hàng lỗi 1:";
    	defectclassificationcode1_label.style.fontWeight = "bold";
    } else if (defectclassificationcode1_label) {
    	defectclassificationcode1_label.textContent = "不良分類コード1:";
    	defectclassificationcode1_label.style.fontWeight = "bold";
    }

    var numberdefects1_label = document.getElementById("numberdefects1_label");
    if (numberdefects1_label && numberdefects1_label.textContent === "不良数1:") {
    	numberdefects1_label.textContent = "Số hàng lỗi 1:";
    	numberdefects1_label.style.fontWeight = "bold";
    } else if (numberdefects1_label) {
    	numberdefects1_label.textContent = "不良数1:";
    	numberdefects1_label.style.fontWeight = "bold";
    }

    // 不良分類コード2_ラベルの翻訳変換
    var defectclassificationcode2_label = document.getElementById("defectclassificationcode2_label");
    if (defectclassificationcode2_label && defectclassificationcode2_label.textContent === "不良分類コード2:") {
    	defectclassificationcode2_label.textContent = "Mã phân loại hàng lỗi 2:";
    	defectclassificationcode2_label.style.fontWeight = "bold";
    } else if (defectclassificationcode2_label) {
    	defectclassificationcode2_label.textContent = "不良分類コード2:";
    	defectclassificationcode2_label.style.fontWeight = "bold";
    }

    var numberdefects2_label = document.getElementById("numberdefects2_label");
    if (numberdefects2_label && numberdefects2_label.textContent === "不良数2:") {
    	numberdefects2_label.textContent = "Số hàng lỗi 2:";
    	numberdefects2_label.style.fontWeight = "bold";
    } else if (numberdefects2_label) {
    	numberdefects2_label.textContent = "不良数2:";
    	numberdefects2_label.style.fontWeight = "bold";
    }

    // 不良分類コード3_ラベルの翻訳変換
    var defectclassificationcode3_label = document.getElementById("defectclassificationcode3_label");
    if (defectclassificationcode3_label && defectclassificationcode3_label.textContent === "不良分類コード3:") {
    	defectclassificationcode3_label.textContent = "Mã phân loại hàng lỗi 3:";
    	defectclassificationcode3_label.style.fontWeight = "bold";
    } else if (defectclassificationcode3_label) {
    	defectclassificationcode3_label.textContent = "不良分類コード3:";
    	defectclassificationcode3_label.style.fontWeight = "bold";
    }

    var numberdefects3_label = document.getElementById("numberdefects3_label");
    if (numberdefects3_label && numberdefects3_label.textContent === "不良数3:") {
    	numberdefects3_label.textContent = "Số hàng lỗi 3:";
    	numberdefects3_label.style.fontWeight = "bold";
    } else if (numberdefects3_label) {
    	numberdefects3_label.textContent = "不良数3:";
    	numberdefects3_label.style.fontWeight = "bold";
    }

    // 不良分類コード4_ラベルの翻訳変換
    var defectclassificationcode4_label = document.getElementById("defectclassificationcode4_label");
    if (defectclassificationcode4_label && defectclassificationcode4_label.textContent === "不良分類コード4:") {
    	defectclassificationcode4_label.textContent = "Mã phân loại hàng lỗi 4:";
    	defectclassificationcode4_label.style.fontWeight = "bold";
    } else if (defectclassificationcode4_label) {
    	defectclassificationcode4_label.textContent = "不良分類コード4:";
    	defectclassificationcode4_label.style.fontWeight = "bold";
    }

    var numberdefects4_label = document.getElementById("numberdefects4_label");
    if (numberdefects4_label && numberdefects4_label.textContent === "不良数4:") {
    	numberdefects4_label.textContent = "Số hàng lỗi 4:";
    	numberdefects4_label.style.fontWeight = "bold";
    } else if (numberdefects4_label) {
    	numberdefects4_label.textContent = "不良数4:";
    	numberdefects4_label.style.fontWeight = "bold";
    }

    // 不良分類コード5_ラベルの翻訳変換
    var defectclassificationcode5_label = document.getElementById("defectclassificationcode5_label");
    if (defectclassificationcode5_label && defectclassificationcode5_label.textContent === "不良分類コード5:") {
    	defectclassificationcode5_label.textContent = "Mã phân loại hàng lỗi 5:";
    	defectclassificationcode5_label.style.fontWeight = "bold";
    } else if (defectclassificationcode5_label) {
    	defectclassificationcode5_label.textContent = "不良分類コード5:";
    	defectclassificationcode5_label.style.fontWeight = "bold";
    }

    var numberdefects5_label = document.getElementById("numberdefects5_label");
    if (numberdefects5_label && numberdefects5_label.textContent === "不良数5:") {
    	numberdefects5_label.textContent = "Số hàng lỗi 5:";
    	numberdefects5_label.style.fontWeight = "bold";
    } else if (numberdefects5_label) {
    	numberdefects5_label.textContent = "不良数5:";
    	numberdefects5_label.style.fontWeight = "bold";
    }

    // 不良分類コード6_ラベルの翻訳変換
    var defectclassificationcode6_label = document.getElementById("defectclassificationcode6_label");
    if (defectclassificationcode6_label && defectclassificationcode6_label.textContent === "不良分類コード6:") {
    	defectclassificationcode6_label.textContent = "Mã phân loại hàng lỗi 6:";
    	defectclassificationcode6_label.style.fontWeight = "bold";
    } else if (defectclassificationcode6_label) {
    	defectclassificationcode6_label.textContent = "不良分類コード6:";
    	defectclassificationcode6_label.style.fontWeight = "bold";
    }

    var numberdefects6_label = document.getElementById("numberdefects6_label");
    if (numberdefects6_label && numberdefects6_label.textContent === "不良数6:") {
    	numberdefects6_label.textContent = "Số hàng lỗi 6:";
    	numberdefects6_label.style.fontWeight = "bold";
    } else if (numberdefects6_label) {
    	numberdefects6_label.textContent = "不良数6:";
    	numberdefects6_label.style.fontWeight = "bold";
    }

    // 不良分類コード7_ラベルの翻訳変換
    var defectclassificationcode7_label = document.getElementById("defectclassificationcode7_label");
    if (defectclassificationcode7_label && defectclassificationcode7_label.textContent === "不良分類コード7:") {
    	defectclassificationcode7_label.textContent = "Mã phân loại hàng lỗi 7:";
    	defectclassificationcode7_label.style.fontWeight = "bold";
    } else if (defectclassificationcode7_label) {
    	defectclassificationcode7_label.textContent = "不良分類コード7:";
    	defectclassificationcode7_label.style.fontWeight = "bold";
    }

    var numberdefects7_label = document.getElementById("numberdefects7_label");
    if (numberdefects7_label && numberdefects7_label.textContent === "不良数7:") {
    	numberdefects7_label.textContent = "Số hàng lỗi 7:";
    	numberdefects7_label.style.fontWeight = "bold";
    } else if (numberdefects7_label) {
    	numberdefects7_label.textContent = "不良数7:";
    	numberdefects7_label.style.fontWeight = "bold";
    }

    // 不良分類コード8_ラベルの翻訳変換
    var defectclassificationcode8_label = document.getElementById("defectclassificationcode8_label");
    if (defectclassificationcode8_label && defectclassificationcode8_label.textContent === "不良分類コード8:") {
    	defectclassificationcode8_label.textContent = "Mã phân loại hàng lỗi 8:";
    	defectclassificationcode8_label.style.fontWeight = "bold";
    } else if (defectclassificationcode8_label) {
    	defectclassificationcode8_label.textContent = "不良分類コード8:";
    	defectclassificationcode8_label.style.fontWeight = "bold";
    }

    var numberdefects8_label = document.getElementById("numberdefects8_label");
    if (numberdefects8_label && numberdefects8_label.textContent === "不良数8:") {
    	numberdefects8_label.textContent = "Số hàng lỗi 8:";
    	numberdefects8_label.style.fontWeight = "bold";
    } else if (numberdefects8_label) {
    	numberdefects8_label.textContent = "不良数8:";
    	numberdefects8_label.style.fontWeight = "bold";
    }

    // 不良分類コード9_ラベルの翻訳変換
    var defectclassificationcode9_label = document.getElementById("defectclassificationcode9_label");
    if (defectclassificationcode9_label && defectclassificationcode9_label.textContent === "不良分類コード9:") {
    	defectclassificationcode9_label.textContent = "Mã phân loại hàng lỗi 9:";
    	defectclassificationcode9_label.style.fontWeight = "bold";
    } else if (defectclassificationcode9_label) {
    	defectclassificationcode9_label.textContent = "不良分類コード9:";
    	defectclassificationcode9_label.style.fontWeight = "bold";
    }

    var numberdefects9_label = document.getElementById("numberdefects9_label");
    if (numberdefects9_label && numberdefects9_label.textContent === "不良数9:") {
    	numberdefects9_label.textContent = "Số hàng lỗi 9:";
    	numberdefects9_label.style.fontWeight = "bold";
    } else if (numberdefects9_label) {
    	numberdefects9_label.textContent = "不良数9:";
    	numberdefects9_label.style.fontWeight = "bold";
    }

	// 製品ﾛｽ_ラベルの翻訳変換
	var productloss_label = document.getElementById("productloss_label");
	if (productloss_label.textContent === "製品ﾛｽ:") {
		productloss_label.textContent = "Mất sản phẩm:";
		productloss_label.style.fontWeight = "bold";
	} else {
		productloss_label.textContent = "製品ﾛｽ:";
		productloss_label.style.fontWeight = "bold";
	}

	// 不良数_ラベルの翻訳変換
	var numberdefects_label = document.getElementById("numberdefects_label");
	if (numberdefects_label.textContent === "不良数:") {
		numberdefects_label.textContent = "Số lượng lỗi:";
		numberdefects_label.style.fontWeight = "bold";
	} else {
		numberdefects_label.textContent = "不良数:";
		numberdefects_label.style.fontWeight = "bold";
	}
	
	// 合計数_ラベルの翻訳変換
	var totalnumbers_label = document.getElementById("totalnumbers_label");
	if (totalnumbers_label.textContent === "合計数:") {
		totalnumbers_label.textContent = "Tổng số:";
		totalnumbers_label.style.fontWeight = "bold";
	} else {
		totalnumbers_label.textContent = "合計数:";
		totalnumbers_label.style.fontWeight = "bold";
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
