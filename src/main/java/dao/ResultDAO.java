package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import model.ResultInfo;

public class ResultDAO {
	private Connection db;
	private PreparedStatement ps;
	private ResultSet rs;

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
	public List<ResultInfo> findAll(){

		List<ResultInfo> resultinfoList=new ArrayList<>();
		
		try {
			this.getConnection();
			ps=db.prepareStatement("SELECT * FROM resultinfo ORDER BY id DESC");
			rs=ps.executeQuery();
			while(rs.next()){
				int id = rs.getInt("id");
			    int baseworkinfo_id = rs.getInt("baseworkinfo_id");
		        float achinemoldtrouble = rs.getFloat("achinemoldtrouble");
		        float breaktime = rs.getFloat("breaktime");
		        
		        float workmantime = rs.getFloat("workmantime");
		        float machinetime = rs.getFloat("machinetime");
		        String defectclassificationcode1 = rs.getString("defectclassificationcode1");
		        int numberdefects1 = rs.getInt("numberdefects1");
		        String defectclassificationcode2 = rs.getString("defectclassificationcode2");
		        int numberdefects2 = rs.getInt("numberdefects2");
		        String defectclassificationcode3 = rs.getString("defectclassificationcode3");
		        int numberdefects3 = rs.getInt("numberdefects3");
		        String defectclassificationcode4 = rs.getString("defectclassificationcode4");
		        String numberdefects4 = rs.getString("numberdefects4");
		        String defectclassificationcode5 = rs.getString("defectclassificationcode5");
		        String numberdefects5 = rs.getString("numberdefects5");
		        String defectclassificationcode6 = rs.getString("defectclassificationcode6");
		        String numberdefects6 = rs.getString("numberdefects6");
		        String defectclassificationcode7 = rs.getString("defectclassificationcode7");
		        String numberdefects7 = rs.getString("numberdefects7");
		        String defectclassificationcode8 = rs.getString("defectclassificationcode8");
		        String numberdefects8 = rs.getString("numberdefects8");
		        String defectclassificationcode9 = rs.getString("defectclassificationcode9");
		        String numberdefects9 = rs.getString("numberdefects9");
		        int productloss = rs.getInt("productloss");
		        int numberdefects = rs.getInt("numberdefects");
		        int numbernodefectiveproducts = rs.getInt("numbernodefectiveproducts");
		        int totalnumbers = rs.getInt("totalnumbers");
		        String sparepartnumber1 = rs.getString("sparepartnumber1");
		        String sparepartnumber2 = rs.getString("sparepartnumber2");
		        String sparepartnumber3 = rs.getString("sparepartnumber3");
		        String sparenumberdefects1 = rs.getString("sparenumberdefects1");
		        String sparenumberdefects2 = rs.getString("sparenumberdefects2");
		        String sparenumberdefects3 = rs.getString("sparenumberdefects3");
		
		        float workmantime_R = rs.getFloat("workmantime_R");
		        float machinetime_R = rs.getFloat("machinetime_R");
		        String defectclassificationcode1_R = rs.getString("defectclassificationcode1_R");
		        int numberdefects1_R = rs.getInt("numberdefects1_R");
		        String defectclassificationcode2_R = rs.getString("defectclassificationcode2_R");
		        int numberdefects2_R = rs.getInt("numberdefects2_R");
		        String defectclassificationcode3_R = rs.getString("defectclassificationcode3_R");
		        int numberdefects3_R = rs.getInt("numberdefects3_R");
		        String defectclassificationcode4_R = rs.getString("defectclassificationcode4_R");
		        String numberdefects4_R = rs.getString("numberdefects4_R");
		        String defectclassificationcode5_R = rs.getString("defectclassificationcode5_R");
		        String numberdefects5_R = rs.getString("numberdefects5_R");
		        String defectclassificationcode6_R = rs.getString("defectclassificationcode6_R");
		        String numberdefects6_R = rs.getString("numberdefects6_R");
		        String defectclassificationcode7_R = rs.getString("defectclassificationcode7_R");
		        String numberdefects7_R = rs.getString("numberdefects7_R");
		        String defectclassificationcode8_R = rs.getString("defectclassificationcode8_R");
		        String numberdefects8_R = rs.getString("numberdefects8_R");
		        String defectclassificationcode9_R = rs.getString("defectclassificationcode9_R");
		        String numberdefects9_R = rs.getString("numberdefects9_R");
		        int productloss_R = rs.getInt("productloss_R");
		        int numberdefects_R = rs.getInt("numberdefects_R");
		        int numbernodefectiveproducts_R = rs.getInt("numbernodefectiveproducts_R");
		        int totalnumbers_R = rs.getInt("totalnumbers_R");
		        String sparepartnumber1_R = rs.getString("sparepartnumber1_R");
		        String sparepartnumber2_R = rs.getString("sparepartnumber2_R");
		        String sparepartnumber3_R = rs.getString("sparepartnumber3_R");
		        String sparenumberdefects1_R = rs.getString("sparenumberdefects1_R");
		        String sparenumberdefects2_R = rs.getString("sparenumberdefects2_R");
		        String sparenumberdefects3_R = rs.getString("sparenumberdefects3_R");
				
		        ResultInfo resultinfo = new ResultInfo(
						id,baseworkinfo_id,achinemoldtrouble,breaktime,
						workmantime,machinetime,
					    defectclassificationcode1,numberdefects1,defectclassificationcode2,numberdefects2,
					    defectclassificationcode3,numberdefects3,defectclassificationcode4,numberdefects4,
					    defectclassificationcode5,numberdefects5,defectclassificationcode6,numberdefects6,
					    defectclassificationcode7,numberdefects7,defectclassificationcode8,numberdefects8,
					    defectclassificationcode9,numberdefects9,
					    productloss, numberdefects, numbernodefectiveproducts, totalnumbers,
					    sparepartnumber1,sparepartnumber2,sparepartnumber3,
					    sparenumberdefects1,sparenumberdefects2,sparenumberdefects3,

					    workmantime_R,machinetime_R,
					    defectclassificationcode1_R,numberdefects1_R,defectclassificationcode2_R,numberdefects2_R,
					    defectclassificationcode3_R,numberdefects3_R,defectclassificationcode4_R,numberdefects4_R,
					    defectclassificationcode5_R,numberdefects5_R,defectclassificationcode6_R,numberdefects6_R,
					    defectclassificationcode7_R,numberdefects7_R,defectclassificationcode8_R,numberdefects8_R,
					    defectclassificationcode9_R,numberdefects9_R,
					    productloss_R,numberdefects_R,numbernodefectiveproducts_R,totalnumbers_R,
					    sparepartnumber1_R,sparepartnumber2_R,sparepartnumber3_R,
					    sparenumberdefects1_R,sparenumberdefects2_R,sparenumberdefects3_R
					);
				
		        resultinfoList.add(resultinfo);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return resultinfoList;
	}
	
	public ResultInfo findOne(int baseworkinfo_id, ResultInfo resultinfo){
		try{
			this.getConnection();
			ps=db.prepareStatement("SELECT * FROM resultinfo WHERE baseworkinfo_id=?");
			ps.setInt(1, baseworkinfo_id);
			rs=ps.executeQuery();
			if(rs.next()){
				
		        float achinemoldtrouble = rs.getFloat("achinemoldtrouble");
		        float breaktime = rs.getFloat("breaktime");
			   
		        float workmantime = rs.getFloat("workmantime");
		        float machinetime = rs.getFloat("machinetime");
		        String defectclassificationcode1 = rs.getString("defectclassificationcode1");
		        int numberdefects1 = rs.getInt("numberdefects1");
		        String defectclassificationcode2 = rs.getString("defectclassificationcode2");
		        int numberdefects2 = rs.getInt("numberdefects2");
		        String defectclassificationcode3 = rs.getString("defectclassificationcode3");
		        int numberdefects3 = rs.getInt("numberdefects3");
		        String defectclassificationcode4 = rs.getString("defectclassificationcode4");
		        String numberdefects4 = rs.getString("numberdefects4");
		        String defectclassificationcode5 = rs.getString("defectclassificationcode5");
		        String numberdefects5 = rs.getString("numberdefects5");
		        String defectclassificationcode6 = rs.getString("defectclassificationcode6");
		        String numberdefects6 = rs.getString("numberdefects6");
		        String defectclassificationcode7 = rs.getString("defectclassificationcode7");
		        String numberdefects7 = rs.getString("numberdefects7");
		        String defectclassificationcode8 = rs.getString("defectclassificationcode8");
		        String numberdefects8 = rs.getString("numberdefects8");
		        String defectclassificationcode9 = rs.getString("defectclassificationcode9");
		        String numberdefects9 = rs.getString("numberdefects9");
		        int productloss = rs.getInt("productloss");
		        int numberdefects = rs.getInt("numberdefects");
		        int numbernodefectiveproducts = rs.getInt("numbernodefectiveproducts");
		        int totalnumbers = rs.getInt("totalnumbers");
		        String sparepartnumber1 = rs.getString("sparepartnumber1");
		        String sparepartnumber2 = rs.getString("sparepartnumber2");
		        String sparepartnumber3 = rs.getString("sparepartnumber3");
		        String sparenumberdefects1 = rs.getString("sparenumberdefects1");
		        String sparenumberdefects2 = rs.getString("sparenumberdefects2");
		        String sparenumberdefects3 = rs.getString("sparenumberdefects3");
		
		        float workmantime_R = rs.getFloat("workmantime_R");
		        float machinetime_R = rs.getFloat("machinetime_R");
		        String defectclassificationcode1_R = rs.getString("defectclassificationcode1_R");
		        int numberdefects1_R = rs.getInt("numberdefects1_R");
		        String defectclassificationcode2_R = rs.getString("defectclassificationcode2_R");
		        int numberdefects2_R = rs.getInt("numberdefects2_R");
		        String defectclassificationcode3_R = rs.getString("defectclassificationcode3_R");
		        int numberdefects3_R = rs.getInt("numberdefects3_R");
		        String defectclassificationcode4_R = rs.getString("defectclassificationcode4_R");
		        String numberdefects4_R = rs.getString("numberdefects4_R");
		        String defectclassificationcode5_R = rs.getString("defectclassificationcode5_R");
		        String numberdefects5_R = rs.getString("numberdefects5_R");
		        String defectclassificationcode6_R = rs.getString("defectclassificationcode6_R");
		        String numberdefects6_R = rs.getString("numberdefects6_R");
		        String defectclassificationcode7_R = rs.getString("defectclassificationcode7_R");
		        String numberdefects7_R = rs.getString("numberdefects7_R");
		        String defectclassificationcode8_R = rs.getString("defectclassificationcode8_R");
		        String numberdefects8_R = rs.getString("numberdefects8_R");
		        String defectclassificationcode9_R = rs.getString("defectclassificationcode9_R");
		        String numberdefects9_R = rs.getString("numberdefects9_R");
		        int productloss_R = rs.getInt("productloss_R");
		        int numberdefects_R = rs.getInt("numberdefects_R");
		        int numbernodefectiveproducts_R = rs.getInt("numbernodefectiveproducts_R");
		        int totalnumbers_R = rs.getInt("totalnumbers_R");
		        String sparepartnumber1_R = rs.getString("sparepartnumber1_R");
		        String sparepartnumber2_R = rs.getString("sparepartnumber2_R");
		        String sparepartnumber3_R = rs.getString("sparepartnumber3_R");
		        String sparenumberdefects1_R = rs.getString("sparenumberdefects1_R");
		        String sparenumberdefects2_R = rs.getString("sparenumberdefects2_R");
		        String sparenumberdefects3_R = rs.getString("sparenumberdefects3_R");
		        
		        resultinfo = new ResultInfo(
						baseworkinfo_id,achinemoldtrouble,breaktime,
						workmantime,machinetime,
					    defectclassificationcode1,numberdefects1,defectclassificationcode2,numberdefects2,
					    defectclassificationcode3,numberdefects3,defectclassificationcode4,numberdefects4,
					    defectclassificationcode5,numberdefects5,defectclassificationcode6,numberdefects6,
					    defectclassificationcode7,numberdefects7,defectclassificationcode8,numberdefects8,
					    defectclassificationcode9,numberdefects9,
					    productloss, numberdefects, numbernodefectiveproducts, totalnumbers,
					    sparepartnumber1,sparepartnumber2,sparepartnumber3,
					    sparenumberdefects1,sparenumberdefects2,sparenumberdefects3,

					    workmantime_R,machinetime_R,
					    defectclassificationcode1_R,numberdefects1_R,defectclassificationcode2_R,numberdefects2_R,
					    defectclassificationcode3_R,numberdefects3_R,defectclassificationcode4_R,numberdefects4_R,
					    defectclassificationcode5_R,numberdefects5_R,defectclassificationcode6_R,numberdefects6_R,
					    defectclassificationcode7_R,numberdefects7_R,defectclassificationcode8_R,numberdefects8_R,
					    defectclassificationcode9_R,numberdefects9_R,
					    productloss_R,numberdefects_R,numbernodefectiveproducts_R,totalnumbers_R,
					    sparepartnumber1_R,sparepartnumber2_R,sparepartnumber3_R,
					    sparenumberdefects1_R,sparenumberdefects2_R,sparenumberdefects3_R
			            );
				
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return resultinfo;
	}
	
	public boolean updateOne(ResultInfo resultinfo){
		try{
			this.getConnection();
			ps = db.prepareStatement(
		            "UPDATE resultinfo SET "
		            		+ "achinemoldtrouble=?, breaktime=?,"
		            		+ "workmantime=?, machinetime=?, "
		            		+ "defectclassificationcode1=?, numberdefects1=?, defectclassificationcode2=?, numberdefects2=?, "
		                    + "defectclassificationcode3=?, numberdefects3=?, defectclassificationcode4=?, numberdefects4=?, "
		                    + "defectclassificationcode5=?, numberdefects5=?, defectclassificationcode6=?, numberdefects6=?, "
		                    + "defectclassificationcode7=?, numberdefects7=?, defectclassificationcode8=?, numberdefects8=?, "
		                    + "defectclassificationcode9=?, numberdefects9=?, "
		                    + "productloss=?, numberdefects=?, numbernodefectiveproducts=?, totalnumbers=?, "
		                    + "sparepartnumber1=?, sparepartnumber2=?, sparepartnumber3=?, "
		                    + "sparenumberdefects1=?, sparenumberdefects2=?, sparenumberdefects3=?, "
		                    + "workmantime_R=?, machinetime_R=?, "
		                    + "defectclassificationcode1_R=?, numberdefects1_R=?, defectclassificationcode2_R=?, numberdefects2_R=?, "
		                    + "defectclassificationcode3_R=?, numberdefects3_R=?, defectclassificationcode4_R=?, numberdefects4_R=?, "
		                    + "defectclassificationcode5_R=?, numberdefects5_R=?, defectclassificationcode6_R=?, numberdefects6_R=?, "
		                    + "defectclassificationcode7_R=?, numberdefects7_R=?, defectclassificationcode8_R=?, numberdefects8_R=?, "
		                    + "defectclassificationcode9_R=?, numberdefects9_R=?, "
		                    + "productloss_R=?, numberdefects_R=?, numbernodefectiveproducts_R=?, totalnumbers_R=?, "
		                    + "sparepartnumber1_R=?, sparepartnumber2_R=?, sparepartnumber3_R=?, "
		                    + "sparenumberdefects1_R=?, sparenumberdefects2_R=?, sparenumberdefects3_R=? "
		                    + "WHERE baseworkinfo_id = ?"
		                );
			
	        int idx = 1;
	        ps.setFloat(idx++, resultinfo.getAchinemoldtrouble());
	        ps.setFloat(idx++, resultinfo.getBreaktime());
	        ps.setFloat(idx++, resultinfo.getWorkmantime());
	        ps.setFloat(idx++, resultinfo.getMachinetime());

	        ps.setString(idx++, resultinfo.getDefectclassificationcode1());
	        ps.setInt(idx++, resultinfo.getNumberdefects1());
	        ps.setString(idx++, resultinfo.getDefectclassificationcode2());
	        ps.setInt(idx++, resultinfo.getNumberdefects2());

	        ps.setString(idx++, resultinfo.getDefectclassificationcode3());
	        ps.setInt(idx++, resultinfo.getNumberdefects3());
	        ps.setString(idx++, resultinfo.getDefectclassificationcode4());
	        ps.setString(idx++, resultinfo.getNumberdefects4());
	        ps.setString(idx++, resultinfo.getDefectclassificationcode5());
	        ps.setString(idx++, resultinfo.getNumberdefects5());

	        ps.setString(idx++, resultinfo.getDefectclassificationcode6());
	        ps.setString(idx++, resultinfo.getNumberdefects6());
	        ps.setString(idx++, resultinfo.getDefectclassificationcode7());
	        ps.setString(idx++, resultinfo.getNumberdefects7());
	        ps.setString(idx++, resultinfo.getDefectclassificationcode8());
	        ps.setString(idx++, resultinfo.getNumberdefects8());
	        ps.setString(idx++, resultinfo.getDefectclassificationcode9());
	        ps.setString(idx++, resultinfo.getNumberdefects9());

	        ps.setInt(idx++, resultinfo.getProductloss());
	        ps.setInt(idx++, resultinfo.getNumberdefects());
	        ps.setInt(idx++, resultinfo.getNumbernodefectiveproducts());
	        ps.setInt(idx++, resultinfo.getTotalnumbers());

	        ps.setString(idx++, resultinfo.getSparepartnumber1());
	        ps.setString(idx++, resultinfo.getSparepartnumber2());
	        ps.setString(idx++, resultinfo.getSparepartnumber3());

	        ps.setString(idx++, resultinfo.getSparenumberdefects1());
	        ps.setString(idx++, resultinfo.getSparenumberdefects2());
	        ps.setString(idx++, resultinfo.getSparenumberdefects3());

	        ps.setFloat(idx++, resultinfo.getWorkmantime_R());
	        ps.setFloat(idx++, resultinfo.getMachinetime_R());

	        ps.setString(idx++, resultinfo.getDefectclassificationcode1_R());
	        ps.setInt(idx++, resultinfo.getNumberdefects1_R());
	        ps.setString(idx++, resultinfo.getDefectclassificationcode2_R());
	        ps.setInt(idx++, resultinfo.getNumberdefects2_R());

	        ps.setString(idx++, resultinfo.getDefectclassificationcode3_R());
	        ps.setInt(idx++, resultinfo.getNumberdefects3_R());
	        ps.setString(idx++, resultinfo.getDefectclassificationcode4_R());
	        ps.setString(idx++, resultinfo.getNumberdefects4_R());

	        ps.setString(idx++, resultinfo.getDefectclassificationcode5_R());
	        ps.setString(idx++, resultinfo.getNumberdefects5_R());
	        ps.setString(idx++, resultinfo.getDefectclassificationcode6_R());
	        ps.setString(idx++, resultinfo.getNumberdefects6_R());

	        ps.setString(idx++, resultinfo.getDefectclassificationcode7_R());
	        ps.setString(idx++, resultinfo.getNumberdefects7_R());
	        ps.setString(idx++, resultinfo.getDefectclassificationcode8_R());
	        ps.setString(idx++, resultinfo.getNumberdefects8_R());

	        ps.setString(idx++, resultinfo.getDefectclassificationcode9_R());
	        ps.setString(idx++, resultinfo.getNumberdefects9_R());

	        ps.setInt(idx++, resultinfo.getProductloss_R());
	        ps.setInt(idx++, resultinfo.getNumberdefects_R());
	        ps.setInt(idx++, resultinfo.getNumbernodefectiveproducts_R());
	        ps.setInt(idx++, resultinfo.getTotalnumbers_R());

	        ps.setString(idx++, resultinfo.getSparepartnumber1_R());
	        ps.setString(idx++, resultinfo.getSparepartnumber2_R());
	        ps.setString(idx++, resultinfo.getSparepartnumber3_R());

	        ps.setString(idx++, resultinfo.getSparenumberdefects1_R());
	        ps.setString(idx++, resultinfo.getSparenumberdefects2_R());
	        ps.setString(idx++, resultinfo.getSparenumberdefects3_R());

	        // WHERE baseworkinfo_id = ?" 
	        ps.setInt(idx++, resultinfo.getBaseworkinfo_id());

	        int result = ps.executeUpdate();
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
	
	
	private static final String AGGREGATE_SQL = 
		      "SELECT "
		    + "SUM(achinemoldtrouble) AS total_achinemoldtrouble, SUM(breaktime) AS total_breaktime, "
		    + "SUM(workmantime) AS total_workmantime, SUM(machinetime) AS total_machinetime, "
		    + "SUM(numberdefects1) AS total_defects1, SUM(numberdefects2) AS total_defects2, "
		    + "SUM(numberdefects3) AS total_defects3, SUM(numberdefects4) AS total_defects4, "
		    + "SUM(numberdefects5) AS total_defects5, SUM(numberdefects6) AS total_defects6, "
		    + "SUM(numberdefects7) AS total_defects7, SUM(numberdefects8) AS total_defects8, "
		    + "SUM(numberdefects9) AS total_defects9, "
		    + "SUM(productloss) AS total_productloss, SUM(numberdefects) AS total_numberdefects, "
		    + "SUM(numbernodefectiveproducts) AS total_nodefective, SUM(totalnumbers) AS total_totalnumbers, "
		    + "SUM(sparenumberdefects1) AS total_sparenumberdefects1, SUM(sparenumberdefects2) AS total_sparenumberdefects2, "
		    + "SUM(sparenumberdefects3) AS total_sparenumberdefects3, "
		    + "SUM(workmantime_R) AS total_workmantime_R, SUM(machinetime_R) AS total_machinetime_R, "
		    + "SUM(numberdefects1_R) AS total_defects1_R, SUM(numberdefects2_R) AS total_defects2_R, "
		    + "SUM(numberdefects3_R) AS total_defects3_R, SUM(numberdefects4_R) AS total_defects4_R, "
		    + "SUM(numberdefects5_R) AS total_defects5_R, SUM(numberdefects6_R) AS total_defects6_R, "
		    + "SUM(numberdefects7_R) AS total_defects7_R, SUM(numberdefects8_R) AS total_defects8_R, "
		    + "SUM(numberdefects9_R) AS total_defects9_R, "
		    + "SUM(productloss_R) AS total_productloss_R, SUM(numberdefects_R) AS total_numberdefects_R, "
		    + "SUM(numbernodefectiveproducts_R) AS total_nodefective_R, SUM(totalnumbers_R) AS total_totalnumbers_R, "
		    + "SUM(sparenumberdefects1_R) AS total_sparenumberdefects1_R, "
		    + "SUM(sparenumberdefects2_R) AS total_sparenumberdefects2_R, "
		    + "SUM(sparenumberdefects3_R) AS total_sparenumberdefects3_R "
		    + "FROM hourlyworkinfo WHERE baseworkinfo_id = ?";

	public boolean existsResultInfo(int baseworkinfo_id){
		
		try{
			this.getConnection();
			ps=db.prepareStatement("SELECT COUNT(*) FROM resultinfo WHERE baseworkinfo_id = ?");
			ps.setInt(1, baseworkinfo_id);
			try (ResultSet rs = ps.executeQuery()) {
	            return rs.next() && rs.getInt(1) > 0;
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
	
	public boolean updateResultInfo(int baseworkinfo_id, int totalAchinemoldtrouble,
		    int totalBreaktime, int totalWorkmantime, int totalMachinetime,
		    int totalDefects1, int totalDefects2, int totalDefects3, int totalDefects4, int totalDefects5, int totalDefects6,
		    int totalDefects7, int totalDefects8, int totalDefects9,
		    int totalProductloss, int totalNumberdefects, int totalNodefective, int totalTotalnumbers,
		    int totalSparenumberdefects1, int totalSparenumberdefects2, int totalSparenumberdefects3,
		    int totalWorkmantimeR, int totalMachinetimeR,
		    int totalDefects1R, int totalDefects2R, int totalDefects3R, int totalDefects4R, int totalDefects5R, int totalDefects6R,
		    int totalDefects7R, int totalDefects8R, int totalDefects9R,
		    int totalProductlossR, int totalNumberdefectsR, int totalNodefectiveR, int totalTotalnumbersR,
		    int totalSparenumberdefects1R, int totalSparenumberdefects2R, int totalSparenumberdefects3R
		    ) throws SQLException {
		
		try{
			this.getConnection();
			ps = db.prepareStatement(
		            "UPDATE resultinfo SET "
		            		+ "achinemoldtrouble=?, breaktime=?,"
		            		+ "workmantime=?, machinetime=?, "
		            		+ "numberdefects1=?,numberdefects2=?, numberdefects3=?,numberdefects4=?, "
		                    + "numberdefects5=?,numberdefects6=?, numberdefects7=?,numberdefects8=?, numberdefects9=?, "
		                    + "productloss=?, numberdefects=?, numbernodefectiveproducts=?, totalnumbers=?, "
		                    + "sparenumberdefects1=?, sparenumberdefects2=?, sparenumberdefects3=?, "
		                    + "workmantime_R=?, machinetime_R=?, "
		                    + "numberdefects1_R=?, numberdefects2_R=?, numberdefects3_R=?, numberdefects4_R=?, "
		                    + "numberdefects5_R=?, numberdefects6_R=?, numberdefects7_R=?, numberdefects8_R=?, numberdefects9_R=?, "
		                    + "productloss_R=?, numberdefects_R=?, numbernodefectiveproducts_R=?, totalnumbers_R=?, "
		                    + "sparenumberdefects1_R=?, sparenumberdefects2_R=?, sparenumberdefects3_R=? "
		                    + "WHERE baseworkinfo_id = ?"
		                );
			int i = 1;
			ps.setInt(i++, totalAchinemoldtrouble);
	        ps.setInt(i++, totalBreaktime);
	        ps.setInt(i++, totalWorkmantime);
	        ps.setInt(i++, totalMachinetime);
	        ps.setInt(i++, totalDefects1);
	        ps.setInt(i++, totalDefects2);
	        ps.setInt(i++, totalDefects3);
	        ps.setInt(i++, totalDefects4);
	        ps.setInt(i++, totalDefects5);
	        ps.setInt(i++, totalDefects6);
	        ps.setInt(i++, totalDefects7);
	        ps.setInt(i++, totalDefects8);
	        ps.setInt(i++, totalDefects9);
	        ps.setInt(i++, totalProductloss);
	        ps.setInt(i++, totalNumberdefects);
	        ps.setInt(i++, totalNodefective);
	        ps.setInt(i++, totalTotalnumbers);
	        ps.setInt(i++, totalSparenumberdefects1);
	        ps.setInt(i++, totalSparenumberdefects2);
	        ps.setInt(i++, totalSparenumberdefects3);
	        ps.setInt(i++, totalWorkmantimeR);
	        ps.setInt(i++, totalMachinetimeR);
	        ps.setInt(i++, totalDefects1R);
	        ps.setInt(i++, totalDefects2R);
	        ps.setInt(i++, totalDefects3R);
	        ps.setInt(i++, totalDefects4R);
	        ps.setInt(i++, totalDefects5R);
	        ps.setInt(i++, totalDefects6R);
	        ps.setInt(i++, totalDefects7R);
	        ps.setInt(i++, totalDefects8R);
	        ps.setInt(i++, totalDefects9R);
	        ps.setInt(i++, totalProductlossR);
	        ps.setInt(i++, totalNumberdefectsR);
	        ps.setInt(i++, totalNodefectiveR);
	        ps.setInt(i++, totalTotalnumbersR);
	        ps.setInt(i++, totalSparenumberdefects1R);
	        ps.setInt(i++, totalSparenumberdefects2R);
	        ps.setInt(i++, totalSparenumberdefects3R);
	        ps.setInt(i++, baseworkinfo_id);

	        ps.executeUpdate();
		
		}catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return true;
	}

	public void insertResultInfo(int baseworkinfo_id, int totalAchinemoldtrouble,
		    int totalBreaktime, int totalWorkmantime, int totalMachinetime,
		    int totalDefects1, int totalDefects2, int totalDefects3, int totalDefects4, int totalDefects5, int totalDefects6,
		    int totalDefects7, int totalDefects8, int totalDefects9,
		    int totalProductloss, int totalNumberdefects, int totalNodefective, int totalTotalnumbers,
		    int totalSparenumberdefects1, int totalSparenumberdefects2, int totalSparenumberdefects3,
		    int totalWorkmantimeR, int totalMachinetimeR,
		    int totalDefects1R, int totalDefects2R, int totalDefects3R, int totalDefects4R, int totalDefects5R, int totalDefects6R,
		    int totalDefects7R, int totalDefects8R, int totalDefects9R,
		    int totalProductlossR, int totalNumberdefectsR, int totalNodefectiveR, int totalTotalnumbersR,
		    int totalSparenumberdefects1R, int totalSparenumberdefects2R, int totalSparenumberdefects3R
		    ) throws SQLException {
		
	    try {
	        this.getConnection();
	        ps = db.prepareStatement(
	        		"INSERT INTO resultinfo ("
	        	            + "baseworkinfo_id, achinemoldtrouble, breaktime, workmantime, machinetime, "
	        	            + "numberdefects1, numberdefects2, numberdefects3, numberdefects4, numberdefects5, numberdefects6, "
	        	            + "numberdefects7, numberdefects8, numberdefects9, "
	        	            + "productloss, numberdefects, numbernodefectiveproducts, totalnumbers, "
	        	            + "sparenumberdefects1, sparenumberdefects2, sparenumberdefects3, "
	        	            + "workmantime_R, machinetime_R, "
	        	            + "numberdefects1_R, numberdefects2_R, numberdefects3_R, numberdefects4_R, numberdefects5_R, numberdefects6_R, "
	        	            + "numberdefects7_R, numberdefects8_R, numberdefects9_R, "
	        	            + "productloss_R, numberdefects_R, numbernodefectiveproducts_R, totalnumbers_R, "
	        	            + "sparenumberdefects1_R, sparenumberdefects2_R, sparenumberdefects3_R"
	        	            + ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"
	        );
	        
	        int i = 1;
	        ps.setInt(i++, baseworkinfo_id);
	        ps.setInt(i++, totalAchinemoldtrouble);
	        ps.setInt(i++, totalBreaktime);
	        ps.setInt(i++, totalWorkmantime);
	        ps.setInt(i++, totalMachinetime);
	        ps.setInt(i++, totalDefects1);
	        ps.setInt(i++, totalDefects2);
	        ps.setInt(i++, totalDefects3);
	        ps.setInt(i++, totalDefects4);
	        ps.setInt(i++, totalDefects5);
	        ps.setInt(i++, totalDefects6);
	        ps.setInt(i++, totalDefects7);
	        ps.setInt(i++, totalDefects8);
	        ps.setInt(i++, totalDefects9);
	        ps.setInt(i++, totalProductloss);
	        ps.setInt(i++, totalNumberdefects);
	        ps.setInt(i++, totalNodefective);
	        ps.setInt(i++, totalTotalnumbers);
	        ps.setInt(i++, totalSparenumberdefects1);
	        ps.setInt(i++, totalSparenumberdefects2);
	        ps.setInt(i++, totalSparenumberdefects3);
	        ps.setInt(i++, totalWorkmantimeR);
	        ps.setInt(i++, totalMachinetimeR);
	        ps.setInt(i++, totalDefects1R);
	        ps.setInt(i++, totalDefects2R);
	        ps.setInt(i++, totalDefects3R);
	        ps.setInt(i++, totalDefects4R);
	        ps.setInt(i++, totalDefects5R);
	        ps.setInt(i++, totalDefects6R);
	        ps.setInt(i++, totalDefects7R);
	        ps.setInt(i++, totalDefects8R);
	        ps.setInt(i++, totalDefects9R);
	        ps.setInt(i++, totalProductlossR);
	        ps.setInt(i++, totalNumberdefectsR);
	        ps.setInt(i++, totalNodefectiveR);
	        ps.setInt(i++, totalTotalnumbersR);
	        ps.setInt(i++, totalSparenumberdefects1R);
	        ps.setInt(i++, totalSparenumberdefects2R);
	        ps.setInt(i++, totalSparenumberdefects3R);

	        ps.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return;
	}

	public void upsertResultInfo(int baseworkinfo_id) throws SQLException, NamingException {
		this.getConnection();
		
	    // 1. 集計クエリ実行
		int totalAchinemoldtrouble = 0, totalBreaktime = 0, totalWorkmantime = 0, totalMachinetime = 0;
	    int totalDefects1 = 0, totalDefects2 = 0, totalDefects3 = 0, totalDefects4 = 0, totalDefects5 = 0, totalDefects6 = 0;
	    int totalDefects7 = 0, totalDefects8 = 0, totalDefects9 = 0;
	    int totalProductloss = 0, totalNumberdefects = 0, totalNodefective = 0, totalTotalnumbers = 0;
	    int totalSparenumberdefects1 = 0, totalSparenumberdefects2 = 0, totalSparenumberdefects3 = 0;
	    int totalWorkmantimeR = 0, totalMachinetimeR = 0;
	    int totalDefects1R = 0, totalDefects2R = 0, totalDefects3R = 0, totalDefects4R = 0, totalDefects5R = 0, totalDefects6R = 0;
	    int totalDefects7R = 0, totalDefects8R = 0, totalDefects9R = 0;
	    int totalProductlossR = 0, totalNumberdefectsR = 0, totalNodefectiveR = 0, totalTotalnumbersR = 0;
	    int totalSparenumberdefects1R = 0, totalSparenumberdefects2R = 0, totalSparenumberdefects3R = 0;

	    try (PreparedStatement ps = db.prepareStatement(AGGREGATE_SQL)) {
	        ps.setInt(1, baseworkinfo_id);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	            	totalAchinemoldtrouble = rs.getInt("total_achinemoldtrouble");
	                totalBreaktime = rs.getInt("total_breaktime");
	                totalWorkmantime = rs.getInt("total_workmantime");
	                totalMachinetime = rs.getInt("total_machinetime");
	                totalDefects1 = rs.getInt("total_defects1");
	                totalDefects2 = rs.getInt("total_defects2");
	                totalDefects3 = rs.getInt("total_defects3");
	                totalDefects4 = rs.getInt("total_defects4");
	                totalDefects5 = rs.getInt("total_defects5");
	                totalDefects6 = rs.getInt("total_defects6");
	                totalDefects7 = rs.getInt("total_defects7");
	                totalDefects8 = rs.getInt("total_defects8");
	                totalDefects9 = rs.getInt("total_defects9");
	                totalProductloss = rs.getInt("total_productloss");
	                totalNumberdefects = rs.getInt("total_numberdefects");
	                totalNodefective = rs.getInt("total_nodefective");
	                totalTotalnumbers = rs.getInt("total_totalnumbers");
	                totalSparenumberdefects1 = rs.getInt("total_sparenumberdefects1");
	                totalSparenumberdefects2 = rs.getInt("total_sparenumberdefects2");
	                totalSparenumberdefects3 = rs.getInt("total_sparenumberdefects3");
	                totalWorkmantimeR = rs.getInt("total_workmantime_R");
	                totalMachinetimeR = rs.getInt("total_machinetime_R");
	                totalDefects1R = rs.getInt("total_defects1_R");
	                totalDefects2R = rs.getInt("total_defects2_R");
	                totalDefects3R = rs.getInt("total_defects3_R");
	                totalDefects4R = rs.getInt("total_defects4_R");
	                totalDefects5R = rs.getInt("total_defects5_R");
	                totalDefects6R = rs.getInt("total_defects6_R");
	                totalDefects7R = rs.getInt("total_defects7_R");
	                totalDefects8R = rs.getInt("total_defects8_R");
	                totalDefects9R = rs.getInt("total_defects9_R");
	                totalProductlossR = rs.getInt("total_productloss_R");
	                totalNumberdefectsR = rs.getInt("total_numberdefects_R");
	                totalNodefectiveR = rs.getInt("total_nodefective_R");
	                totalTotalnumbersR = rs.getInt("total_totalnumbers_R");
	                totalSparenumberdefects1R = rs.getInt("total_sparenumberdefects1_R");
	                totalSparenumberdefects2R = rs.getInt("total_sparenumberdefects2_R");
	                totalSparenumberdefects3R = rs.getInt("total_sparenumberdefects3_R");
	            }
	        }
	    }

	    // 2. 存在チェック
	    boolean exists = existsResultInfo(baseworkinfo_id);

	    // 3. INSERT or UPDATE
	    if (exists) {
	    	System.out.println("RUN  : updateResultInfo実行");
	        updateResultInfo(baseworkinfo_id,
	        		totalAchinemoldtrouble, totalBreaktime, totalWorkmantime, totalMachinetime,
	                totalDefects1, totalDefects2, totalDefects3, totalDefects4, totalDefects5, totalDefects6,
	                totalDefects7, totalDefects8, totalDefects9,
	                totalProductloss, totalNumberdefects, totalNodefective, totalTotalnumbers,
	                totalSparenumberdefects1, totalSparenumberdefects2, totalSparenumberdefects3,
	                totalWorkmantimeR, totalMachinetimeR,
	                totalDefects1R, totalDefects2R, totalDefects3R, totalDefects4R, totalDefects5R, totalDefects6R,
	                totalDefects7R, totalDefects8R, totalDefects9R,
	                totalProductlossR, totalNumberdefectsR, totalNodefectiveR, totalTotalnumbersR,
	                totalSparenumberdefects1R, totalSparenumberdefects2R, totalSparenumberdefects3R
	        );
	    } else {
	    	System.out.println("RUN  : insertResultInfo実行");
	        insertResultInfo(baseworkinfo_id,
	        		totalAchinemoldtrouble, totalBreaktime, totalWorkmantime, totalMachinetime,
	                totalDefects1, totalDefects2, totalDefects3, totalDefects4, totalDefects5, totalDefects6,
	                totalDefects7, totalDefects8, totalDefects9,
	                totalProductloss, totalNumberdefects, totalNodefective, totalTotalnumbers,
	                totalSparenumberdefects1, totalSparenumberdefects2, totalSparenumberdefects3,
	                totalWorkmantimeR, totalMachinetimeR,
	                totalDefects1R, totalDefects2R, totalDefects3R, totalDefects4R, totalDefects5R, totalDefects6R,
	                totalDefects7R, totalDefects8R, totalDefects9R,
	                totalProductlossR, totalNumberdefectsR, totalNodefectiveR, totalTotalnumbersR,
	                totalSparenumberdefects1R, totalSparenumberdefects2R, totalSparenumberdefects3R
	        );
	    }
	}

}