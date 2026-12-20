package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.naming.NamingException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.BaseWorkDAO;
import model.BaseWorkInfo;
import model.User;

@WebServlet("/BaseWorkList")
public class BaseWorkList extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private BaseWorkDAO dao = new BaseWorkDAO();
  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getParameter("action");
		
		System.out.println("DEBUG  : doGetaction = " + action);
		
		List<BaseWorkInfo> list = dao.findAll();

		try {
		    // セッションからログインユーザーを取得
		    HttpSession session = request.getSession();
		    User loginUser = (User) session.getAttribute("loginUser");
                
			if(action != null && action.equals("download")){
				System.out.println("RUN  : downloadOne実行");
				dao.downloadOne(Integer.parseInt(request.getParameter("id")));
				request.setAttribute("msg", "選択項目をダウンロードしました。");
			}else if(action != null && action.equals("download2")){
				System.out.println("RUN  : downloadOne_L実行");
				dao.downloadOne_L(Integer.parseInt(request.getParameter("id")));
				request.setAttribute("msg", "選択項目をダウンロードしました。");
				
				System.out.println("RUN  : downloadOne_R実行");
				dao.downloadOne_R(Integer.parseInt(request.getParameter("id")));
				request.setAttribute("msg", "選択項目をダウンロードしました。");
			}

		} catch (Exception e) {
		    e.printStackTrace();
		    request.setAttribute("errorMessage", "予期しないエラーが発生しました。管理者に連絡してください。");
		    request.setAttribute("list", new ArrayList<BaseWorkInfo>());
		}
		
		request.setAttribute("list", list);
		RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/view/baseworklist.jsp");
		rd.forward(request, response);
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    // DAOのインスタンスを生成
	    BaseWorkDAO dao = new BaseWorkDAO();

	    // JSPに渡すデフォルトの画面パス
	    String jspPath = "/WEB-INF/view/baseworklist.jsp";

	    // リクエストパラメータを取得
	    String action = request.getParameter("action");
	    String[] selectedIds = request.getParameterValues("selectedIds");
	    String searchKeyword = request.getParameter("searchKeyword");
	    
	    System.out.println("DEBUG  : doPostaction = " + action);

	    try {
	        // 「新規作成」画面へ遷移
	        if ("baseworkform".equals(action)) {
	            List<BaseWorkInfo> list = dao.findAll(); // 全件取得
	            request.setAttribute("list", list);      // JSPにデータ渡す
	            jspPath = "/WEB-INF/view/baseworkform.jsp"; // 遷移先を変更
	            request.getRequestDispatcher(jspPath).forward(request, response); // フォワードして処理終了
	            return;
	        }

	        // 複数件選択された場合の処理（削除またはCSV出力）
	        if (selectedIds != null && selectedIds.length > 0) {
	            if ("deleteSelected".equals(action)) {
	                System.out.println("RUN  : 一括削除処理開始");
	                for (String idStr : selectedIds) {
	                    try {
	                        int baseId = Integer.parseInt(idStr);
	                        System.out.println("RUN  : 対象baseId = " + baseId);

	                        // 子テーブルから先に削除（外部キー制約回避のため）
	                        System.out.println("RUN  : deleteAsPlusInfoOne実行");
	                        dao.deleteAsPlusInfoOne(baseId);
	                        System.out.println("RUN  : deleteHourlyWorkInfoOne実行");
	                        dao.deleteHourlyWorkInfoOne(baseId);
	                        System.out.println("RUN  : deleteResultInfoOne実行");
	                        dao.deleteResultInfoOne(baseId);

	                        // 最後に親テーブル削除
	                        System.out.println("RUN  : deleteOne実行");
	                        dao.deleteOne(baseId);

	                    } catch (NumberFormatException e) {
	                        System.err.println("ERROR : ID変換エラー = " + idStr);
	                    } catch (Exception e) {
	                        System.err.println("ERROR : 削除中に例外発生 = " + e.getMessage());
	                    }
	                }

	                // 最新のリストを再取得してJSPに渡す
	                List<BaseWorkInfo> list = dao.findAll();
	                request.setAttribute("list", list);

	                // 完了メッセージを設定
	                request.setAttribute("msg", selectedIds.length + "件削除しました。");
         
	            } else if ("downloadSelected".equals(action)) {
		        	System.out.println("RUN  : downloadSelected実行");
		            for (String id : selectedIds) {
		                int flag = Integer.parseInt(request.getParameter("flag_" + id)); // フラグを取得
		                
		                if (flag == 1) {
		                    // フラグが1の場合の処理
		                    try {
								try {
									System.out.println("RUN  : downloadOne実行");
									dao.downloadOne(Integer.parseInt(id));
								} catch (NamingException e) {
									e.printStackTrace();
								}
							} catch (NumberFormatException | SQLException e) {
								e.printStackTrace();
							} // IDに基づいてダウンロード
		                } else if (flag == 2) {
		                    // フラグが2の場合の処理
		                    try {
								try {
									System.out.println("RUN  : downloadOne_L実行");
									dao.downloadOne_L(Integer.parseInt(id));
								} catch (NamingException e) {
									e.printStackTrace();
								}
							} catch (NumberFormatException | SQLException e) {
								e.printStackTrace();
							} // IDに基づいてダウンロード
		                    try {
								try {
									System.out.println("RUN  : downloadOne_R実行");
									dao.downloadOne_R(Integer.parseInt(id));
								} catch (NamingException e) {
									e.printStackTrace();
								}
							} catch (NumberFormatException | SQLException e) {
								e.printStackTrace();
							} // IDに基づいてダウンロード
		                }

		            }
		            request.setAttribute("msg", selectedIds.length + "件ダウンロードしました。");

		            // CSVダウンロード処理
		            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss");
		            String currentDateAndTime = sdf.format(new Date());
		            String fileName = "AllList " + currentDateAndTime + ".csv";

		            String filePath = "." + fileName;  // 適切なパスを設定
		            
		            //<!-- UM425QA-KIR915W -->
		            //<!-- DESKTOP-KBUH9GC -->
		            //<!-- String filePath = "."+ fileName; -->

		            //<!-- Raspberry Pi(127.0.0.1 ) -->
		            //<!-- Raspberry Pi(127.0.0.1 ) -->
		            //<!-- Raspberry Pi(127.0.0.1 ) -->
		            //<!-- PrintWriter csvWriter = new PrintWriter("/var/samba/Data_Transfer/IntegratedEdition_DailyMoldingWork_tomcat/Download_Files/"+ fileName, "Shift-JIS"); -->

		            try (PrintWriter csvWriter = new PrintWriter(filePath, "Shift-JIS")) {
		                // ヘッダー行
		                csvWriter.append("フラグ,手配番号,品番,作業実績日,作業担当者,日勤夜勤区分,良品数,製品ロス,合計不良数,トラブル時間,作業工数,機械時間,機械コード,備考,"
		                        + "不良分類コード1,不良数1,不良分類コード2,不良数2,不良分類コード3,不良数3,"
		                        + "不良分類コード4,不良数4,不良分類コード5,不良数5,不良分類コード6,不良数6,"
		                        + "不良分類コード7,不良数7,不良分類コード8,不良数8,不良分類コード9,不良数9,"
		                        + "予備品番1,予備品番2,予備品番3,予備不良数1,予備不良数2,予備不良数3");
		                csvWriter.append("\n");

		                // 選択されたIDごとのデータをCSVに追加
		                for (String id : selectedIds) {
		                    int flag = Integer.parseInt(request.getParameter("flag_" + id));
		                    System.out.println("RUN  : downloadOne_All実行");
		                    dao.downloadOne_All(Integer.parseInt(id), csvWriter, flag);
		                }
		                
		            } catch (Exception e) {
		                e.printStackTrace();
		                request.setAttribute("err", "CSV出力中にエラーが発生しました。");
		            }
		        }
		      }
	        
	        // 検索キーワードがある場合はフィルタ検索
	        List<BaseWorkInfo> list;
	        if (searchKeyword != null && !searchKeyword.isEmpty()) {
				System.out.println("RUN  : searchOne実行");
				list = dao.searchOne(searchKeyword);
		 	} else {
		 		System.out.println("RUN  : findAll実行");
		 		list = dao.findAll();
		 	}

	        // 検索または通常の一覧をJSPへ渡す
	        request.setAttribute("list", list);
	        request.getRequestDispatcher(jspPath).forward(request, response);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

}