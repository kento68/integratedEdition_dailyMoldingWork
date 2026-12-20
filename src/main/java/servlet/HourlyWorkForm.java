package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;

import javax.naming.NamingException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import dao.BaseWorkDAO;
import dao.HourlyWorkDAO;
import model.BaseWorkInfo;
import model.HourlyWorkInfo;
import model.User;

@WebServlet("/HourlyWorkForm")
public class HourlyWorkForm extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// HourlyWorkDAOとBaseWorkDAOのインスタンスを生成（DB操作用）
		HourlyWorkDAO hourlyworkdao=new HourlyWorkDAO();
		BaseWorkDAO basewordao=new BaseWorkDAO();
		
		HourlyWorkInfo hourlyworkinfo = new HourlyWorkInfo();
		
		String action=request.getParameter("action");
		String starttimeStr = request.getParameter("starttime");
		String endtimeStr = request.getParameter("endtime");
		
		System.out.println("DEBUG: doGet action   = " + action);
		
	    // 現在時刻の取得
        LocalTime now = LocalTime.now();
	    int currentHour = now.getHour();
	    
	    LocalTime starttime = LocalTime.of(currentHour, 0);
	    LocalTime endtime = starttime.plusHours(1);
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("H:mm");
	    
	    if (starttimeStr != null && endtimeStr != null) {
	        starttime = starttimeStr.equals("24:00") ? LocalTime.MIDNIGHT : LocalTime.parse(starttimeStr, formatter);
	        endtime = endtimeStr.equals("24:00") ? LocalTime.MIDNIGHT : LocalTime.parse(endtimeStr, formatter);
	    }

		// "update" アクションの場合の処理
		if(action != null && action.equals("update")){
			
			// 指定されたIDに対応するBaseWorkInfoを取得
			// 取得したBaseWorkInfoをリクエストスコープに保存
			BaseWorkInfo baseworkinfo=basewordao.findOne(Integer.parseInt(request.getParameter("id")));
			request.setAttribute("baseworkinfo", baseworkinfo);
			
			// 同じIDを使ってHourlyWorkInfoも取得
			// 取得したHourlyWorkInfoをリクエストスコープに保存
			int baseworkinfo_id = Integer.parseInt(request.getParameter("id"));
			hourlyworkinfo = hourlyworkdao.findOne(baseworkinfo_id, starttime, endtime, hourlyworkinfo);

			// 現在の時間を取得しデータベース上にカラムが存在するか確認
			try {
				System.out.println("RUN  : TimeZoneInitial実行");
				hourlyworkdao.TimeZoneInitial(baseworkinfo_id, starttime, endtime, hourlyworkinfo);
				System.out.println("RUN  : TimeZonefindOne実行");
				hourlyworkdao.TimeZonefindOne(baseworkinfo_id, starttime, endtime, hourlyworkinfo);
				
			} catch (SQLException | NamingException e) {
				e.printStackTrace();
			}

			request.setAttribute("baseworkinfo", baseworkinfo);
			request.setAttribute("hourlyworkinfo", hourlyworkinfo);
			request.setAttribute("msg", "項目を編集してください。");
		}
		// すべてのHourlyWorkInfoを取得し、リクエストスコープに保存
		List<HourlyWorkInfo> hourlyworklist = hourlyworkdao.findAll();
		request.setAttribute("hourlyworklist", hourlyworklist);

		// すべてのBaseWorkInfoも取得し、リクエストスコープに保存
		List<BaseWorkInfo> baseworklist = basewordao.findAll();
		request.setAttribute("baseworklist", baseworklist);
		
	    // セッションスコープからユーザー情報を取得
	    HttpSession session = request.getSession();
	    User loginUser = (User) session.getAttribute("loginUser");
	   
	    // フォワード
	    RequestDispatcher rd= request.getRequestDispatcher("/WEB-INF/view/hourlyworkform.jsp");
	    rd.forward(request, response);
	    	
	    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    request.setCharacterEncoding("UTF-8");
	    response.setContentType("application/json;charset=UTF-8");

	    HourlyWorkDAO hourlyworkdao = new HourlyWorkDAO();
	    HourlyWorkInfo hourlyworkinfo = new HourlyWorkInfo();

	    String action = request.getParameter("action");

	    String id = request.getParameter("id");
	    String baseworkinfo_id = request.getParameter("baseworkinfo_id");
	    String starttimeStr = request.getParameter("starttime");
	    String endtimeStr = request.getParameter("endtime");
	    
        System.out.println("DEBUG: doPost action   = " + action);

	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("H:mm");
	    
	    LocalTime starttime = null;
	    LocalTime endtime = null;
	    
	    

	    if (starttimeStr != null && endtimeStr != null) {
	        starttime = starttimeStr.equals("24:00") ? LocalTime.MIDNIGHT : LocalTime.parse(starttimeStr, formatter);
	        endtime = endtimeStr.equals("24:00") ? LocalTime.MIDNIGHT : LocalTime.parse(endtimeStr, formatter);
	    }
	    
	        // パラメータをすべて取得（文字列）
	        String achinemoldtrouble = request.getParameter("achinemoldtrouble");
	        String breaktime = request.getParameter("breaktime");
	        String workmantime = request.getParameter("workmantime");
	        String machinetime = request.getParameter("machinetime");

	        String defectclassificationcode1 = request.getParameter("defectclassificationcode1");
	        String numberdefects1 = request.getParameter("numberdefects1");
	        String defectclassificationcode2 = request.getParameter("defectclassificationcode2");
	        String numberdefects2 = request.getParameter("numberdefects2");
	        String defectclassificationcode3 = request.getParameter("defectclassificationcode3");
	        String numberdefects3 = request.getParameter("numberdefects3");
	        String defectclassificationcode4 = request.getParameter("defectclassificationcode4");
	        String numberdefects4 = request.getParameter("numberdefects4");
	        String defectclassificationcode5 = request.getParameter("defectclassificationcode5");
	        String numberdefects5 = request.getParameter("numberdefects5");
	        String defectclassificationcode6 = request.getParameter("defectclassificationcode6");
	        String numberdefects6 = request.getParameter("numberdefects6");
	        String defectclassificationcode7 = request.getParameter("defectclassificationcode7");
	        String numberdefects7 = request.getParameter("numberdefects7");
	        String defectclassificationcode8 = request.getParameter("defectclassificationcode8");
	        String numberdefects8 = request.getParameter("numberdefects8");
	        String defectclassificationcode9 = request.getParameter("defectclassificationcode9");
	        String numberdefects9 = request.getParameter("numberdefects9");

	        String productloss = request.getParameter("productloss");
	        String numberdefects = request.getParameter("numberdefects");
	        String numbernodefectiveproducts = request.getParameter("numbernodefectiveproducts");
	        String totalnumbers = request.getParameter("totalnumbers");

	        String sparepartnumber1 = request.getParameter("sparepartnumber1");
	        String sparepartnumber2 = request.getParameter("sparepartnumber2");
	        String sparepartnumber3 = request.getParameter("sparepartnumber3");
	        String sparenumberdefects1 = request.getParameter("sparenumberdefects1");
	        String sparenumberdefects2 = request.getParameter("sparenumberdefects2");
	        String sparenumberdefects3 = request.getParameter("sparenumberdefects3");

	        // 右側（_R付き）パラメータも同様に取得
	        String workmantime_R = request.getParameter("workmantime_R");
	        String machinetime_R = request.getParameter("machinetime_R");
	        String defectclassificationcode1_R = request.getParameter("defectclassificationcode1_R");
	        String numberdefects1_R = request.getParameter("numberdefects1_R");
	        String defectclassificationcode2_R = request.getParameter("defectclassificationcode2_R");
	        String numberdefects2_R = request.getParameter("numberdefects2_R");
	        String defectclassificationcode3_R = request.getParameter("defectclassificationcode3_R");
	        String numberdefects3_R = request.getParameter("numberdefects3_R");
	        String defectclassificationcode4_R = request.getParameter("defectclassificationcode4_R");
	        String numberdefects4_R = request.getParameter("numberdefects4_R");
	        String defectclassificationcode5_R = request.getParameter("defectclassificationcode5_R");
	        String numberdefects5_R = request.getParameter("numberdefects5_R");
	        String defectclassificationcode6_R = request.getParameter("defectclassificationcode6_R");
	        String numberdefects6_R = request.getParameter("numberdefects6_R");
	        String defectclassificationcode7_R = request.getParameter("defectclassificationcode7_R");
	        String numberdefects7_R = request.getParameter("numberdefects7_R");
	        String defectclassificationcode8_R = request.getParameter("defectclassificationcode8_R");
	        String numberdefects8_R = request.getParameter("numberdefects8_R");
	        String defectclassificationcode9_R = request.getParameter("defectclassificationcode9_R");
	        String numberdefects9_R = request.getParameter("numberdefects9_R");

	        String productloss_R = request.getParameter("productloss_R");
	        String numberdefects_R = request.getParameter("numberdefects_R");
	        String numbernodefectiveproducts_R = request.getParameter("numbernodefectiveproducts_R");
	        String totalnumbers_R = request.getParameter("totalnumbers_R");

	        String sparepartnumber1_R = request.getParameter("sparepartnumber1_R");
	        String sparepartnumber2_R = request.getParameter("sparepartnumber2_R");
	        String sparepartnumber3_R = request.getParameter("sparepartnumber3_R");
	        String sparenumberdefects1_R = request.getParameter("sparenumberdefects1_R");
	        String sparenumberdefects2_R = request.getParameter("sparenumberdefects2_R");
	        String sparenumberdefects3_R = request.getParameter("sparenumberdefects3_R");

	        // setterにセット（数値はparseし、nullチェック必須）
	        hourlyworkinfo.setStarttime(starttime);
	        hourlyworkinfo.setEndtime(endtime);
	        hourlyworkinfo.setBaseworkinfo_id(baseworkinfo_id != null && !baseworkinfo_id.isEmpty() ? Integer.parseInt(baseworkinfo_id) : null);

	        hourlyworkinfo.setAchinemoldtrouble(parseFloatSafe(achinemoldtrouble));
	        hourlyworkinfo.setBreaktime(parseFloatSafe(breaktime));
	        hourlyworkinfo.setWorkmantime(parseFloatSafe(workmantime));
	        hourlyworkinfo.setMachinetime(parseFloatSafe(machinetime));

	        hourlyworkinfo.setDefectclassificationcode1(defectclassificationcode1);
	        hourlyworkinfo.setNumberdefects1(parseIntSafe(numberdefects1));
	        hourlyworkinfo.setDefectclassificationcode2(defectclassificationcode2);
	        hourlyworkinfo.setNumberdefects2(parseIntSafe(numberdefects2));
	        hourlyworkinfo.setDefectclassificationcode3(defectclassificationcode3);
	        hourlyworkinfo.setNumberdefects3(parseIntSafe(numberdefects3));
	        hourlyworkinfo.setDefectclassificationcode4(defectclassificationcode4);
	        hourlyworkinfo.setNumberdefects4(numberdefects4);
	        hourlyworkinfo.setDefectclassificationcode5(defectclassificationcode5);
	        hourlyworkinfo.setNumberdefects5(numberdefects5);
	        hourlyworkinfo.setDefectclassificationcode6(defectclassificationcode6);
	        hourlyworkinfo.setNumberdefects6(numberdefects6);
	        hourlyworkinfo.setDefectclassificationcode7(defectclassificationcode7);
	        hourlyworkinfo.setNumberdefects7(numberdefects7);
	        hourlyworkinfo.setDefectclassificationcode8(defectclassificationcode8);
	        hourlyworkinfo.setNumberdefects8(numberdefects8);
	        hourlyworkinfo.setDefectclassificationcode9(defectclassificationcode9);
	        hourlyworkinfo.setNumberdefects9(numberdefects9);

	        hourlyworkinfo.setProductloss(parseIntSafe(productloss));
	        hourlyworkinfo.setNumberdefects(parseIntSafe(numberdefects));
	        hourlyworkinfo.setNumbernodefectiveproducts(parseIntSafe(numbernodefectiveproducts));
	        hourlyworkinfo.setTotalnumbers(parseIntSafe(totalnumbers));

	        hourlyworkinfo.setSparepartnumber1(sparepartnumber1);
	        hourlyworkinfo.setSparepartnumber2(sparepartnumber2);
	        hourlyworkinfo.setSparepartnumber3(sparepartnumber3);
	        hourlyworkinfo.setSparenumberdefects1(sparenumberdefects1);
	        hourlyworkinfo.setSparenumberdefects2(sparenumberdefects2);
	        hourlyworkinfo.setSparenumberdefects3(sparenumberdefects3);

	        // 右側データ（_R）
	        hourlyworkinfo.setWorkmantime_R(parseFloatSafe(workmantime_R));
	        hourlyworkinfo.setMachinetime_R(parseFloatSafe(machinetime_R));

	        hourlyworkinfo.setDefectclassificationcode1_R(defectclassificationcode1_R);
	        hourlyworkinfo.setNumberdefects1_R(parseIntSafe(numberdefects1_R));
	        hourlyworkinfo.setDefectclassificationcode2_R(defectclassificationcode2_R);
	        hourlyworkinfo.setNumberdefects2_R(parseIntSafe(numberdefects2_R));
	        hourlyworkinfo.setDefectclassificationcode3_R(defectclassificationcode3_R);
	        hourlyworkinfo.setNumberdefects3_R(parseIntSafe(numberdefects3_R));
	        hourlyworkinfo.setDefectclassificationcode4_R(defectclassificationcode4_R);
	        hourlyworkinfo.setNumberdefects4_R(numberdefects4_R);
	        hourlyworkinfo.setDefectclassificationcode5_R(defectclassificationcode5_R);
	        hourlyworkinfo.setNumberdefects5_R(numberdefects5_R);
	        hourlyworkinfo.setDefectclassificationcode6_R(defectclassificationcode6_R);
	        hourlyworkinfo.setNumberdefects6_R(numberdefects6_R);
	        hourlyworkinfo.setDefectclassificationcode7_R(defectclassificationcode7_R);
	        hourlyworkinfo.setNumberdefects7_R(numberdefects7_R);
	        hourlyworkinfo.setDefectclassificationcode8_R(defectclassificationcode8_R);
	        hourlyworkinfo.setNumberdefects8_R(numberdefects8_R);
	        hourlyworkinfo.setDefectclassificationcode9_R(defectclassificationcode9_R);
	        hourlyworkinfo.setNumberdefects9_R(numberdefects9_R);

	        hourlyworkinfo.setProductloss_R(parseIntSafe(productloss_R));
	        hourlyworkinfo.setNumberdefects_R(parseIntSafe(numberdefects_R));
	        hourlyworkinfo.setNumbernodefectiveproducts_R(parseIntSafe(numbernodefectiveproducts_R));
	        hourlyworkinfo.setTotalnumbers_R(parseIntSafe(totalnumbers_R));

	        hourlyworkinfo.setSparepartnumber1_R(sparepartnumber1_R);
	        hourlyworkinfo.setSparepartnumber2_R(sparepartnumber2_R);
	        hourlyworkinfo.setSparepartnumber3_R(sparepartnumber3_R);
	        hourlyworkinfo.setSparenumberdefects1_R(sparenumberdefects1_R);
	        hourlyworkinfo.setSparenumberdefects2_R(sparenumberdefects2_R);
	        hourlyworkinfo.setSparenumberdefects3_R(sparenumberdefects3_R);
	        
	        if ("changeTime".equals(action)) {

	            String prevStartTimeStr = request.getParameter("prevstarttime");
	            String prevEndTimeStr = request.getParameter("prevendtime");

	            LocalTime prevStarttime = null, prevEndtime = null;
	            
	            if (starttimeStr != null && endtimeStr != null) {
	                starttime = starttimeStr.equals("24:00") ? LocalTime.MIDNIGHT : LocalTime.parse(starttimeStr, formatter);
	                endtime = endtimeStr.equals("24:00") ? LocalTime.MIDNIGHT : LocalTime.parse(endtimeStr, formatter);
	            }

	            if (prevStartTimeStr != null && !prevStartTimeStr.isEmpty() &&
	            	    prevEndTimeStr != null && !prevEndTimeStr.isEmpty()) {
	            	
	            	System.out.println("DEBUG: if = true");
	            	    
	            	    prevStarttime = prevStartTimeStr.equals("24:00") ? LocalTime.MIDNIGHT : LocalTime.parse(prevStartTimeStr, formatter);
	            	    prevEndtime = prevEndTimeStr.equals("24:00") ? LocalTime.MIDNIGHT : LocalTime.parse(prevEndTimeStr, formatter);

	            } else {
	        		
	            	System.out.println("DEBUG: if = else");
	            	
	            	// 現在時刻の取得
	            	LocalTime now = LocalTime.now();
	            	int currentHour = now.getHour();

	            	LocalTime nowstarttime = LocalTime.of(currentHour, 0);
	            	LocalTime nowendtime = nowstarttime.plusHours(1);

	            	prevStarttime = nowstarttime;
	            	prevEndtime = nowendtime;
	            }

	            if (starttime == null || endtime == null || baseworkinfo_id == null) {
	                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
	                return;
	            }

	            if (prevStarttime != null && prevEndtime != null &&
	                prevStarttime.equals(starttime) && prevEndtime.equals(endtime)) {
	                response.setStatus(HttpServletResponse.SC_NO_CONTENT);
	                return;
	            }

	            try {
	            	
	                System.out.println("RUN  : TimeZoneSwitching実行");
	                hourlyworkdao.TimeZoneSwitching(Integer.parseInt(baseworkinfo_id), prevStarttime, prevEndtime, hourlyworkinfo);

	                System.out.println("RUN  : TimeZonefindOne実行");
	                HourlyWorkInfo updatedInfo = hourlyworkdao.TimeZonefindOne(Integer.parseInt(baseworkinfo_id), starttime, endtime, hourlyworkinfo);

	                if (updatedInfo != null) {
	                    System.out.println("RUN  : From実行");
	                    hourlyworkinfo.copyFrom(updatedInfo);
	                }

	                response.setContentType("application/json; charset=UTF-8");
	                ObjectMapper mapper = new ObjectMapper();
	                mapper.registerModule(new JavaTimeModule());
	                String json = mapper.writeValueAsString(hourlyworkinfo);
	                response.getWriter().print(json);
	                return;

	            } catch (Exception e) {
	                e.printStackTrace();
	                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
	                response.setContentType("application/json; charset=UTF-8");
	                response.getWriter().print("{\"error\":\"サーバーエラーが発生しました\"}");
	            }
	        }
	        
	        if ("changeForm".equals(action)) {
	            try {
	                HourlyWorkDAO dao = new HourlyWorkDAO();
	                boolean result = dao.updateOne(hourlyworkinfo);

	                response.setContentType("application/json;charset=UTF-8");

	                if (result) {
	                    // 成功レスポンスを返す（必要なら hourlyworkinfo を JSON にして返してもOK）
	                	System.out.println("RUN  : changeForm実行");
	                    String json = new com.google.gson.Gson().toJson(Collections.singletonMap("status", "success"));
	                    response.getWriter().write(json);
	                } else {
	                	response.getWriter().print("{\"error\":\"サーバーエラーが発生しました\"}");
	                }
	            } catch (Exception e) {
	                e.printStackTrace();
	                response.setContentType("application/json;charset=UTF-8");
	                response.getWriter().print("{\"error\":\"サーバーエラーが発生しました\"}");
	            }
	        }
	      }

	// 便利メソッド：Floatのparse（null・空文字対応）
	private Float parseFloatSafe(String s) {
	    try {
	        if (s == null || s.isEmpty()) return null;
	        return Float.parseFloat(s);
	    } catch (NumberFormatException e) {
	        return null;
	    }
	}

	// 便利メソッド：Integerのparse（null・空文字対応）
	private Integer parseIntSafe(String s) {
	    try {
	        if (s == null || s.isEmpty()) return null;
	        return Integer.parseInt(s);
	    } catch (NumberFormatException e) {
	        return null;
	    }
	}

}