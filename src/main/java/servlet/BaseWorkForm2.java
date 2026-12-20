package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.google.gson.Gson;

import dao.BacklogDAO;
import dao.BaseWorkDAO;
import model.BaseWorkInfo;
import model.User;

@WebServlet("/BaseWorkForm2")
public class BaseWorkForm2 extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		BaseWorkDAO dao=new BaseWorkDAO();
		String action=request.getParameter("action");
		if(action != null && action.equals("update")){
			BaseWorkInfo baseworkinfo=dao.findOne(Integer.parseInt(request.getParameter("id")));
			request.setAttribute("baseworkinfo", baseworkinfo);
			request.setAttribute("msg", "項目を編集してください。");
		}
		List<BaseWorkInfo> list=dao.findAll();
		request.setAttribute("list", list);

	    // セッションスコープからユーザー情報を取得
	    HttpSession session = request.getSession();
	    User loginUser = (User) session.getAttribute("loginUser");
	   
	    // フォワード
	    RequestDispatcher rd= request.getRequestDispatcher("/WEB-INF/view/baseworkform2.jsp");
	    rd.forward(request, response);
	    	
	    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		BacklogDAO dao2 = new BacklogDAO(); // ✅ `BacklogDAO` を使用
		
	    request.setCharacterEncoding("UTF-8");
	    response.setContentType("application/json;charset=UTF-8");

		String arrangementnumber = request.getParameter("arrangementnumber");
		String partnumber = request.getParameter("partnumber");
		
	    String arrangementnumber_R = request.getParameter("arrangementnumber_R");
		String partnumber_R = request.getParameter("partnumber_R");
		
	    System.out.println("Received arrangementnumber via POST: " + arrangementnumber);
	    
	    if (arrangementnumber != null && !arrangementnumber.isEmpty() && partnumber == null) {
	        try {
	            // データベースから品番を取得
	            List<BaseWorkInfo> baseworkinfoList = dao2.selectPartnumber(arrangementnumber);

	            // レスポンスのコンテンツタイプを設定
	            response.setContentType("application/json;charset=UTF-8");

	            try (PrintWriter out = response.getWriter()) {
	                if (baseworkinfoList == null || baseworkinfoList.isEmpty()) {
	                    response.setStatus(HttpServletResponse.SC_NOT_FOUND); // 404エラー
	                    out.write("{\"error\":\"品番リストが見つかりませんでした。\"}");
	                    
	                } else {
	                    String json = new Gson().toJson(baseworkinfoList);
	                    System.out.println("取得したデータ (JSON変換後): " + json); // ログで確認
	                    out.write(json);
	                }
	                out.flush();
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
	            response.setContentType("application/json;charset=UTF-8");

	            try (PrintWriter out = response.getWriter()) {
	                out.write("{\"error\":\"サーバーでエラーが発生しました。詳細: " + e.getMessage() + "\"}");
	                out.flush();
	            }
	        }
	    }
	    if (arrangementnumber_R != null && !arrangementnumber_R.isEmpty() && partnumber_R == null) {
	        try {
	            // データベースから品番を取得
	            List<BaseWorkInfo> baseworkinfoList = dao2.selectPartnumber_R(arrangementnumber_R);

	            // レスポンスのコンテンツタイプを設定
	            response.setContentType("application/json;charset=UTF-8");

	            try (PrintWriter out = response.getWriter()) {
	                if (baseworkinfoList == null || baseworkinfoList.isEmpty()) {
	                    response.setStatus(HttpServletResponse.SC_NOT_FOUND); // 404エラー
	                    out.write("{\"error\":\"品番リストが見つかりませんでした。\"}");
	                    
	                } else {
	                    String json = new Gson().toJson(baseworkinfoList);
	                    System.out.println("取得したデータ (JSON変換後): " + json); // ログで確認
	                    out.write(json);
	                }
	                out.flush();
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
	            response.setContentType("application/json;charset=UTF-8");

	            try (PrintWriter out = response.getWriter()) {
	                out.write("{\"error\":\"サーバーでエラーが発生しました。詳細: " + e.getMessage() + "\"}");
	                out.flush();
	            }
	        }
	    }
	    

	    String flag = request.getParameter("flag");
	    String status = request.getParameter("status");
		String partname = request.getParameter("partname");
		String workperformancedate = request.getParameter("workperformancedate");
		String workmannumber = request.getParameter("workmannumber"); 
		String workinghours = request.getParameter("workinghours");
		String machinecode = request.getParameter("machinecode");
		String materialgrade = request.getParameter("materialgrade");
		String materiallot = request.getParameter("materiallot");
		String crushingmaterial = request.getParameter("crushingmaterial");
		String numberofstartingshots = request.getParameter("numberofstartingshots");
		String numberofcompletedshots = request.getParameter("numberofcompletedshots");
		String differenceinnumberofshots = request.getParameter("differenceinnumberofshots");
		String remarks = request.getParameter("remarks");

		BaseWorkDAO dao=new BaseWorkDAO();
		String id=request.getParameter("id");
		if(id != null){
			dao.updateOne(new BaseWorkInfo(Integer.parseInt(id),Integer.parseInt(flag),status,partname,workperformancedate,
					Integer.parseInt(workmannumber),workinghours,machinecode,materialgrade,materiallot,crushingmaterial,
					Integer.parseInt(numberofstartingshots),Integer.parseInt(numberofcompletedshots),
					Integer.parseInt(differenceinnumberofshots),remarks,Integer.parseInt(arrangementnumber),partnumber,
					Integer.parseInt(arrangementnumber_R),partnumber_R));
			request.setAttribute("msg","1件更新しました。");
				
		}else{
			BaseWorkInfo baseworkinfo = new BaseWorkInfo(
					Integer.parseInt(flag), status, partname, workperformancedate,
					Integer.parseInt(workmannumber), workinghours, machinecode, materialgrade, materiallot, crushingmaterial,
					Integer.parseInt(numberofstartingshots), Integer.parseInt(numberofcompletedshots),
					Integer.parseInt(differenceinnumberofshots), remarks,
					Integer.parseInt(arrangementnumber), partnumber,
					Integer.parseInt(arrangementnumber_R), partnumber_R
				);

				dao.insertOneWithChildren(baseworkinfo);
				System.out.println("insertOneWithChildren "); // ログで確認
				request.setAttribute("msg", "1件登録しました。");
		}
	}

}