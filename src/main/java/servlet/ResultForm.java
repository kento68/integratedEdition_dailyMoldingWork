package servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.BaseWorkDAO;
import dao.ResultDAO;
import model.BaseWorkInfo;
import model.ResultInfo;
import model.User;

@WebServlet("/ResultForm")
public class ResultForm extends HttpServlet {
	private static final long serialVersionUID = 1L;
	BaseWorkDAO basewordao = new BaseWorkDAO();
	ResultDAO resultdao = new ResultDAO();

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getParameter("action");
		System.out.println("DEBUG: doGet action = " + action);
		
		ResultInfo resultinfo = new ResultInfo();

		try {
			HttpSession session = request.getSession();
			User loginUser = (User) session.getAttribute("loginUser");

			if (action != null && action.equals("result")) {
				// 結果の集計およびINSERT/UPDATE処理を実行
				System.out.println("RUN  : upsertResultInfo実行");
				int baseworkinfoId = Integer.parseInt(request.getParameter("id"));
				resultdao.upsertResultInfo(baseworkinfoId);

				request.setAttribute("msg", "結果表示");
			} else if (action != null && action.equals("result2")) {
				// 今後の拡張用。現時点では未実装。
			}

		} catch (Exception e) {
			e.printStackTrace();

			// エラーメッセージを設定して、空リストを渡してJSP側エラー回避
			request.setAttribute("errorMessage", "予期しないエラーが発生しました。管理者に連絡してください。");
			request.setAttribute("list", new ArrayList<ResultInfo>());
		}
		
		// 指定されたIDに対応するBaseWorkInfoを取得
		// 取得したBaseWorkInfoをリクエストスコープに保存
		BaseWorkInfo baseworkinfo=basewordao.findOne(Integer.parseInt(request.getParameter("id")));
		request.setAttribute("baseworkinfo", baseworkinfo);
					
		// 同じIDを使ってResultInfoも取得
		// 取得したResultInfoをリクエストスコープに保存
		int baseworkinfo_id = Integer.parseInt(request.getParameter("id"));
		resultinfo = resultdao.findOne(baseworkinfo_id,resultinfo);
		
		request.setAttribute("baseworkinfo", baseworkinfo);
		request.setAttribute("resultinfo", resultinfo);

		// すべての結果情報を取得してJSPに渡す
		List<ResultInfo> resultlist = resultdao.findAll();
		request.setAttribute("resultlist", resultlist);

		// すべての作業情報を取得してJSPに渡す
		List<BaseWorkInfo> baseworklist = basewordao.findAll();
		request.setAttribute("baseworklist", baseworklist);

		// JSPへフォワード
		RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/view/resultform.jsp");
		rd.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ResultDAO resultdao = new ResultDAO();
		BaseWorkDAO basewordao = new BaseWorkDAO();
		
	    request.setCharacterEncoding("UTF-8");
	    response.setContentType("application/json;charset=UTF-8");

	 // パラメータをすべて取得（文字列）
	    String id=request.getParameter("id");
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

		
	    String baseworkinfo_id = request.getParameter("baseworkinfo_id");
		if(baseworkinfo_id != null){
			resultdao.updateOne(new ResultInfo(Integer.parseInt(id),Integer.parseInt(baseworkinfo_id),Float.parseFloat(achinemoldtrouble),Float.parseFloat(breaktime),
					Float.parseFloat(workmantime),Float.parseFloat(machinetime),
					defectclassificationcode1,Integer.parseInt(numberdefects1),defectclassificationcode2,Integer.parseInt(numberdefects2),
					defectclassificationcode3,Integer.parseInt(numberdefects3),defectclassificationcode4,numberdefects4,
					defectclassificationcode5,numberdefects5,defectclassificationcode6,numberdefects6,
					defectclassificationcode7,numberdefects7,defectclassificationcode8,numberdefects8,
					defectclassificationcode9,numberdefects9,
					Integer.parseInt(productloss),Integer.parseInt(numberdefects),Integer.parseInt(numbernodefectiveproducts),Integer.parseInt(totalnumbers),
					sparepartnumber1,sparepartnumber2,sparepartnumber3,
					sparenumberdefects1,sparenumberdefects2,sparenumberdefects3,
					Float.parseFloat(workmantime_R),Float.parseFloat(machinetime_R),
					defectclassificationcode1_R,Integer.parseInt(numberdefects1_R),defectclassificationcode2_R,Integer.parseInt(numberdefects2_R),
					defectclassificationcode3_R,Integer.parseInt(numberdefects3_R),defectclassificationcode4_R,numberdefects4_R,
					defectclassificationcode5_R,numberdefects5_R,defectclassificationcode6_R,numberdefects6_R,
					defectclassificationcode7_R,numberdefects7_R,defectclassificationcode8_R,numberdefects8_R,
					defectclassificationcode9_R,numberdefects9_R,
					Integer.parseInt(productloss_R),Integer.parseInt(numberdefects_R),Integer.parseInt(numbernodefectiveproducts_R),Integer.parseInt(totalnumbers_R),
					sparepartnumber1_R,sparepartnumber2_R,sparepartnumber3_R,
					sparenumberdefects1_R,sparenumberdefects2_R,sparenumberdefects3_R));
				request.setAttribute("msg","1件更新しました。");
			}
		
		List<BaseWorkInfo> list=basewordao.findAll();
		request.setAttribute("list", list);

	    // セッションスコープからユーザー情報を取得
	    HttpSession session = request.getSession();
	    User loginUser = (User) session.getAttribute("loginUser");
	   
		// JSPへフォワード
		RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/view/baseworklist.jsp");
		rd.forward(request, response);
	}
}