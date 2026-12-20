package dao;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import model.AsplusInfo;
import model.BaseWorkInfo;
import model.HourlyWorkInfo;

public class BaseWorkDAO {
	private Connection db;
	private PreparedStatement ps;
	private ResultSet rs;
	private AsplusDAO asplusDAO;
	private HourlyWorkDAO hourlyworkinfoDAO;

private void getConnection() throws NamingException, SQLException{
			Context context=new InitialContext();
			DataSource ds = (DataSource) context.lookup("java:comp/env/jdbc/jsp");
			this.db=ds.getConnection();
	}
	private void disconnect(){
		try{
			if(rs != null){rs.close();}
			if(ps != null){ps.close();}
			if(db != null){db.close();}
		}catch(SQLException e){
			e.printStackTrace();
		}
	}
	
    public BaseWorkDAO() {
        this.asplusDAO = new AsplusDAO();
        this.hourlyworkinfoDAO = new HourlyWorkDAO();
    }
    
	public List<BaseWorkInfo> findAll(){

		List<BaseWorkInfo> baseworkinfoList=new ArrayList<>();
		try {
			this.getConnection();
			ps=db.prepareStatement("SELECT * FROM baseworkinfo ORDER BY id DESC");
			rs=ps.executeQuery();
			while(rs.next()){
				int id=rs.getInt("id");
				int flag=rs.getInt("flag");
				String status=rs.getString("status");
				String partname=rs.getString("partname");
				DateFormat dateFormat =new SimpleDateFormat("yyyy/MM/dd");
				String workperformancedate=dateFormat.format(rs.getTimestamp("workperformancedate"));
				int workmannumber=rs.getInt("workmannumber");
				String workinghours=rs.getString("workinghours");
				String machinecode=rs.getString("machinecode");
				String materialgrade=rs.getString("materialgrade");
				String materiallot=rs.getString("materiallot");
				String crushingmaterial=rs.getString("crushingmaterial");
				int numberofstartingshots=rs.getInt("numberofstartingshots");
				int numberofcompletedshots=rs.getInt("numberofcompletedshots");
				int differenceinnumberofshots=rs.getInt("differenceinnumberofshots");
				String remarks=rs.getString("remarks");
				
				int arrangementnumber=rs.getInt("arrangementnumber");
				String partnumber=rs.getString("partnumber");
				int arrangementnumber_R=rs.getInt("arrangementnumber_R");
				String partnumber_R=rs.getString("partnumber_R");

				BaseWorkInfo baseworkinfo=new BaseWorkInfo(id,flag,status,partname,workperformancedate,workmannumber,workinghours,
						machinecode,materialgrade,materiallot,crushingmaterial,
						numberofstartingshots,numberofcompletedshots,differenceinnumberofshots,remarks,
						arrangementnumber,partnumber,arrangementnumber_R,partnumber_R);
				
				baseworkinfoList.add(baseworkinfo);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return baseworkinfoList;
	}
	
	public boolean insertOne(BaseWorkInfo baseworkinfo){
		try {
			this.getConnection();
	        ps = db.prepareStatement(
	                "INSERT INTO baseworkinfo(flag,status,partname,workperformancedate,workmannumber,workinghours," +
	                "machinecode,materialgrade,materiallot,crushingmaterial," +
	                "numberofstartingshots,numberofcompletedshots,differenceinnumberofshots,remarks," +
	                "arrangementnumber,partnumber,arrangementnumber_R,partnumber_R) " +
	                "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)",
	                Statement.RETURN_GENERATED_KEYS
	            );

			ps.setInt(1, baseworkinfo.getFlag());
			ps.setString(2, baseworkinfo.getStatus());
			ps.setString(3, baseworkinfo.getPartname());
			ps.setString(4, baseworkinfo.getWorkperformancedate());
			ps.setInt(5, baseworkinfo.getWorkmannumber());
			ps.setString(6, baseworkinfo.getWorkinghours());
			ps.setString(7, baseworkinfo.getMachinecode());
			ps.setString(8, baseworkinfo.getMaterialgrade());
			ps.setString(9, baseworkinfo.getMateriallot()); 
			ps.setString(10, baseworkinfo.getCrushingmaterial());
			ps.setInt(11, baseworkinfo.getNumberofstartingshots());
			ps.setInt(12, baseworkinfo.getNumberofcompletedshots());
			ps.setInt(13, baseworkinfo.getDifferenceinnumberofshots());
			ps.setString(14, baseworkinfo.getRemarks());
			ps.setInt(15, baseworkinfo.getArrangementnumber());
			ps.setString(16, baseworkinfo.getPartnumber());
			ps.setInt(17, baseworkinfo.getArrangementnumber_R());
			ps.setString(18, baseworkinfo.getPartnumber_R());
			
			int result=ps.executeUpdate();
			if(result != 1){
				return false;
			}
			
			 // ★ 自動採番されたIDを取得してセット
	        try (ResultSet rs = ps.getGeneratedKeys()) {
	            if (rs.next()) {
	                int generatedId = rs.getInt(1);
	                baseworkinfo.setId(generatedId);  // ここでIDをセット！
	                System.out.println("baseworkinfo の生成ID: " + generatedId);
	            }
	        }
	        
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return true;
	}
	public BaseWorkInfo findOne(int id){
		BaseWorkInfo baseworkinfo=null;
		try{
			this.getConnection();
			ps=db.prepareStatement("SELECT * FROM baseworkinfo WHERE id=?");
			ps.setInt(1, id);
			rs=ps.executeQuery();
			if(rs.next()){
				int flag=rs.getInt("flag");
				String status=rs.getString("status");
				String partname=rs.getString("partname");
				String workperformancedate=rs.getString("workperformancedate");
				int workmannumber=rs.getInt("workmannumber");
				String workinghours=rs.getString("workinghours");
				String machinecode=rs.getString("machinecode");
				String materialgrade=rs.getString("materialgrade");
				String materiallot=rs.getString("materiallot");
				String crushingmaterial=rs.getString("crushingmaterial");
				int numberofstartingshots=rs.getInt("numberofstartingshots");
				int numberofcompletedshots=rs.getInt("numberofcompletedshots");
				int differenceinnumberofshots=rs.getInt("differenceinnumberofshots");
				String remarks=rs.getString("remarks");
				
				int arrangementnumber=rs.getInt("arrangementnumber");
				String partnumber=rs.getString("partnumber");
				int arrangementnumber_R=rs.getInt("arrangementnumber_R");
				String partnumber_R=rs.getString("partnumber_R");

				baseworkinfo =new BaseWorkInfo(id,flag,status,partname,workperformancedate,workmannumber,workinghours,
						machinecode,materialgrade,materiallot,crushingmaterial,
						numberofstartingshots,numberofcompletedshots,differenceinnumberofshots,remarks,
						arrangementnumber,partnumber,arrangementnumber_R,partnumber_R);
			}
		}catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return baseworkinfo;
	}
	public boolean updateOne(BaseWorkInfo baseworkinfo){
		try{
			this.getConnection();
			ps=db.prepareStatement("UPDATE baseworkinfo SET flag=?,status=?,partname=?,workperformancedate=?,workmannumber=?,workinghours=?,"
					+ "machinecode=?,materialgrade=?,materiallot=?,crushingmaterial=?,"
					+ "numberofstartingshots=?,numberofcompletedshots=?,differenceinnumberofshots=?,remarks=?,"
					+ "arrangementnumber=?,partnumber=?,arrangementnumber_R=?,partnumber_R=? "
			        + "WHERE id=?");
			
			ps.setInt(1, baseworkinfo.getFlag());
			ps.setString(2, baseworkinfo.getStatus());
			ps.setString(3, baseworkinfo.getPartname());
			ps.setString(4, baseworkinfo.getWorkperformancedate());
			ps.setInt(5, baseworkinfo.getWorkmannumber());
			ps.setString(6, baseworkinfo.getWorkinghours());
			ps.setString(7, baseworkinfo.getMachinecode());
			ps.setString(8, baseworkinfo.getMaterialgrade());
			ps.setString(9, baseworkinfo.getMateriallot()); 
			ps.setString(10, baseworkinfo.getCrushingmaterial());
			ps.setInt(11, baseworkinfo.getNumberofstartingshots());
			ps.setInt(12, baseworkinfo.getNumberofcompletedshots());
			ps.setInt(13, baseworkinfo.getDifferenceinnumberofshots());
			ps.setString(14, baseworkinfo.getRemarks());
			ps.setInt(15, baseworkinfo.getArrangementnumber());
			ps.setString(16, baseworkinfo.getPartnumber());
			ps.setInt(17, baseworkinfo.getArrangementnumber_R());
			ps.setString(18, baseworkinfo.getPartnumber_R());

			ps.setInt(19, baseworkinfo.getId());
			int result=ps.executeUpdate();
			if(result != 1){
				return false;
			}
		}catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return true;
	}
	
	public List<BaseWorkInfo> searchOne(String search) {
	    List<BaseWorkInfo> baseworkinfoList = new ArrayList<>();
	    DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");

	    try {
	        this.getConnection();

	        // 検索対象カラム（順番はパラメータと一致させること）
	        String[] columns = {
	        	"flag", "status", "partname",
	            "DATE_FORMAT(workperformancedate, '%Y/%m/%d')",
	            "CAST(workmannumber AS CHAR)", "workinghours", "machinecode",
	            "materialgrade", "materiallot", "crushingmaterial",
	            "CAST(numberofstartingshots AS CHAR)",
	            "CAST(numberofcompletedshots AS CHAR)",
	            "CAST(differenceinnumberofshots AS CHAR)",
	            "remarks", "CAST(arrangementnumber AS CHAR)", "partnumber",
	            "CAST(arrangementnumber_R AS CHAR)", "partnumber_R"
	        };

	        // SQL文の組み立て
	        StringBuilder sql = new StringBuilder("SELECT * FROM baseworkinfo WHERE ");
	        sql.append(String.join(" LIKE ? OR ", columns)).append(" LIKE ?");

	        ps = db.prepareStatement(sql.toString());

	        String pattern = "%" + search + "%";
	        for (int i = 1; i <= columns.length; i++) {
	            ps.setString(i, pattern);
	        }

	        rs = ps.executeQuery();
	        while (rs.next()) {
	            BaseWorkInfo baseworkinfo = new BaseWorkInfo(
	                rs.getInt("flag"),
	                rs.getString("status"),
	                rs.getString("partname"),
	                dateFormat.format(rs.getTimestamp("workperformancedate")),
	                rs.getInt("workmannumber"),
	                rs.getString("workinghours"),
	                rs.getString("machinecode"),
	                rs.getString("materialgrade"),
	                rs.getString("materiallot"),
	                rs.getString("crushingmaterial"),
	                rs.getInt("numberofstartingshots"),
	                rs.getInt("numberofcompletedshots"),
	                rs.getInt("differenceinnumberofshots"),
	                rs.getString("remarks"),
	                rs.getInt("arrangementnumber"),
	                rs.getString("partnumber"),
	                rs.getInt("arrangementnumber_R"),
	                rs.getString("partnumber_R")
	            );

	            baseworkinfoList.add(baseworkinfo);
	        }

	    } catch (SQLException | NamingException e) {
	        e.printStackTrace();
	    } finally {
	        this.disconnect();
	    }

	    return baseworkinfoList;
	}


	
	public boolean deleteAsPlusInfoOne(int baseworkinfo_id){
		
		try{
			this.getConnection();
			ps=db.prepareStatement("DELETE FROM asplusinfo WHERE baseworkinfo_id=?");
			ps.setInt(1, baseworkinfo_id);
			int result=ps.executeUpdate();
			if(result != 1){
				return false;
			}
		}catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return true;
	}
	
	public boolean deleteHourlyWorkInfoOne(int baseworkinfo_id){

		try{
			this.getConnection();
			ps=db.prepareStatement("DELETE FROM hourlyworkinfo WHERE baseworkinfo_id=?");
			ps.setInt(1, baseworkinfo_id);
			int result=ps.executeUpdate();
			if(result != 1){
				return false;
			}
		}catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return true;
	}
	
	public boolean deleteResultInfoOne(int baseworkinfo_id){

		try{
			this.getConnection();
			ps=db.prepareStatement("DELETE FROM resultinfo WHERE baseworkinfo_id=?");
			ps.setInt(1, baseworkinfo_id);
			int result=ps.executeUpdate();
			if(result != 1){
				return false;
			}
		}catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return true;
	}
	
	public boolean deleteOne(int id){

		try{
			this.getConnection();
			ps=db.prepareStatement("DELETE FROM baseworkinfo WHERE id=?");
			ps.setInt(1, id);
			int result=ps.executeUpdate();
			if(result != 1){
				return false;
			}
		}catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return true;
	}
	
	public boolean insertOneWithChildren(BaseWorkInfo baseworkinfo) {
	    System.out.println("親レコードの挿入を開始します...");
	    boolean baseInserted = insertOne(baseworkinfo);

	    if (!baseInserted) {
	        System.out.println("親レコードの挿入に失敗しました。処理を終了します。");
	        return false;
	    }
	    
	 
	    int baseId = baseworkinfo.getId();
	    System.out.println("親レコード挿入成功。ID: " + baseId);
	    
	    // AsplusInfo
	    if (!existsInAsplusInfo(baseId)) {
	        System.out.println("AsplusInfo:子テーブルに該当レコードが存在しません。デフォルト値で挿入します。");
	        boolean childInserted = insertAsPlusInfoDefault(baseworkinfo);
	        if (!childInserted) {
	            System.out.println("AsplusInfo:子テーブルへのデフォルト挿入に失敗しました。");
	            return false;
	        }
	    } else {
	        System.out.println("AsplusInfo:子テーブルに既にレコードが存在します。挿入はスキップします。");
	    }
	    
	    // HourlyWorkInfo
	    if (!existsInHourlyWorkInfo(baseId)) {
	        System.out.println("HourlyWorkInfo:子テーブルに該当レコードが存在しません。デフォルト値で挿入します。");
	        boolean childInserted = insertHourlyWorkInfoDefault(baseworkinfo);
	        if (!childInserted) {
	            System.out.println("HourlyWorkInfo:子テーブルへのデフォルト挿入に失敗しました。");
	            return false;
	        }
	    } else {
	        System.out.println("HourlyWorkInfo:子テーブルに既にレコードが存在します。挿入はスキップします。");
	    }

	    System.out.println("処理が完了しました。");
	    return true;
	}
	
	private boolean existsInAsplusInfo(int baseId) {
	    try {
	        this.getConnection();
	        PreparedStatement ps = db.prepareStatement("SELECT COUNT(*) FROM asplusinfo WHERE baseworkinfo_id = ?");
	        ps.setInt(1, baseId);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            return rs.getInt(1) > 0;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        this.disconnect();
	    }
	    return false;
	}
	
	private boolean existsInHourlyWorkInfo(int baseId) {
	    try {
	        this.getConnection();
	        PreparedStatement ps = db.prepareStatement("SELECT COUNT(*) FROM hourlyworkinfo WHERE baseworkinfo_id = ?");
	        ps.setInt(1, baseId);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            return rs.getInt(1) > 0;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        this.disconnect();
	    }
	    return false;
	}

	public boolean insertAsPlusInfoDefault(BaseWorkInfo baseworkinfo) {
	    try {
	    	AsplusInfo asplusinfo = new AsplusInfo();

	        // === 共通カラム ===
	        asplusinfo.setBaseworkinfo_id (baseworkinfo.getId());// 外部キー
	        asplusinfo.setFlag (baseworkinfo.getFlag()); 
	        asplusinfo.setWorkperformancedate(baseworkinfo.getWorkperformancedate());
	        asplusinfo.setWorkmannumber(baseworkinfo.getWorkmannumber());
	        asplusinfo.setWorkinghours(baseworkinfo.getWorkinghours());
	        asplusinfo.setMachinecode(baseworkinfo.getMachinecode());
	        asplusinfo.setRemarks(baseworkinfo.getRemarks());
	        
	        asplusinfo.setArrangementnumber(baseworkinfo.getArrangementnumber());
	        asplusinfo.setArrangementnumber_R(baseworkinfo.getArrangementnumber_R());
	        
	        // === 非共通カラム（初期化） ===
	        asplusinfo.setWorkmantime(0.0f);
	        asplusinfo.setMachinetime(0.0f);
	        asplusinfo.setNumbernodefectiveproducts(0);
	        asplusinfo.setTotalnumberdefects(0);
	        asplusinfo.setDefectclassificationcode1("");
	        asplusinfo.setNumberdefects1(0);
	        asplusinfo.setDefectclassificationcode2("");
	        asplusinfo.setNumberdefects2(0);
	        asplusinfo.setDefectclassificationcode3("");
	        asplusinfo.setNumberdefects3(0);
	        asplusinfo.setDefectclassificationcode4("");
	        asplusinfo.setNumberdefects4(0);
	        asplusinfo.setDefectclassificationcode5("");
	        asplusinfo.setNumberdefects5(0);
	        asplusinfo.setDefectclassificationcode6("");
	        asplusinfo.setNumberdefects6(0);
	        asplusinfo.setDefectclassificationcode7("");
	        asplusinfo.setNumberdefects7(0);
	        asplusinfo.setDefectclassificationcode8("");
	        asplusinfo.setNumberdefects8(0);
	        asplusinfo.setDefectclassificationcode9("");
	        asplusinfo.setNumberdefects9(0);
	        asplusinfo.setSparepartnumber1("");
	        asplusinfo.setSparepartnumber2("");
	        asplusinfo.setSparepartnumber3("");
	        asplusinfo.setSparenumberdefects1("");
	        asplusinfo.setSparenumberdefects2("");
	        asplusinfo.setSparenumberdefects3("");

	        //複部品 項目
	        asplusinfo.setWorkmantime_R(0.0f);
	        asplusinfo.setMachinetime_R(0.0f);
	        asplusinfo.setNumbernodefectiveproducts_R(0);
	        asplusinfo.setTotalnumberdefects_R(0);
	        asplusinfo.setDefectclassificationcode1_R("");
	        asplusinfo.setNumberdefects1_R(0);
	        asplusinfo.setDefectclassificationcode2_R("");
	        asplusinfo.setNumberdefects2_R(0);
	        asplusinfo.setDefectclassificationcode3_R("");
	        asplusinfo.setNumberdefects3_R(0);
	        asplusinfo.setDefectclassificationcode4_R("");
	        asplusinfo.setNumberdefects4_R(0);
	        asplusinfo.setDefectclassificationcode5_R("");
	        asplusinfo.setNumberdefects5_R(0);
	        asplusinfo.setDefectclassificationcode6_R("");
	        asplusinfo.setNumberdefects6_R(0);
	        asplusinfo.setDefectclassificationcode7_R("");
	        asplusinfo.setNumberdefects7_R(0);
	        asplusinfo.setDefectclassificationcode8_R("");
	        asplusinfo.setNumberdefects8_R(0);
	        asplusinfo.setDefectclassificationcode9_R("");
	        asplusinfo.setNumberdefects9_R(0);
	        asplusinfo.setSparepartnumber1_R("");
	        asplusinfo.setSparepartnumber2_R("");
	        asplusinfo.setSparepartnumber3_R("");
	        asplusinfo.setSparenumberdefects1_R("");
	        asplusinfo.setSparenumberdefects2_R("");
	        asplusinfo.setSparenumberdefects3_R("");

	        // 登録
	        
	        boolean result = asplusDAO.insertOne(asplusinfo); // ← nullではない
            if (result) {
                System.out.println("AsplusInfo:子テーブル asplusinfo にデフォルト値＋共通項目で挿入成功");
                return true;
            } else {
                System.out.println("AsplusInfo:子テーブルへの挿入に失敗");
                return false;
            }

        } catch (Exception e) {
            System.out.println("asplusinfo 挿入中にエラー: " + e.getMessage());
            return false;
        }
    }
	
	public boolean insertHourlyWorkInfoDefault(BaseWorkInfo baseworkinfo) {
	    try {
	    	HourlyWorkInfo hourlyworkinfo = new HourlyWorkInfo();

	        // === 共通カラム ===
	    	hourlyworkinfo.setBaseworkinfo_id (baseworkinfo.getId());// 外部キー
	    	
	    	// === 非共通カラム（初期化） ===
	    	hourlyworkinfo.setStarttime(LocalTime.of(0, 0));
	    	hourlyworkinfo.setEndtime(LocalTime.of(0, 0));
	    	hourlyworkinfo.setAchinemoldtrouble(0.0f);
	    	hourlyworkinfo.setBreaktime(0.0f);
	    	hourlyworkinfo.setWorkmantime(0.0f);
	    	hourlyworkinfo.setMachinetime(0.0f);
	    	hourlyworkinfo.setDefectclassificationcode1("");
	    	hourlyworkinfo.setNumberdefects1(0);
	    	hourlyworkinfo.setDefectclassificationcode2("");
	    	hourlyworkinfo.setNumberdefects2(0);
	    	hourlyworkinfo.setDefectclassificationcode3("");
	    	hourlyworkinfo.setNumberdefects3(0);
	    	hourlyworkinfo.setDefectclassificationcode4("");
	    	hourlyworkinfo.setNumberdefects4("");
	    	hourlyworkinfo.setDefectclassificationcode5("");
	    	hourlyworkinfo.setNumberdefects5("");
	    	hourlyworkinfo.setDefectclassificationcode6("");
	    	hourlyworkinfo.setNumberdefects6("");
	    	hourlyworkinfo.setDefectclassificationcode7("");
	    	hourlyworkinfo.setNumberdefects7("");
	    	hourlyworkinfo.setDefectclassificationcode8("");
	    	hourlyworkinfo.setNumberdefects8("");
	    	hourlyworkinfo.setDefectclassificationcode9("");
	    	hourlyworkinfo.setNumberdefects9("");
	    	hourlyworkinfo.setProductloss(0);
	    	hourlyworkinfo.setNumberdefects(0);
	    	hourlyworkinfo.setNumbernodefectiveproducts(0);
	    	hourlyworkinfo.setTotalnumbers(0);
	    	hourlyworkinfo.setSparepartnumber1("");
	    	hourlyworkinfo.setSparepartnumber2("");
	    	hourlyworkinfo.setSparepartnumber3("");
	    	hourlyworkinfo.setSparenumberdefects1("");
	    	hourlyworkinfo.setSparenumberdefects2("");
	    	hourlyworkinfo.setSparenumberdefects3("");

	        //複部品 項目
	    	hourlyworkinfo.setWorkmantime_R(0);
	    	hourlyworkinfo.setMachinetime_R(0);
	    	hourlyworkinfo.setDefectclassificationcode1_R("");
	    	hourlyworkinfo.setNumberdefects1_R(0);
	    	hourlyworkinfo.setDefectclassificationcode2_R("");
	    	hourlyworkinfo.setNumberdefects2_R(0);
	    	hourlyworkinfo.setDefectclassificationcode3_R("");
	    	hourlyworkinfo.setNumberdefects3_R(0);
	    	hourlyworkinfo.setDefectclassificationcode4_R("");
	    	hourlyworkinfo.setNumberdefects4_R("");
	    	hourlyworkinfo.setDefectclassificationcode5_R("");
	    	hourlyworkinfo.setNumberdefects5_R("");
	    	hourlyworkinfo.setDefectclassificationcode6_R("");
	    	hourlyworkinfo.setNumberdefects6_R("");
	    	hourlyworkinfo.setDefectclassificationcode7_R("");
	    	hourlyworkinfo.setNumberdefects7_R("");
	    	hourlyworkinfo.setDefectclassificationcode8_R("");
	    	hourlyworkinfo.setNumberdefects8_R("");
	    	hourlyworkinfo.setDefectclassificationcode9_R("");
	    	hourlyworkinfo.setNumberdefects9_R("");
	    	hourlyworkinfo.setProductloss_R(0);
	    	hourlyworkinfo.setNumberdefects_R(0);
	    	hourlyworkinfo.setNumbernodefectiveproducts_R(0);
	    	hourlyworkinfo.setTotalnumbers_R(0);
	    	hourlyworkinfo.setSparepartnumber1_R("");
	    	hourlyworkinfo.setSparepartnumber2_R("");
	    	hourlyworkinfo.setSparepartnumber3_R("");
	    	hourlyworkinfo.setSparenumberdefects1_R("");
	    	hourlyworkinfo.setSparenumberdefects2_R("");
	    	hourlyworkinfo.setSparenumberdefects3_R("");

	        // 登録
	        
	        boolean result = hourlyworkinfoDAO.insertOne(hourlyworkinfo); // ← nullではない
            if (result) {
                System.out.println("HourlyWorkInfo:子テーブル asplusinfo にデフォルト値＋共通項目で挿入成功");
                return true;
            } else {
                System.out.println("HourlyWorkInfo:子テーブルへの挿入に失敗");
                return false;
            }

        } catch (Exception e) {
            System.out.println("hourlyworkinfo 挿入中にエラー: " + e.getMessage());
            return false;
        }
    }

	public BaseWorkInfo downloadOne(int id) throws SQLException, NamingException{
		BaseWorkInfo baseworkinfo=null;
		
	    // 初回データを baseworkinfo データベースから取得
        this.getConnection();
        ps = db.prepareStatement("SELECT * FROM baseworkinfo WHERE id = ?");
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        
        //初期化
        //-----------------------------------------------------------------------------------------------------
        int flag = 0;
        int arrangementnumber = 0;
        int workmannumber = 0;
        String workinghours = "";
        String machinecode = "";
        String remarks = "";
        String workperformancedate = "";

        if (rs.next()) {
            flag = rs.getInt("flag"); //フラグ
            arrangementnumber = rs.getInt("arrangementnumber"); //手配番号

            // 日付フォーマット調整
            DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
            workperformancedate = dateFormat.format(rs.getTimestamp("workperformancedate")); //作業実績日

            workmannumber = rs.getInt("workmannumber"); //作業担当者
            workinghours = rs.getString("workinghours"); //日勤夜勤区分
            machinecode = rs.getString("machinecode"); //機械コード
            remarks = rs.getString("remarks"); //備考
        } else {
            // データが存在しないときの処理（ログ出力や例外）
            System.out.println("ID " + id + " に該当する baseworkinfo が見つかりませんでした。");
            // 必要なら return null; や throw new SQLException("データがありません");
        }
        rs.close();
        //-----------------------------------------------------------------------------------------------------
        
		try{
			this.getConnection();
			ps=db.prepareStatement("SELECT * FROM resultinfo WHERE baseworkinfo_id=?");
			ps.setInt(1, id);
			rs=ps.executeQuery();
			
			if(rs.next()){
				
				//csvのファイル名
				String fileName = generateFileName((workperformancedate),(arrangementnumber),(machinecode),(workinghours));
				PrintWriter csvWriter = new PrintWriter("."+ fileName, "Shift-JIS");
				
		        //<!-- UM425QA-KIR915W -->
				//<!-- DESKTOP-KBUH9GC -->
				//<!-- PrintWriter csvWriter = new PrintWriter("."+ fileName, "Shift-JIS"); -->

				//<!-- Raspberry Pi(127.0.0.1 ) -->
				//<!-- Raspberry Pi(127.0.0.1 ) -->
			    //<!-- PrintWriter csvWriter = new PrintWriter("/var/samba/Data_Transfer/IntegratedEdition_DailyMoldingWork_tomcat/Download_Files/"+ fileName, "Shift-JIS"); -->
				
				// ヘッダー行
				csvWriter.append("フラグ,手配番号,作業実績日,作業担当者,日勤夜勤区分,良品数,合計不良数,作業工数,機械時間,機械コード,備考,"
						+ "不良分類コード1,不良数1,不良分類コード2,不良数2,不良分類コード3,不良数3,"
						+ "不良分類コード4,不良数4,不良分類コード5,不良数5,不良分類コード6,不良数6,"
						+ "不良分類コード7,不良数7,不良分類コード8,不良数8,不良分類コード9,不良数9,"
						+ "予備品番1,予備品番2,予備品番3,予備不良数1,予備不良数2,予備不良数3");
                csvWriter.append("\n");
                
                // データ行
                csvWriter.append((flag) + ",");
                csvWriter.append((arrangementnumber) + ",");
                csvWriter.append((workperformancedate) + ",");
                csvWriter.append((workmannumber) + ",");
                csvWriter.append((workinghours) + ",");
                csvWriter.append(rs.getInt("numbernodefectiveproducts") + ",");
                csvWriter.append(rs.getInt("totalnumbers") + ",");
                csvWriter.append(rs.getFloat("workmantime") + ",");
                csvWriter.append(rs.getFloat("machinetime") + ",");
                csvWriter.append((machinecode) + ",");
                csvWriter.append((remarks) + ",");
                csvWriter.append(rs.getString("defectclassificationcode1") + ",");
                csvWriter.append(rs.getInt("numberdefects1") + ",");
                csvWriter.append(rs.getString("defectclassificationcode2") + ",");
                csvWriter.append(rs.getInt("numberdefects2") + ",");
                csvWriter.append(rs.getString("defectclassificationcode3") + ",");
                csvWriter.append(rs.getInt("numberdefects3") + ",");
                csvWriter.append(rs.getString("defectclassificationcode4") + ",");
                csvWriter.append(rs.getString("numberdefects4") + ",");
                csvWriter.append(rs.getString("defectclassificationcode5") + ",");
                csvWriter.append(rs.getString("numberdefects5") + ",");
                csvWriter.append(rs.getString("defectclassificationcode6") + ",");
                csvWriter.append(rs.getString("numberdefects6") + ",");
                csvWriter.append(rs.getString("defectclassificationcode7") + ",");
                csvWriter.append(rs.getString("numberdefects7") + ",");
                csvWriter.append(rs.getString("defectclassificationcode8") + ",");
                csvWriter.append(rs.getString("numberdefects8") + ",");
                csvWriter.append(rs.getString("defectclassificationcode9") + ",");
                csvWriter.append(rs.getString("numberdefects9") + ",");
                csvWriter.append(rs.getString("sparepartnumber1") + ",");
                csvWriter.append(rs.getString("sparepartnumber2") + ",");
                csvWriter.append(rs.getString("sparepartnumber3") + ",");
                csvWriter.append(rs.getString("sparenumberdefects1") + ",");
                csvWriter.append(rs.getString("sparenumberdefects2") + ",");
                csvWriter.append(rs.getString("sparenumberdefects3") + ",");
                
                // 他のカラムに対する処理も同様に行う
                csvWriter.append("\n");
                //ファイルへの書き込み
                csvWriter.flush();
                //ストリームを閉じる
                csvWriter.close();
			}
			
		}catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return baseworkinfo;
	}
	
	private String generateFileName(String  workperformancedate,int  arrangementnumber,String  machinecode,String  workinghours) {
		// 入力は "yyyy/MM/dd" → LocalDate に変換
	    DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
	    LocalDate date = LocalDate.parse(workperformancedate, inputFormatter);

	    // ファイル名用に "yyMMdd" 形式へ変換
	    DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyMMdd");
	    String formattedDate = outputFormatter.format(date);
        
        String working = null;
        if ("日勤".equals(workinghours)) {
            working = "Dayshift";
        } else if ("夜勤".equals(workinghours)) {
            working = "Nightshift";
        }
        
        return "SG_" + formattedDate + "_" + arrangementnumber + "_" + machinecode + "_" + (working != null ? working : "") + ".csv";
    }
	
	public BaseWorkInfo downloadOne_L(int id) throws SQLException, NamingException{
		BaseWorkInfo baseworkinfo=null;
		
	    // 初回データを baseworkinfo データベースから取得
        this.getConnection();
        ps = db.prepareStatement("SELECT * FROM baseworkinfo WHERE id = ?");
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        
        //初期化
        //-----------------------------------------------------------------------------------------------------
        int flag = 0;
        int arrangementnumber = 0;
        int workmannumber = 0;
        String workinghours = "";
        String machinecode = "";
        String remarks = "";
        String workperformancedate = "";

        if (rs.next()) {
            flag = rs.getInt("flag"); //フラグ
            arrangementnumber = rs.getInt("arrangementnumber"); //手配番号

            // 日付フォーマット調整
            DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
            workperformancedate = dateFormat.format(rs.getTimestamp("workperformancedate")); //作業実績日

            workmannumber = rs.getInt("workmannumber"); //作業担当者
            workinghours = rs.getString("workinghours"); //日勤夜勤区分
            machinecode = rs.getString("machinecode"); //機械コード
            remarks = rs.getString("remarks"); //備考
        } else {
            // データが存在しないときの処理（ログ出力や例外）
            System.out.println("ID " + id + " に該当する baseworkinfo が見つかりませんでした。");
            // 必要なら return null; や throw new SQLException("データがありません");
        }
        rs.close();
        //-----------------------------------------------------------------------------------------------------
        
		try{
			this.getConnection();
			ps=db.prepareStatement("SELECT * FROM resultinfo WHERE baseworkinfo_id=?");
			ps.setInt(1, id);
			rs=ps.executeQuery();
			
			if(rs.next()){
				
				//csvのファイル名
				String fileName = generateFileName_L((workperformancedate),(arrangementnumber),(machinecode),(workinghours));
				PrintWriter csvWriter = new PrintWriter("."+ fileName, "Shift-JIS");
				
		        //<!-- UM425QA-KIR915W -->
				//<!-- DESKTOP-KBUH9GC -->
				//<!-- PrintWriter csvWriter = new PrintWriter("."+ fileName, "Shift-JIS"); -->

				//<!-- Raspberry Pi(127.0.0.1 ) -->
				//<!-- Raspberry Pi(127.0.0.1 ) -->
			    //<!-- PrintWriter csvWriter = new PrintWriter("/var/samba/Data_Transfer/IntegratedEdition_DailyMoldingWork_tomcat/Download_Files/"+ fileName, "Shift-JIS"); -->
				
				// ヘッダー行
				csvWriter.append("フラグ,手配番号,作業実績日,作業担当者,日勤夜勤区分,良品数,合計不良数,作業工数,機械時間,機械コード,備考,"
						+ "不良分類コード1,不良数1,不良分類コード2,不良数2,不良分類コード3,不良数3,"
						+ "不良分類コード4,不良数4,不良分類コード5,不良数5,不良分類コード6,不良数6,"
						+ "不良分類コード7,不良数7,不良分類コード8,不良数8,不良分類コード9,不良数9,"
						+ "予備品番1,予備品番2,予備品番3,予備不良数1,予備不良数2,予備不良数3");
                csvWriter.append("\n");
                
                //flagが2の場合に1に変換
                int flagValue = flag;
                if (flagValue == 2) {
                    flagValue = 1;  // 2なら1に変換
                }
                
                // データ行
                csvWriter.append((flagValue) + ",");
                csvWriter.append((arrangementnumber) + ",");
                csvWriter.append((workperformancedate) + ",");
                csvWriter.append((workmannumber) + ",");
                csvWriter.append((workinghours) + ",");
                csvWriter.append(rs.getInt("numbernodefectiveproducts") + ",");
                csvWriter.append(rs.getInt("totalnumbers") + ",");
                csvWriter.append(rs.getFloat("workmantime") + ",");
                csvWriter.append(rs.getFloat("machinetime") + ",");
                csvWriter.append((machinecode) + ",");
                csvWriter.append((remarks) + ",");
                csvWriter.append(rs.getString("defectclassificationcode1") + ",");
                csvWriter.append(rs.getInt("numberdefects1") + ",");
                csvWriter.append(rs.getString("defectclassificationcode2") + ",");
                csvWriter.append(rs.getInt("numberdefects2") + ",");
                csvWriter.append(rs.getString("defectclassificationcode3") + ",");
                csvWriter.append(rs.getInt("numberdefects3") + ",");
                csvWriter.append(rs.getString("defectclassificationcode4") + ",");
                csvWriter.append(rs.getString("numberdefects4") + ",");
                csvWriter.append(rs.getString("defectclassificationcode5") + ",");
                csvWriter.append(rs.getString("numberdefects5") + ",");
                csvWriter.append(rs.getString("defectclassificationcode6") + ",");
                csvWriter.append(rs.getString("numberdefects6") + ",");
                csvWriter.append(rs.getString("defectclassificationcode7") + ",");
                csvWriter.append(rs.getString("numberdefects7") + ",");
                csvWriter.append(rs.getString("defectclassificationcode8") + ",");
                csvWriter.append(rs.getString("numberdefects8") + ",");
                csvWriter.append(rs.getString("defectclassificationcode9") + ",");
                csvWriter.append(rs.getString("numberdefects9") + ",");
                csvWriter.append(rs.getString("sparepartnumber1") + ",");
                csvWriter.append(rs.getString("sparepartnumber2") + ",");
                csvWriter.append(rs.getString("sparepartnumber3") + ",");
                csvWriter.append(rs.getString("sparenumberdefects1") + ",");
                csvWriter.append(rs.getString("sparenumberdefects2") + ",");
                csvWriter.append(rs.getString("sparenumberdefects3") + ",");
                
                // 他のカラムに対する処理も同様に行う
                csvWriter.append("\n");
                //ファイルへの書き込み
                csvWriter.flush();
                //ストリームを閉じる
                csvWriter.close();
			}
			
		}catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return baseworkinfo;
	}
	
	private String generateFileName_L(String  workperformancedate,int  arrangementnumber,String  machinecode,String  workinghours) {
		// 入力は "yyyy/MM/dd" → LocalDate に変換
	    DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
	    LocalDate date = LocalDate.parse(workperformancedate, inputFormatter);

	    // ファイル名用に "yyMMdd" 形式へ変換
	    DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyMMdd");
	    String formattedDate = outputFormatter.format(date);
        
        String working = null;
        if ("日勤".equals(workinghours)) {
            working = "Dayshift";
        } else if ("夜勤".equals(workinghours)) {
            working = "Nightshift";
        }
        
        return "SG_" + formattedDate + "_" + arrangementnumber + "_" + machinecode + "_" + (working != null ? working : "") + ".csv";
    }
	
	public BaseWorkInfo downloadOne_R(int id) throws SQLException, NamingException{
		BaseWorkInfo baseworkinfo=null;
		
	    // 初回データを baseworkinfo データベースから取得
        this.getConnection();
        ps = db.prepareStatement("SELECT * FROM baseworkinfo WHERE id = ?");
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        
        //初期化
        //-----------------------------------------------------------------------------------------------------
        int flag = 0;
        int arrangementnumber_R = 0;
        int workmannumber = 0;
        String workinghours = "";
        String machinecode = "";
        String remarks = "";
        String workperformancedate = "";

        if (rs.next()) {
            flag = rs.getInt("flag"); //フラグ
            arrangementnumber_R = rs.getInt("arrangementnumber_R"); //手配番号

            // 日付フォーマット調整
            DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
            workperformancedate = dateFormat.format(rs.getTimestamp("workperformancedate")); //作業実績日

            workmannumber = rs.getInt("workmannumber"); //作業担当者
            workinghours = rs.getString("workinghours"); //日勤夜勤区分
            machinecode = rs.getString("machinecode"); //機械コード
            remarks = rs.getString("remarks"); //備考
        } else {
            // データが存在しないときの処理（ログ出力や例外）
            System.out.println("ID " + id + " に該当する baseworkinfo が見つかりませんでした。");
            // 必要なら return null; や throw new SQLException("データがありません");
        }
        rs.close();
        //-----------------------------------------------------------------------------------------------------
        
		try{
			this.getConnection();
			ps=db.prepareStatement("SELECT * FROM resultinfo WHERE baseworkinfo_id=?");
			ps.setInt(1, id);
			rs=ps.executeQuery();
			
			if(rs.next()){
				
				//csvのファイル名
				String fileName = generateFileName_R((workperformancedate),(arrangementnumber_R),(machinecode),(workinghours));
				PrintWriter csvWriter = new PrintWriter("."+ fileName, "Shift-JIS");
				
		        //<!-- UM425QA-KIR915W -->
				//<!-- DESKTOP-KBUH9GC -->
				//<!-- PrintWriter csvWriter = new PrintWriter("."+ fileName, "Shift-JIS"); -->

				//<!-- Raspberry Pi(127.0.0.1 ) -->
				//<!-- Raspberry Pi(127.0.0.1 ) -->
			    //<!-- PrintWriter csvWriter = new PrintWriter("/var/samba/Data_Transfer/IntegratedEdition_DailyMoldingWork_tomcat/Download_Files/"+ fileName, "Shift-JIS"); -->
				
				// ヘッダー行
				csvWriter.append("フラグ,手配番号,作業実績日,作業担当者,日勤夜勤区分,良品数,合計不良数,作業工数,機械時間,機械コード,備考,"
						+ "不良分類コード1,不良数1,不良分類コード2,不良数2,不良分類コード3,不良数3,"
						+ "不良分類コード4,不良数4,不良分類コード5,不良数5,不良分類コード6,不良数6,"
						+ "不良分類コード7,不良数7,不良分類コード8,不良数8,不良分類コード9,不良数9,"
						+ "予備品番1,予備品番2,予備品番3,予備不良数1,予備不良数2,予備不良数3");
                csvWriter.append("\n");
                
                //flagが2の場合に1に変換
                int flagValue = flag;
                if (flagValue == 2) {
                    flagValue = 1;  // 2なら1に変換
                }
                
                // データ行
                csvWriter.append((flagValue) + ",");
                csvWriter.append((arrangementnumber_R) + ",");
                csvWriter.append((workperformancedate) + ",");
                csvWriter.append((workmannumber) + ",");
                csvWriter.append((workinghours) + ",");
                csvWriter.append(rs.getInt("numbernodefectiveproducts_R") + ",");
                csvWriter.append(rs.getInt("totalnumberdefects_R") + ",");
                csvWriter.append(rs.getFloat("workmantime_R") + ",");
                csvWriter.append(rs.getFloat("machinetime_R") + ",");
                csvWriter.append((machinecode) + ",");
                csvWriter.append((remarks) + ",");
                csvWriter.append(rs.getString("defectclassificationcode1") + ",");
                csvWriter.append(rs.getInt("numberdefects1_R") + ",");
                csvWriter.append(rs.getString("defectclassificationcode2") + ",");
                csvWriter.append(rs.getInt("numberdefects2_R") + ",");
                csvWriter.append(rs.getString("defectclassificationcode3") + ",");
                csvWriter.append(rs.getInt("numberdefects3_R") + ",");
                csvWriter.append(rs.getString("defectclassificationcode4") + ",");
                csvWriter.append(rs.getString("numberdefects4_R") + ",");
                csvWriter.append(rs.getString("defectclassificationcode5") + ",");
                csvWriter.append(rs.getString("numberdefects5_R") + ",");
                csvWriter.append(rs.getString("defectclassificationcode6") + ",");
                csvWriter.append(rs.getString("numberdefects6_R") + ",");
                csvWriter.append(rs.getString("defectclassificationcode7") + ",");
                csvWriter.append(rs.getString("numberdefects7_R") + ",");
                csvWriter.append(rs.getString("defectclassificationcode8") + ",");
                csvWriter.append(rs.getString("numberdefects8_R") + ",");
                csvWriter.append(rs.getString("defectclassificationcode9") + ",");
                csvWriter.append(rs.getString("numberdefects9_R") + ",");
                csvWriter.append(rs.getString("sparepartnumber1") + ",");
                csvWriter.append(rs.getString("sparepartnumber2") + ",");
                csvWriter.append(rs.getString("sparepartnumber3") + ",");
                csvWriter.append(rs.getString("sparenumberdefects1") + ",");
                csvWriter.append(rs.getString("sparenumberdefects2") + ",");
                csvWriter.append(rs.getString("sparenumberdefects3") + ",");
                
                // 他のカラムに対する処理も同様に行う
                csvWriter.append("\n");
                //ファイルへの書き込み
                csvWriter.flush();
                //ストリームを閉じる
                csvWriter.close();
			}
			
		}catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return baseworkinfo;
	}
	
	private String generateFileName_R(String  workperformancedate,int  arrangementnumber_R,String  machinecode,String  workinghours) {
		// 入力は "yyyy/MM/dd" → LocalDate に変換
	    DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
	    LocalDate date = LocalDate.parse(workperformancedate, inputFormatter);

	    // ファイル名用に "yyMMdd" 形式へ変換
	    DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyMMdd");
	    String formattedDate = outputFormatter.format(date);
        
        String working = null;
        if ("日勤".equals(workinghours)) {
            working = "Dayshift";
        } else if ("夜勤".equals(workinghours)) {
            working = "Nightshift";
        }
        
        return "SG_" + formattedDate + "_" + arrangementnumber_R + "_" + machinecode + "_" + (working != null ? working : "") + ".csv";
    }
	
	public BaseWorkInfo downloadOne_All(int id, PrintWriter csvWriter,int flag) throws SQLException, NamingException{
		BaseWorkInfo baseworkinfo=null;
	    // 初回データを baseworkinfo データベースから取得
        this.getConnection();
        ps = db.prepareStatement("SELECT * FROM baseworkinfo WHERE id = ?");
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        
        //初期化
        //-----------------------------------------------------------------------------------------------------
        int arrangementnumber = 0;
        int arrangementnumber_R = 0;
        String partnumber = "";
        String partnumber_R = "";
        int workmannumber = 0;
        String workinghours = "";
        String machinecode = "";
        String remarks = "";
        String workperformancedate = "";

        if (rs.next()) {
            arrangementnumber = rs.getInt("arrangementnumber"); //手配番号
            arrangementnumber_R = rs.getInt("arrangementnumber_R"); //手配番号_R
            partnumber = rs.getString("partnumber"); //手配番号
            partnumber_R = rs.getString("partnumber_R"); //手配番号_R

            // 日付フォーマット調整
            DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
            workperformancedate = dateFormat.format(rs.getTimestamp("workperformancedate")); //作業実績日

            workmannumber = rs.getInt("workmannumber"); //作業担当者
            workinghours = rs.getString("workinghours"); //日勤夜勤区分
            machinecode = rs.getString("machinecode"); //機械コード
            remarks = rs.getString("remarks"); //備考
        } else {
            // データが存在しないときの処理（ログ出力や例外）
            System.out.println("ID " + id + " に該当する baseworkinfo が見つかりませんでした。");
            // 必要なら return null; や throw new SQLException("データがありません");
        }
        rs.close();
        //-----------------------------------------------------------------------------------------------------
		try{
			this.getConnection();
			ps=db.prepareStatement("SELECT * FROM resultinfo WHERE baseworkinfo_id=?");
			ps.setInt(1, id);
			rs=ps.executeQuery();

			while (rs.next()) {
				//日付フォーマット調整

                if (flag == 1) {
                    // フラグが1の場合の処理
                    //flagが2の場合に1に変換
                    int flagValue = flag;
                    if (flagValue == 2) {
                        flagValue = 1;  // 2なら1に変換
                    }
                    csvWriter.append((flagValue) + ",");
                    csvWriter.append((arrangementnumber) + ",");
                    csvWriter.append((partnumber) + ",");
                    csvWriter.append((workperformancedate) + ",");
                    csvWriter.append((workmannumber) + ",");
                    csvWriter.append((workinghours) + ",");
                    csvWriter.append(rs.getInt("numbernodefectiveproducts") + ",");
                    csvWriter.append(rs.getInt("productloss") + ",");
                    csvWriter.append(rs.getInt("totalnumbers") + ",");
                    csvWriter.append(rs.getInt("achinemoldtrouble") + ",");
                    csvWriter.append(rs.getFloat("workmantime") + ",");
                    csvWriter.append(rs.getFloat("machinetime") + ",");
                    csvWriter.append((machinecode) + ",");
                    csvWriter.append((remarks) + ",");
                    csvWriter.append(rs.getString("defectclassificationcode1") + ",");
                    csvWriter.append(rs.getInt("numberdefects1") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode2") + ",");
                    csvWriter.append(rs.getInt("numberdefects2") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode3") + ",");
                    csvWriter.append(rs.getInt("numberdefects3") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode4") + ",");
                    csvWriter.append(rs.getString("numberdefects4") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode5") + ",");
                    csvWriter.append(rs.getString("numberdefects5") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode6") + ",");
                    csvWriter.append(rs.getString("numberdefects6") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode7") + ",");
                    csvWriter.append(rs.getString("numberdefects7") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode8") + ",");
                    csvWriter.append(rs.getString("numberdefects8") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode9") + ",");
                    csvWriter.append(rs.getString("numberdefects9") + ",");
                    csvWriter.append(rs.getString("sparepartnumber1") + ",");
                    csvWriter.append(rs.getString("sparepartnumber2") + ",");
                    csvWriter.append(rs.getString("sparepartnumber3") + ",");
                    csvWriter.append(rs.getString("sparenumberdefects1") + ",");
                    csvWriter.append(rs.getString("sparenumberdefects2") + ",");
                    csvWriter.append(rs.getString("sparenumberdefects3") + ",");
                   
                } else if (flag == 2) {
                    // フラグが2の場合の処理
                	
                    //flagが2の場合に1に変換
                    int flagValue = flag;
                    if (flagValue == 2) {
                        flagValue = 1;  // 2なら1に変換
                    }
                    
                    // `_R` なしのデータを別の行に出力
                    csvWriter.append((flagValue) + ",");
                    csvWriter.append((arrangementnumber) + ",");
                    csvWriter.append((partnumber) + ",");
                    csvWriter.append((workperformancedate) + ",");
                    csvWriter.append((workmannumber) + ",");
                    csvWriter.append((workinghours) + ",");
                    csvWriter.append(rs.getInt("numbernodefectiveproducts") + ",");
                    csvWriter.append(rs.getInt("productloss") + ",");
                    csvWriter.append(rs.getInt("totalnumbers") + ",");
                    csvWriter.append(rs.getInt("achinemoldtrouble") + ",");
                    csvWriter.append(rs.getFloat("workmantime") + ",");
                    csvWriter.append(rs.getFloat("machinetime") + ",");
                    csvWriter.append((machinecode) + ",");
                    csvWriter.append((remarks) + ",");
                    csvWriter.append(rs.getString("defectclassificationcode1") + ",");
                    csvWriter.append(rs.getInt("numberdefects1") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode2") + ",");
                    csvWriter.append(rs.getInt("numberdefects2") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode3") + ",");
                    csvWriter.append(rs.getInt("numberdefects3") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode4") + ",");
                    csvWriter.append(rs.getString("numberdefects4") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode5") + ",");
                    csvWriter.append(rs.getString("numberdefects5") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode6") + ",");
                    csvWriter.append(rs.getString("numberdefects6") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode7") + ",");
                    csvWriter.append(rs.getString("numberdefects7") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode8") + ",");
                    csvWriter.append(rs.getString("numberdefects8") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode9") + ",");
                    csvWriter.append(rs.getString("numberdefects9") + ",");
                    csvWriter.append(rs.getString("sparepartnumber1") + ",");
                    csvWriter.append(rs.getString("sparepartnumber2") + ",");
                    csvWriter.append(rs.getString("sparepartnumber3") + ",");
                    csvWriter.append(rs.getString("sparenumberdefects1") + ",");
                    csvWriter.append(rs.getString("sparenumberdefects2") + ",");
                    csvWriter.append(rs.getString("sparenumberdefects3") + ",");
                    
                    // 改行して次のデータへ
                    csvWriter.append("\n"); 
                    
                    // `_R` のデータを別の行に出力
                    csvWriter.append((flagValue) + ",");
                    csvWriter.append((arrangementnumber_R) + ",");
                    csvWriter.append((partnumber_R) + ",");
                    csvWriter.append((workperformancedate) + ",");
                    csvWriter.append((workmannumber) + ",");
                    csvWriter.append((workinghours) + ",");
                    csvWriter.append(rs.getInt("numbernodefectiveproducts_R") + ",");
                    csvWriter.append(rs.getInt("totalnumberdefects_R") + ",");
                    csvWriter.append(rs.getInt("productloss_R") + ",");
                    csvWriter.append(rs.getInt("totalnumbers_R") + ",");
                    csvWriter.append(rs.getInt("achinemoldtrouble") + ",");
                    csvWriter.append(rs.getFloat("workmantime_R") + ",");
                    csvWriter.append(rs.getFloat("machinetime_R") + ",");
                    csvWriter.append((machinecode) + ",");
                    csvWriter.append((remarks) + ",");
                    csvWriter.append(rs.getString("defectclassificationcode1") + ",");
                    csvWriter.append(rs.getInt("numberdefects1_R") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode2") + ",");
                    csvWriter.append(rs.getInt("numberdefects2_R") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode3") + ",");
                    csvWriter.append(rs.getInt("numberdefects3_R") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode4") + ",");
                    csvWriter.append(rs.getString("numberdefects4_R") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode5") + ",");
                    csvWriter.append(rs.getString("numberdefects5_R") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode6") + ",");
                    csvWriter.append(rs.getString("numberdefects6_R") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode7") + ",");
                    csvWriter.append(rs.getString("numberdefects7_R") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode8") + ",");
                    csvWriter.append(rs.getString("numberdefects8_R") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode9") + ",");
                    csvWriter.append(rs.getString("numberdefects9_R") + ",");
                    csvWriter.append(rs.getString("sparepartnumber1") + ",");
                    csvWriter.append(rs.getString("sparepartnumber2") + ",");
                    csvWriter.append(rs.getString("sparepartnumber3") + ",");
                    csvWriter.append(rs.getString("sparenumberdefects1") + ",");
                    csvWriter.append(rs.getString("sparenumberdefects2") + ",");
                    csvWriter.append(rs.getString("sparenumberdefects3") + ",");
                }
                csvWriter.append("\n");
	        }
	    } catch (SQLException | NamingException e) {
	        e.printStackTrace();
	    } finally {
	        this.disconnect();
	    }
	    return baseworkinfo;
	}
}