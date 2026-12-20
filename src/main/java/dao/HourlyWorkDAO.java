package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import model.HourlyWorkInfo;

public class HourlyWorkDAO {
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
	public List<HourlyWorkInfo> findAll(){

		List<HourlyWorkInfo> hourlyworkinfoList=new ArrayList<>();
		try {
			this.getConnection();
			ps=db.prepareStatement("SELECT * FROM hourlyworkinfo ORDER BY id DESC");
			rs=ps.executeQuery();
			while(rs.next()){
				int id = rs.getInt("id");
			    int baseworkinfo_id = rs.getInt("baseworkinfo_id");
		        LocalTime starttime = rs.getTime("starttime").toLocalTime();
		        LocalTime endtime = rs.getTime("endtime").toLocalTime();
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
				
				HourlyWorkInfo hourlyworkinfo = new HourlyWorkInfo(
						id,baseworkinfo_id,starttime,endtime,achinemoldtrouble,breaktime,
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
				
				hourlyworkinfoList.add(hourlyworkinfo);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return hourlyworkinfoList;
	}
	
	public boolean insertOne(HourlyWorkInfo hourlyworkinfo){
	    try {
	        this.getConnection();
	        ps = db.prepareStatement(
	            "INSERT INTO hourlyworkinfo (" +
	            "baseworkinfo_id, starttime, endtime, achinemoldtrouble, breaktime, workmantime, machinetime, "+ 
	            "defectclassificationcode1, numberdefects1, defectclassificationcode2, numberdefects2, " +
	            "defectclassificationcode3, numberdefects3, defectclassificationcode4, numberdefects4, " +
	            "defectclassificationcode5, numberdefects5, defectclassificationcode6, numberdefects6, " +
	            "defectclassificationcode7, numberdefects7, defectclassificationcode8, numberdefects8, " +
	            "defectclassificationcode9, numberdefects9, " +
	            "productloss, numberdefects, numbernodefectiveproducts, totalnumbers, " +
	            "sparepartnumber1, sparepartnumber2, sparepartnumber3, " +
	            "sparenumberdefects1, sparenumberdefects2, sparenumberdefects3, " +
	            "workmantime_R, machinetime_R, "+ 
	            "defectclassificationcode1_R, numberdefects1_R, defectclassificationcode2_R, numberdefects2_R, " +
	            "defectclassificationcode3_R, numberdefects3_R, defectclassificationcode4_R, numberdefects4_R, " +
	            "defectclassificationcode5_R, numberdefects5_R, defectclassificationcode6_R, numberdefects6_R, " +
	            "defectclassificationcode7_R, numberdefects7_R, defectclassificationcode8_R, numberdefects8_R, " +
	            "defectclassificationcode9_R, numberdefects9_R, " +
	            "productloss_R, numberdefects_R, numbernodefectiveproducts_R, totalnumbers_R, " +
	            "sparepartnumber1_R, sparepartnumber2_R, sparepartnumber3_R, " +
	            "sparenumberdefects1_R, sparenumberdefects2_R, sparenumberdefects3_R" +
	            ") VALUES ("
	            + "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"
	            + "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"
	        );
	        
	        ps.setInt(1, hourlyworkinfo.getBaseworkinfo_id());
	        ps.setTime(2, Time.valueOf(hourlyworkinfo.getStarttime()));
	        ps.setTime(3, Time.valueOf(hourlyworkinfo.getEndtime()));
	        ps.setFloat(4, hourlyworkinfo.getAchinemoldtrouble());
	        ps.setFloat(5, hourlyworkinfo.getBreaktime());
	        ps.setFloat(6, hourlyworkinfo.getWorkmantime());
	        ps.setFloat(7, hourlyworkinfo.getMachinetime());

	        ps.setString(8, hourlyworkinfo.getDefectclassificationcode1());
	        ps.setInt(9, hourlyworkinfo.getNumberdefects1());
	        ps.setString(10, hourlyworkinfo.getDefectclassificationcode2());
	        ps.setInt(11, hourlyworkinfo.getNumberdefects2());
	        ps.setString(12, hourlyworkinfo.getDefectclassificationcode3());
	        ps.setInt(13, hourlyworkinfo.getNumberdefects3());
	        ps.setString(14, hourlyworkinfo.getDefectclassificationcode4());
	        ps.setString(15, hourlyworkinfo.getNumberdefects4());
	        ps.setString(16, hourlyworkinfo.getDefectclassificationcode5());
	        ps.setString(17, hourlyworkinfo.getNumberdefects5());
	        ps.setString(18, hourlyworkinfo.getDefectclassificationcode6());
	        ps.setString(19, hourlyworkinfo.getNumberdefects6());
	        ps.setString(20, hourlyworkinfo.getDefectclassificationcode7());
	        ps.setString(21, hourlyworkinfo.getNumberdefects7());
	        ps.setString(22, hourlyworkinfo.getDefectclassificationcode8());
	        ps.setString(23, hourlyworkinfo.getNumberdefects8());
	        ps.setString(24, hourlyworkinfo.getDefectclassificationcode9());
	        ps.setString(25, hourlyworkinfo.getNumberdefects9());
	        ps.setInt(26, hourlyworkinfo.getProductloss());
	        ps.setInt(27, hourlyworkinfo.getNumberdefects());
	        ps.setInt(28, hourlyworkinfo.getNumbernodefectiveproducts());
	        ps.setInt(29, hourlyworkinfo.getTotalnumbers());
	        ps.setString(30, hourlyworkinfo.getSparepartnumber1());
	        ps.setString(31, hourlyworkinfo.getSparepartnumber2());
	        ps.setString(32, hourlyworkinfo.getSparepartnumber3());
	        ps.setString(33, hourlyworkinfo.getSparenumberdefects1());
	        ps.setString(34, hourlyworkinfo.getSparenumberdefects2());
	        ps.setString(35, hourlyworkinfo.getSparenumberdefects3());
	        ps.setFloat(36, hourlyworkinfo.getWorkmantime_R());
	        ps.setFloat(37, hourlyworkinfo.getMachinetime_R());

	        ps.setString(38, hourlyworkinfo.getDefectclassificationcode1_R());
	        ps.setInt(39, hourlyworkinfo.getNumberdefects1_R());
	        ps.setString(40, hourlyworkinfo.getDefectclassificationcode2_R());
	        ps.setInt(41, hourlyworkinfo.getNumberdefects2_R());
	        ps.setString(42, hourlyworkinfo.getDefectclassificationcode3_R());
	        ps.setInt(43, hourlyworkinfo.getNumberdefects3_R());
	        ps.setString(44, hourlyworkinfo.getDefectclassificationcode4_R());
	        ps.setString(45, hourlyworkinfo.getNumberdefects4_R());
	        ps.setString(46, hourlyworkinfo.getDefectclassificationcode5_R());
	        ps.setString(47, hourlyworkinfo.getNumberdefects5_R());
	        ps.setString(48, hourlyworkinfo.getDefectclassificationcode6_R());
	        ps.setString(49, hourlyworkinfo.getNumberdefects6_R());
	        ps.setString(50, hourlyworkinfo.getDefectclassificationcode7_R());
	        ps.setString(51, hourlyworkinfo.getNumberdefects7_R());
	        ps.setString(52, hourlyworkinfo.getDefectclassificationcode8_R());
	        ps.setString(53, hourlyworkinfo.getNumberdefects8_R());
	        ps.setString(54, hourlyworkinfo.getDefectclassificationcode9_R());
	        ps.setString(55, hourlyworkinfo.getNumberdefects9_R());
	        ps.setInt(56, hourlyworkinfo.getProductloss_R());
	        ps.setInt(57, hourlyworkinfo.getNumberdefects_R());
	        ps.setInt(58, hourlyworkinfo.getNumbernodefectiveproducts_R());
	        ps.setInt(59, hourlyworkinfo.getTotalnumbers_R());
	        ps.setString(60, hourlyworkinfo.getSparepartnumber1_R());
	        ps.setString(61, hourlyworkinfo.getSparepartnumber2_R());
	        ps.setString(62, hourlyworkinfo.getSparepartnumber3_R());
	        ps.setString(63, hourlyworkinfo.getSparenumberdefects1_R());
	        ps.setString(64, hourlyworkinfo.getSparenumberdefects2_R());
	        ps.setString(65, hourlyworkinfo.getSparenumberdefects3_R());

			int result=ps.executeUpdate();
			if(result != 1){
				return false;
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
	
	public HourlyWorkInfo findOne(int baseworkinfo_id, LocalTime starttime, LocalTime endtime, HourlyWorkInfo hourlyworkinfo){
	
		try{
			this.getConnection();
			ps=db.prepareStatement("SELECT * FROM hourlyworkinfo WHERE baseworkinfo_id=?");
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

				hourlyworkinfo = new HourlyWorkInfo(
						baseworkinfo_id,starttime,endtime,achinemoldtrouble,breaktime,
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
	        } else {
	            // 該当がなかった場合、TimeZoneinsertfindOne を呼び出す
	        	hourlyworkinfo = this.TimeZonefindOne(baseworkinfo_id, starttime, endtime, hourlyworkinfo);
	        }
			
		}catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return hourlyworkinfo;
	}
	
	public boolean updateOne(HourlyWorkInfo hourlyworkinfo){
		try{
			this.getConnection();
			ps = db.prepareStatement(
		            "UPDATE hourlyworkinfo SET "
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
		                    + "WHERE baseworkinfo_id = ? AND starttime = ? AND endtime = ?"
		                );
			
	        int idx = 1;
	        ps.setFloat(idx++, hourlyworkinfo.getAchinemoldtrouble());
	        ps.setFloat(idx++, hourlyworkinfo.getBreaktime());
	        ps.setFloat(idx++, hourlyworkinfo.getWorkmantime());
	        ps.setFloat(idx++, hourlyworkinfo.getMachinetime());

	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode1());
	        ps.setInt(idx++, hourlyworkinfo.getNumberdefects1());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode2());
	        ps.setInt(idx++, hourlyworkinfo.getNumberdefects2());

	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode3());
	        ps.setInt(idx++, hourlyworkinfo.getNumberdefects3());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode4());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects4());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode5());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects5());

	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode6());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects6());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode7());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects7());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode8());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects8());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode9());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects9());

	        ps.setInt(idx++, hourlyworkinfo.getProductloss());
	        ps.setInt(idx++, hourlyworkinfo.getNumberdefects());
	        ps.setInt(idx++, hourlyworkinfo.getNumbernodefectiveproducts());
	        ps.setInt(idx++, hourlyworkinfo.getTotalnumbers());

	        ps.setString(idx++, hourlyworkinfo.getSparepartnumber1());
	        ps.setString(idx++, hourlyworkinfo.getSparepartnumber2());
	        ps.setString(idx++, hourlyworkinfo.getSparepartnumber3());

	        ps.setString(idx++, hourlyworkinfo.getSparenumberdefects1());
	        ps.setString(idx++, hourlyworkinfo.getSparenumberdefects2());
	        ps.setString(idx++, hourlyworkinfo.getSparenumberdefects3());

	        ps.setFloat(idx++, hourlyworkinfo.getWorkmantime_R());
	        ps.setFloat(idx++, hourlyworkinfo.getMachinetime_R());

	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode1_R());
	        ps.setInt(idx++, hourlyworkinfo.getNumberdefects1_R());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode2_R());
	        ps.setInt(idx++, hourlyworkinfo.getNumberdefects2_R());

	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode3_R());
	        ps.setInt(idx++, hourlyworkinfo.getNumberdefects3_R());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode4_R());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects4_R());

	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode5_R());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects5_R());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode6_R());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects6_R());

	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode7_R());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects7_R());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode8_R());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects8_R());

	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode9_R());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects9_R());

	        ps.setInt(idx++, hourlyworkinfo.getProductloss_R());
	        ps.setInt(idx++, hourlyworkinfo.getNumberdefects_R());
	        ps.setInt(idx++, hourlyworkinfo.getNumbernodefectiveproducts_R());
	        ps.setInt(idx++, hourlyworkinfo.getTotalnumbers_R());

	        ps.setString(idx++, hourlyworkinfo.getSparepartnumber1_R());
	        ps.setString(idx++, hourlyworkinfo.getSparepartnumber2_R());
	        ps.setString(idx++, hourlyworkinfo.getSparepartnumber3_R());

	        ps.setString(idx++, hourlyworkinfo.getSparenumberdefects1_R());
	        ps.setString(idx++, hourlyworkinfo.getSparenumberdefects2_R());
	        ps.setString(idx++, hourlyworkinfo.getSparenumberdefects3_R());

	        // WHERE baseworkinfo_id = ? AND starttime = ? AND endtime = ?" 
	        ps.setInt(idx++, hourlyworkinfo.getBaseworkinfo_id());
	        ps.setTime(idx++, Time.valueOf(hourlyworkinfo.getStarttime()));
	        ps.setTime(idx++, Time.valueOf(hourlyworkinfo.getEndtime()));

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
	
	public enum ProcessResult {
	    UPDATED,     // 既存レコードが時間帯変更により更新された
	    INSERTED,    // 新しいレコードが挿入された
	    NO_CHANGE    // 既存レコードあり、変更なしのためスルー
	}
	
	public ProcessResult TimeZoneInitial(int baseworkinfo_id, LocalTime starttime, LocalTime endtime, HourlyWorkInfo hourlyworkinfo) throws SQLException, NamingException {
	    this.getConnection();
	    
	    System.out.println("DEBUG: baseworkinfo_id   = " + baseworkinfo_id);
        System.out.println("DEBUG: 初期_開始時間 = " + starttime);
        System.out.println("DEBUG: 初期_終了時間 = " + endtime );
	    
	    try {
	        // baseworkinfo_id と starttime と endtime で該当レコードを絞り込む
	        ps = db.prepareStatement(
	            "SELECT id FROM hourlyworkinfo WHERE baseworkinfo_id = ? AND starttime = ? AND endtime = ?"
	        );
	        ps.setInt(1, baseworkinfo_id);
	        ps.setTime(2, Time.valueOf(starttime));
	        ps.setTime(3, Time.valueOf(endtime));
	        rs = ps.executeQuery();

	        if (rs.next()) {
	            // 既存レコードあり → 更新処理

	            // 更新対象のIDとその他フィールドを設定
	            hourlyworkinfo.setBaseworkinfo_id(baseworkinfo_id);
	            hourlyworkinfo.setStarttime(starttime);
	            hourlyworkinfo.setEndtime(endtime);

	            TimeZoneupdateOne(hourlyworkinfo);
	            System.out.println("DEBUG: 【更新】baseworkinfo_id: " + baseworkinfo_id);
	            return ProcessResult.UPDATED;

	        } else {
	            // レコードなし → 新規作成
	            hourlyworkinfo.setBaseworkinfo_id(baseworkinfo_id);
	            hourlyworkinfo.setStarttime(starttime);
	            hourlyworkinfo.setEndtime(endtime);

	            // 新規挿入
	            TimeZoneinsertOne(baseworkinfo_id, starttime, endtime, hourlyworkinfo);

	            System.out.println("DEBUG: 【新規登録】baseworkinfo_id: " + baseworkinfo_id);
	            return ProcessResult.INSERTED;
	        }

	    } finally {
	        if (rs != null) rs.close();
	        if (ps != null) ps.close();
	        if (db != null) db.close();
	    }
	}
	
	public ProcessResult TimeZoneSwitching(int baseworkinfo_id, LocalTime prevStarttime, LocalTime prevEndtime, HourlyWorkInfo hourlyworkinfo) throws SQLException, NamingException {
	    this.getConnection();
	    
        System.out.println("DEBUG: baseworkinfo_id   = " + baseworkinfo_id);
        System.out.println("DEBUG: 変更前_開始時間 = " + prevStarttime);
        System.out.println("DEBUG: 変更前_終了時間 = " + prevEndtime);
        
        LocalTime starttime = hourlyworkinfo.getStarttime();
        LocalTime endtime  = hourlyworkinfo.getEndtime();
        System.out.println("DEBUG: 変更先_開始時間 = " + starttime);
        System.out.println("DEBUG: 変更先_終了時間 = " + endtime );
	    
	    try {
	        // baseworkinfo_id と starttime と endtime で該当レコードを絞り込む
	        ps = db.prepareStatement(
	            "SELECT id FROM hourlyworkinfo WHERE baseworkinfo_id = ? AND starttime = ? AND endtime = ?"
	        );
	        ps.setInt(1, baseworkinfo_id);
	        ps.setTime(2, Time.valueOf(prevStarttime));
	        ps.setTime(3, Time.valueOf(prevEndtime));
	        rs = ps.executeQuery();

	        if (rs.next()) {
	            // 既存レコードあり → 更新処理

	            // 更新対象のIDとその他フィールドを設定
	            hourlyworkinfo.setBaseworkinfo_id(baseworkinfo_id);
	            hourlyworkinfo.setStarttime(prevStarttime);
	            hourlyworkinfo.setEndtime(prevEndtime);

	            TimeZoneupdateOne(hourlyworkinfo);
	            System.out.println("DEBUG: 【更新】baseworkinfo_id: " + baseworkinfo_id);
	            return ProcessResult.UPDATED;

	        } else {
	            // レコードなし → 新規作成
	            hourlyworkinfo.setBaseworkinfo_id(baseworkinfo_id);
	            hourlyworkinfo.setStarttime(prevStarttime);
	            hourlyworkinfo.setEndtime(prevEndtime);

	            // 新規挿入
	            TimeZoneinsertOne(baseworkinfo_id, prevStarttime, prevEndtime, hourlyworkinfo);

	            System.out.println("DEBUG: 【新規登録】baseworkinfo_id: " + baseworkinfo_id);
	            return ProcessResult.INSERTED;
	        }

	    } finally {
	        if (rs != null) rs.close();
	        if (ps != null) ps.close();
	        if (db != null) db.close();
	    }
	}
	
	public HourlyWorkInfo TimeZonefindOne(int baseworkinfo_id, LocalTime prevStarttime, LocalTime prevEndtime, HourlyWorkInfo hourlyworkinfo)throws SQLException, NamingException {
	    this.getConnection();
	    
        System.out.println("DEBUG: baseworkinfo_id = " + baseworkinfo_id);
        System.out.println("DEBUG: 検索_開始時間 = " + prevStarttime);
        System.out.println("DEBUG: 検索_終了時間 = " + prevEndtime);
        
	    try {
	        ps = db.prepareStatement(
	            "SELECT * FROM hourlyworkinfo WHERE baseworkinfo_id = ? AND starttime = ? AND endtime = ?"
	        );
	        ps.setInt(1, baseworkinfo_id);
	        ps.setTime(2, Time.valueOf(prevStarttime));
	        ps.setTime(3, Time.valueOf(prevEndtime));
	        rs = ps.executeQuery();

	        if (rs.next()) {
	        	System.out.println("DEBUG: 検索結果 = 検索先あり");
	            HourlyWorkInfo info = new HourlyWorkInfo();

	            info.setId(rs.getInt("id"));
	            info.setBaseworkinfo_id(baseworkinfo_id);
	            info.setStarttime(prevStarttime);
	            info.setEndtime(prevEndtime);
	            
	            info.setAchinemoldtrouble(rs.getFloat("achinemoldtrouble"));
	            info.setBreaktime(rs.getFloat("breaktime"));
	            
	            info.setWorkmantime(rs.getFloat("workmantime"));
	            info.setMachinetime(rs.getFloat("machinetime"));
	            info.setDefectclassificationcode1(rs.getString("defectclassificationcode1"));
	            info.setNumberdefects1(rs.getInt("numberdefects1"));
	            info.setDefectclassificationcode2(rs.getString("defectclassificationcode2"));
	            info.setNumberdefects2(rs.getInt("numberdefects2"));
	            info.setDefectclassificationcode3(rs.getString("defectclassificationcode3"));
	            info.setNumberdefects3(rs.getInt("numberdefects3"));
	            info.setDefectclassificationcode4(rs.getString("defectclassificationcode4"));
	            info.setNumberdefects4(rs.getString("numberdefects4"));
	            info.setDefectclassificationcode5(rs.getString("defectclassificationcode5"));
	            info.setNumberdefects5(rs.getString("numberdefects5"));
	            info.setDefectclassificationcode6(rs.getString("defectclassificationcode6"));
	            info.setNumberdefects6(rs.getString("numberdefects6"));
	            info.setDefectclassificationcode7(rs.getString("defectclassificationcode7"));
	            info.setNumberdefects7(rs.getString("numberdefects7"));
	            info.setDefectclassificationcode8(rs.getString("defectclassificationcode8"));
	            info.setNumberdefects8(rs.getString("numberdefects8"));
	            info.setDefectclassificationcode9(rs.getString("defectclassificationcode9"));
	            info.setNumberdefects9(rs.getString("numberdefects9"));
	            info.setProductloss(rs.getInt("productloss"));
	            info.setNumberdefects(rs.getInt("numberdefects"));
	            info.setNumbernodefectiveproducts(rs.getInt("numbernodefectiveproducts"));
	            info.setTotalnumbers(rs.getInt("totalnumbers"));
	            info.setSparepartnumber1(rs.getString("sparepartnumber1"));
	            info.setSparenumberdefects1(rs.getString("sparenumberdefects1"));
	            info.setSparepartnumber2(rs.getString("sparepartnumber2"));
	            info.setSparenumberdefects2(rs.getString("sparenumberdefects2"));
	            info.setSparepartnumber3(rs.getString("sparepartnumber3"));
	            info.setSparenumberdefects3(rs.getString("sparenumberdefects3"));

	            info.setWorkmantime_R(rs.getFloat("workmantime_R"));
	            info.setMachinetime_R(rs.getFloat("machinetime_R"));
	            info.setDefectclassificationcode1_R(rs.getString("defectclassificationcode1_R"));
	            info.setNumberdefects1_R(rs.getInt("numberdefects1_R"));
	            info.setDefectclassificationcode2_R(rs.getString("defectclassificationcode2_R"));
	            info.setNumberdefects2_R(rs.getInt("numberdefects2_R"));
	            info.setDefectclassificationcode3_R(rs.getString("defectclassificationcode3_R"));
	            info.setNumberdefects3_R(rs.getInt("numberdefects3_R"));
	            info.setDefectclassificationcode4_R(rs.getString("defectclassificationcode4_R"));
	            info.setNumberdefects4_R(rs.getString("numberdefects4_R"));
	            info.setDefectclassificationcode5_R(rs.getString("defectclassificationcode5_R"));
	            info.setNumberdefects5_R(rs.getString("numberdefects5_R"));
	            info.setDefectclassificationcode6_R(rs.getString("defectclassificationcode6_R"));
	            info.setNumberdefects6_R(rs.getString("numberdefects6_R"));
	            info.setDefectclassificationcode7_R(rs.getString("defectclassificationcode7_R"));
	            info.setNumberdefects7_R(rs.getString("numberdefects7_R"));
	            info.setDefectclassificationcode8_R(rs.getString("defectclassificationcode8_R"));
	            info.setNumberdefects8_R(rs.getString("numberdefects8_R"));
	            info.setDefectclassificationcode9_R(rs.getString("defectclassificationcode9_R"));
	            info.setNumberdefects9_R(rs.getString("numberdefects9_R"));
	            info.setProductloss_R(rs.getInt("productloss_R"));
	            info.setNumberdefects_R(rs.getInt("numberdefects_R"));
	            info.setNumbernodefectiveproducts_R(rs.getInt("numbernodefectiveproducts_R"));
	            info.setTotalnumbers_R(rs.getInt("totalnumbers_R"));
	            info.setSparepartnumber1_R(rs.getString("sparepartnumber1_R"));
	            info.setSparenumberdefects1_R(rs.getString("sparenumberdefects1_R"));
	            info.setSparepartnumber2_R(rs.getString("sparepartnumber2_R"));
	            info.setSparenumberdefects2_R(rs.getString("sparenumberdefects2_R"));
	            info.setSparepartnumber3_R(rs.getString("sparepartnumber3_R"));
	            info.setSparenumberdefects3_R(rs.getString("sparenumberdefects3_R"));
	            
	            return info;
	        } else {
	        	System.out.println("DEBUG: 検索結果 = 検索先なし");
	        	System.out.println("DEBUG: 【新規登録】検索先作成");
	            // 該当がなかった場合、TimeZoneinsertfindOne を呼び出す
	        	this.TimeZoneinsertfindOne(baseworkinfo_id, prevStarttime, prevEndtime, hourlyworkinfo);
	            
	            int returnfind = 0;
	        	
	        	returnfind += 1;
	        	 if (returnfind > 1) {
	        		 // ⬇ 再帰的に再度検索
	        		 System.out.println("DEBUG: 再検索開始");
	        		 return this.TimeZonefindOne(baseworkinfo_id, prevStarttime, prevEndtime, hourlyworkinfo);
	        	 }
	        }

	    } finally {
	        if (rs != null) rs.close();
	        if (ps != null) ps.close();
	        if (db != null) db.close();
	    }
		return hourlyworkinfo;
	}


	@SuppressWarnings("unused")  
	// 検索先にデータがある場合呼び出す用
	private void TimeZoneinsertOne(int baseworkinfo_id, LocalTime prevStarttime, LocalTime prevEndtime, HourlyWorkInfo info) throws SQLException, NamingException {
	    this.getConnection();  // DB接続（必要に応じて）

	    // デフォルト値の初期化
	    info.setBaseworkinfo_id(baseworkinfo_id);
	    info.setStarttime(prevStarttime);
	    info.setEndtime(prevEndtime);

	    Float Achinemoldtrouble = info.getAchinemoldtrouble();
	    if (Achinemoldtrouble == null) { info.setAchinemoldtrouble(0.0f);}
	    
	    Float Breaktime = info.getBreaktime();
	    if (Breaktime == null) { info.setBreaktime(0.0f);}
	    
	    Float Workmantime = info.getWorkmantime();
	    if (Workmantime == null) { info.setWorkmantime(0.0f);}
	    Float Machinetime = info.getMachinetime();
	    if (Machinetime == null) { info.setMachinetime(0.0f);}
	    
	    info.setDefectclassificationcode1("1010:強制廃棄");
	    int Numberdefects1 = info.getNumberdefects1();
	    if (Numberdefects1 == 0) { info.setNumberdefects1(0);}
	    info.setDefectclassificationcode2("1043:捨てｼｮｯﾄ");
	    int Numberdefects2 = info.getNumberdefects2();
	    if (Numberdefects2 == 0) { info.setNumberdefects2(0);}
	    info.setDefectclassificationcode3("1047:検査ｻﾝﾌﾟﾙ破棄");
	    int Numberdefects3 = info.getNumberdefects3();
	    if (Numberdefects3 == 0) { info.setNumberdefects3(0);}
	    String Defectclassificationcode4 = info.getDefectclassificationcode4();
	    if (Defectclassificationcode4 == "") { info.setDefectclassificationcode4("");}
	    String Numberdefects4 = info.getNumberdefects4();
	    if (Numberdefects4 == "") { info.setNumberdefects4("");}
	    String Defectclassificationcode5 = info.getDefectclassificationcode5();
	    if (Defectclassificationcode5 == "") { info.setDefectclassificationcode5("");}
	    String Numberdefects5 = info.getNumberdefects5();
	    if (Numberdefects5 == "") { info.setNumberdefects5("");}
	    String Defectclassificationcode6 = info.getDefectclassificationcode6();
	    if (Defectclassificationcode6 == "") { info.setDefectclassificationcode6("");}
	    String Numberdefects6 = info.getNumberdefects6();
	    if (Numberdefects6 == "") { info.setNumberdefects6("");}
	    String Defectclassificationcode7 = info.getDefectclassificationcode7();
	    if (Defectclassificationcode6 == "") { info.setDefectclassificationcode7("");}
	    String Numberdefects7 = info.getNumberdefects7();
	    if (Numberdefects7 == "") { info.setNumberdefects7("");}
	    String Defectclassificationcode8 = info.getDefectclassificationcode8();
	    if (Defectclassificationcode8 == "") { info.setDefectclassificationcode8("");}
	    String Numberdefects8 = info.getNumberdefects8();
	    if (Numberdefects6 == "") { info.setNumberdefects8("");}
	    String Defectclassificationcode9 = info.getDefectclassificationcode9();
	    if (Defectclassificationcode9 == "") { info.setDefectclassificationcode9("");}
	    String Numberdefects9 = info.getNumberdefects9();
	    if (Numberdefects9 == "") { info.setNumberdefects9("");}
	    
	    int Productloss = info.getProductloss();
	    if (Productloss == 0) { info.setProductloss(0);}
	    int Numberdefects = info.getNumberdefects();
	    if (Numberdefects == 0) { info.setNumberdefects(0);}
	    int Numbernodefectiveproducts = info.getNumbernodefectiveproducts();
	    if (Numbernodefectiveproducts == 0) { info.setNumbernodefectiveproducts(0);}
	    int Totalnumbers = info.getTotalnumbers();
	    if (Totalnumbers == 0) { info.setTotalnumbers(0);}

	    String Sparepartnumber1 = info.getSparepartnumber1();
	    if (Sparepartnumber1 == "") { info.setSparepartnumber1("");}
	    String Sparepartnumber2 = info.getSparepartnumber2();
	    if (Sparepartnumber2 == "") { info.setSparepartnumber2("");}
	    String Sparepartnumber3 = info.getSparepartnumber3();
	    if (Sparepartnumber3 == "") { info.setSparepartnumber3("");}
	    String Sparenumberdefects1 = info.getSparenumberdefects1();
	    if (Sparenumberdefects1 == "") { info.setSparenumberdefects1("");}
	    String Sparenumberdefects2 = info.getSparenumberdefects2();
	    if (Sparenumberdefects2 == "") { info.setSparenumberdefects2("");}
	    String Sparenumberdefects3 = info.getSparenumberdefects3();
	    if (Sparenumberdefects3 == "") { info.setSparenumberdefects3("");}

	    Float Workmantime_R = info.getWorkmantime_R();
	    if (Workmantime_R == null) { info.setWorkmantime_R(0.0f);}
	    Float Machinetime_R = info.getMachinetime_R();
	    if (Machinetime_R == null) { info.setMachinetime_R(0.0f);}

	    int Numberdefects1_R = info.getNumberdefects1_R();
	    if (Numberdefects1_R == 0) { info.setNumberdefects1_R(0);}
	    String Defectclassificationcode1_R = info.getDefectclassificationcode1_R();
	    if (Defectclassificationcode1_R == "") { info.setDefectclassificationcode1_R("");}
	    int Numberdefects2_R = info.getNumberdefects2_R();
	    if (Numberdefects2_R == 0) { info.setNumberdefects2_R(0);}
	    String Defectclassificationcode2_R = info.getDefectclassificationcode2_R();
	    if (Defectclassificationcode2_R == "") { info.setDefectclassificationcode2_R("");}
	    int Numberdefects3_R = info.getNumberdefects3_R();
	    if (Numberdefects3_R == 0) { info.setNumberdefects3_R(0);}
	    String Defectclassificationcode3_R = info.getDefectclassificationcode3_R();
	    if (Defectclassificationcode3_R == "") { info.setDefectclassificationcode3_R("");}
	    String Numberdefects4_R = info.getNumberdefects4_R();
	    if (Numberdefects4_R == "") { info.setNumberdefects4_R("");}
	    String Defectclassificationcode5_R = info.getDefectclassificationcode5_R();
	    if (Defectclassificationcode5_R == "") { info.setDefectclassificationcode5_R("");}
	    String Numberdefects5_R = info.getNumberdefects5_R();
	    if (Numberdefects5_R == "") { info.setNumberdefects5_R("");}
	    String Defectclassificationcode6_R = info.getDefectclassificationcode6_R();
	    if (Defectclassificationcode6_R == "") { info.setDefectclassificationcode6_R("");}
	    String Numberdefects6_R = info.getNumberdefects6_R();
	    if (Numberdefects6_R == "") { info.setNumberdefects6_R("");}
	    String Defectclassificationcode7_R = info.getDefectclassificationcode7_R();
	    if (Defectclassificationcode6_R == "") { info.setDefectclassificationcode7_R("");}
	    String Numberdefects7_R = info.getNumberdefects7_R();
	    if (Numberdefects7 == "") { info.setNumberdefects7_R("");}
	    String Defectclassificationcode8_R = info.getDefectclassificationcode8_R();
	    if (Defectclassificationcode8_R == "") { info.setDefectclassificationcode8_R("");}
	    String Numberdefects8_R = info.getNumberdefects8_R();
	    if (Numberdefects6 == "") { info.setNumberdefects8_R("");}
	    String Defectclassificationcode9_R = info.getDefectclassificationcode9_R();
	    if (Defectclassificationcode9_R == "") { info.setDefectclassificationcode9_R("");}
	    String Numberdefects9_R = info.getNumberdefects9_R();
	    if (Numberdefects9_R == "") { info.setNumberdefects9_R("");}

	    int Productloss_R = info.getProductloss_R();
	    if (Productloss_R == 0) { info.setProductloss_R(0);}
	    int Numberdefects_R = info.getNumberdefects_R();
	    if (Numberdefects_R == 0) { info.setNumberdefects_R(0);}
	    int Numbernodefectiveproducts_R = info.getNumbernodefectiveproducts_R();
	    if (Numbernodefectiveproducts_R == 0) { info.setNumbernodefectiveproducts_R(0);}
	    int Totalnumbers_R = info.getTotalnumbers_R();
	    if (Totalnumbers_R == 0) { info.setTotalnumbers_R(0);}

	    String Sparepartnumber1_R = info.getSparepartnumber1_R();
	    if (Sparepartnumber1_R == "") { info.setSparepartnumber1_R("");}
	    String Sparepartnumber2_R = info.getSparepartnumber2_R();
	    if (Sparepartnumber2_R == "") { info.setSparepartnumber2_R("");}
	    String Sparepartnumber3_R = info.getSparepartnumber3_R();
	    if (Sparepartnumber3_R == "") { info.setSparepartnumber3_R("");}
	    String Sparenumberdefects1_R = info.getSparenumberdefects1_R();
	    if (Sparenumberdefects1_R == "") { info.setSparenumberdefects1_R("");}
	    String Sparenumberdefects2_R = info.getSparenumberdefects2_R();
	    if (Sparenumberdefects2_R == "") { info.setSparenumberdefects2_R("");}
	    String Sparenumberdefects3_R = info.getSparenumberdefects3_R();
	    if (Sparenumberdefects3_R == "") { info.setSparenumberdefects3_R("");}

	    // INSERT 文の構築
	    String sql = "INSERT INTO hourlyworkinfo (" +
	        "baseworkinfo_id, starttime, endtime, achinemoldtrouble, breaktime, workmantime, machinetime, " +
	        "defectclassificationcode1, numberdefects1, defectclassificationcode2, numberdefects2, " +
	        "defectclassificationcode3, numberdefects3, defectclassificationcode4, numberdefects4, " +
	        "defectclassificationcode5, numberdefects5, defectclassificationcode6, numberdefects6, " +
	        "defectclassificationcode7, numberdefects7, defectclassificationcode8, numberdefects8, " +
	        "defectclassificationcode9, numberdefects9, productloss, numberdefects, numbernodefectiveproducts, totalnumbers, " +
	        "sparepartnumber1, sparepartnumber2, sparepartnumber3, sparenumberdefects1, sparenumberdefects2, sparenumberdefects3, " +
	        "workmantime_R, machinetime_R, " +
	        "defectclassificationcode1_R, numberdefects1_R, defectclassificationcode2_R, numberdefects2_R, " +
	        "defectclassificationcode3_R, numberdefects3_R, defectclassificationcode4_R, numberdefects4_R, " +
	        "defectclassificationcode5_R, numberdefects5_R, defectclassificationcode6_R, numberdefects6_R, " +
	        "defectclassificationcode7_R, numberdefects7_R, defectclassificationcode8_R, numberdefects8_R, " +
	        "defectclassificationcode9_R, numberdefects9_R, productloss_R, numberdefects_R, numbernodefectiveproducts_R, totalnumbers_R, " +
	        "sparepartnumber1_R, sparepartnumber2_R, sparepartnumber3_R, sparenumberdefects1_R, sparenumberdefects2_R, sparenumberdefects3_R" +
	        ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	    PreparedStatement ps = db.prepareStatement(sql);
	    int i = 1;
	    ps.setInt(i++, baseworkinfo_id);
	    ps.setTime(i++, Time.valueOf(prevStarttime));
	    ps.setTime(i++, Time.valueOf(prevEndtime));
	    ps.setFloat(i++, info.getAchinemoldtrouble());
	    ps.setFloat(i++, info.getBreaktime());
	    ps.setFloat(i++, info.getWorkmantime());
	    ps.setFloat(i++, info.getMachinetime());

	    ps.setString(i++, info.getDefectclassificationcode1());
	    ps.setInt(i++, info.getNumberdefects1());
	    ps.setString(i++, info.getDefectclassificationcode2());
	    ps.setInt(i++, info.getNumberdefects2());
	    ps.setString(i++, info.getDefectclassificationcode3());
	    ps.setInt(i++, info.getNumberdefects3());
	    ps.setString(i++, info.getDefectclassificationcode4());
	    ps.setString(i++, info.getNumberdefects4());
	    ps.setString(i++, info.getDefectclassificationcode5());
	    ps.setString(i++, info.getNumberdefects5());
	    ps.setString(i++, info.getDefectclassificationcode6());
	    ps.setString(i++, info.getNumberdefects6());
	    ps.setString(i++, info.getDefectclassificationcode7());
	    ps.setString(i++, info.getNumberdefects7());
	    ps.setString(i++, info.getDefectclassificationcode8());
	    ps.setString(i++, info.getNumberdefects8());
	    ps.setString(i++, info.getDefectclassificationcode9());
	    ps.setString(i++, info.getNumberdefects9());

	    ps.setInt(i++, info.getProductloss());
	    ps.setInt(i++, info.getNumberdefects());
	    ps.setInt(i++, info.getNumbernodefectiveproducts());
	    ps.setInt(i++, info.getTotalnumbers());

	    ps.setString(i++, info.getSparepartnumber1());
	    ps.setString(i++, info.getSparepartnumber2());
	    ps.setString(i++, info.getSparepartnumber3());
	    ps.setString(i++, info.getSparenumberdefects1());
	    ps.setString(i++, info.getSparenumberdefects2());
	    ps.setString(i++, info.getSparenumberdefects3());

	    ps.setFloat(i++, info.getWorkmantime_R());
	    ps.setFloat(i++, info.getMachinetime_R());

	    ps.setString(i++, info.getDefectclassificationcode1_R());
	    ps.setInt(i++, info.getNumberdefects1_R());
	    ps.setString(i++, info.getDefectclassificationcode2_R());
	    ps.setInt(i++, info.getNumberdefects2_R());
	    ps.setString(i++, info.getDefectclassificationcode3_R());
	    ps.setInt(i++, info.getNumberdefects3_R());
	    ps.setString(i++, info.getDefectclassificationcode4_R());
	    ps.setString(i++, info.getNumberdefects4_R());
	    ps.setString(i++, info.getDefectclassificationcode5_R());
	    ps.setString(i++, info.getNumberdefects5_R());
	    ps.setString(i++, info.getDefectclassificationcode6_R());
	    ps.setString(i++, info.getNumberdefects6_R());
	    ps.setString(i++, info.getDefectclassificationcode7_R());
	    ps.setString(i++, info.getNumberdefects7_R());
	    ps.setString(i++, info.getDefectclassificationcode8_R());
	    ps.setString(i++, info.getNumberdefects8_R());
	    ps.setString(i++, info.getDefectclassificationcode9_R());
	    ps.setString(i++, info.getNumberdefects9_R());

	    ps.setInt(i++, info.getProductloss_R());
	    ps.setInt(i++, info.getNumberdefects_R());
	    ps.setInt(i++, info.getNumbernodefectiveproducts_R());
	    ps.setInt(i++, info.getTotalnumbers_R());

	    ps.setString(i++, info.getSparepartnumber1_R());
	    ps.setString(i++, info.getSparepartnumber2_R());
	    ps.setString(i++, info.getSparepartnumber3_R());
	    ps.setString(i++, info.getSparenumberdefects1_R());
	    ps.setString(i++, info.getSparenumberdefects2_R());
	    ps.setString(i++, info.getSparenumberdefects3_R());

	    int result = ps.executeUpdate();
	    ps.close();
	    db.close();
	}

	
	public boolean TimeZoneupdateOne(HourlyWorkInfo hourlyworkinfo){
	    try {
	        this.getConnection();
	        ps = db.prepareStatement(
	            "UPDATE hourlyworkinfo SET "
	            + "achinemoldtrouble=?, breaktime=?, "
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
	            + "WHERE baseworkinfo_id = ? AND starttime = ? AND endtime = ?"
	        );

	        int idx = 1;
	        ps.setFloat(idx++, hourlyworkinfo.getAchinemoldtrouble());
	        ps.setFloat(idx++, hourlyworkinfo.getBreaktime());
	        ps.setFloat(idx++, hourlyworkinfo.getWorkmantime());
	        ps.setFloat(idx++, hourlyworkinfo.getMachinetime());

	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode1());
	        ps.setInt(idx++, hourlyworkinfo.getNumberdefects1());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode2());
	        ps.setInt(idx++, hourlyworkinfo.getNumberdefects2());

	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode3());
	        ps.setInt(idx++, hourlyworkinfo.getNumberdefects3());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode4());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects4());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode5());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects5());

	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode6());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects6());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode7());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects7());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode8());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects8());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode9());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects9());

	        ps.setInt(idx++, hourlyworkinfo.getProductloss());
	        ps.setInt(idx++, hourlyworkinfo.getNumberdefects());
	        ps.setInt(idx++, hourlyworkinfo.getNumbernodefectiveproducts());
	        ps.setInt(idx++, hourlyworkinfo.getTotalnumbers());

	        ps.setString(idx++, hourlyworkinfo.getSparepartnumber1());
	        ps.setString(idx++, hourlyworkinfo.getSparepartnumber2());
	        ps.setString(idx++, hourlyworkinfo.getSparepartnumber3());

	        ps.setString(idx++, hourlyworkinfo.getSparenumberdefects1());
	        ps.setString(idx++, hourlyworkinfo.getSparenumberdefects2());
	        ps.setString(idx++, hourlyworkinfo.getSparenumberdefects3());

	        ps.setFloat(idx++, hourlyworkinfo.getWorkmantime_R());
	        ps.setFloat(idx++, hourlyworkinfo.getMachinetime_R());

	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode1_R());
	        ps.setInt(idx++, hourlyworkinfo.getNumberdefects1_R());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode2_R());
	        ps.setInt(idx++, hourlyworkinfo.getNumberdefects2_R());

	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode3_R());
	        ps.setInt(idx++, hourlyworkinfo.getNumberdefects3_R());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode4_R());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects4_R());

	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode5_R());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects5_R());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode6_R());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects6_R());

	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode7_R());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects7_R());
	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode8_R());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects8_R());

	        ps.setString(idx++, hourlyworkinfo.getDefectclassificationcode9_R());
	        ps.setString(idx++, hourlyworkinfo.getNumberdefects9_R());

	        ps.setInt(idx++, hourlyworkinfo.getProductloss_R());
	        ps.setInt(idx++, hourlyworkinfo.getNumberdefects_R());
	        ps.setInt(idx++, hourlyworkinfo.getNumbernodefectiveproducts_R());
	        ps.setInt(idx++, hourlyworkinfo.getTotalnumbers_R());

	        ps.setString(idx++, hourlyworkinfo.getSparepartnumber1_R());
	        ps.setString(idx++, hourlyworkinfo.getSparepartnumber2_R());
	        ps.setString(idx++, hourlyworkinfo.getSparepartnumber3_R());

	        ps.setString(idx++, hourlyworkinfo.getSparenumberdefects1_R());
	        ps.setString(idx++, hourlyworkinfo.getSparenumberdefects2_R());
	        ps.setString(idx++, hourlyworkinfo.getSparenumberdefects3_R());

	        // WHERE baseworkinfo_id = ? AND starttime = ? AND endtime = ?" 
	        ps.setInt(idx++, hourlyworkinfo.getBaseworkinfo_id());
	        ps.setTime(idx++, Time.valueOf(hourlyworkinfo.getStarttime()));
	        ps.setTime(idx++, Time.valueOf(hourlyworkinfo.getEndtime()));

	        int result = ps.executeUpdate();

	        return result == 1;
	    } catch (SQLException | NamingException e) {
	        e.printStackTrace();
	    } finally {
	        this.disconnect();
	    }
	    return false;
	}
	
	@SuppressWarnings("unused")
	// 検索先にデータがない場合、新規作成して呼び出す用
	private void TimeZoneinsertfindOne(int baseworkinfo_id, LocalTime prevStarttime, LocalTime prevEndtime, HourlyWorkInfo hourlyworkinfo) throws SQLException, NamingException {
	    this.getConnection();  // DB接続（必要に応じて）

	    // デフォルト値の初期化
	    hourlyworkinfo.setBaseworkinfo_id(baseworkinfo_id);
	    hourlyworkinfo.setStarttime(prevStarttime);
	    hourlyworkinfo.setEndtime(prevEndtime);

	    hourlyworkinfo.setAchinemoldtrouble(0.0f);
	    hourlyworkinfo.setBreaktime(0.0f);
	    hourlyworkinfo.setWorkmantime(0.0f);
	    hourlyworkinfo.setMachinetime(0.0f);
	    hourlyworkinfo.setDefectclassificationcode1("1010:強制廃棄");
	    hourlyworkinfo.setNumberdefects1(0);
	    hourlyworkinfo.setDefectclassificationcode2("1043:捨てｼｮｯﾄ");
	    hourlyworkinfo.setNumberdefects2(0);
	    hourlyworkinfo.setDefectclassificationcode3("1047:検査ｻﾝﾌﾟﾙ破棄");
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

	    hourlyworkinfo.setWorkmantime_R(0.0f);
	    hourlyworkinfo.setMachinetime_R(0.0f);

	    hourlyworkinfo.setNumberdefects1_R(0);
	    hourlyworkinfo.setDefectclassificationcode1_R("");
	    hourlyworkinfo.setNumberdefects2_R(0);
	    hourlyworkinfo.setDefectclassificationcode2_R("");
	    hourlyworkinfo.setNumberdefects3_R(0);
	    hourlyworkinfo.setDefectclassificationcode3_R("");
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

	    // INSERT 文の構築
	    String sql = "INSERT INTO hourlyworkinfo (" +
	        "baseworkinfo_id, starttime, endtime, achinemoldtrouble, breaktime, workmantime, machinetime, " +
	        "defectclassificationcode1, numberdefects1, defectclassificationcode2, numberdefects2, " +
	        "defectclassificationcode3, numberdefects3, defectclassificationcode4, numberdefects4, " +
	        "defectclassificationcode5, numberdefects5, defectclassificationcode6, numberdefects6, " +
	        "defectclassificationcode7, numberdefects7, defectclassificationcode8, numberdefects8, " +
	        "defectclassificationcode9, numberdefects9, productloss, numberdefects, numbernodefectiveproducts, totalnumbers, " +
	        "sparepartnumber1, sparepartnumber2, sparepartnumber3, sparenumberdefects1, sparenumberdefects2, sparenumberdefects3, " +
	        "workmantime_R, machinetime_R, " +
	        "defectclassificationcode1_R, numberdefects1_R, defectclassificationcode2_R, numberdefects2_R, " +
	        "defectclassificationcode3_R, numberdefects3_R, defectclassificationcode4_R, numberdefects4_R, " +
	        "defectclassificationcode5_R, numberdefects5_R, defectclassificationcode6_R, numberdefects6_R, " +
	        "defectclassificationcode7_R, numberdefects7_R, defectclassificationcode8_R, numberdefects8_R, " +
	        "defectclassificationcode9_R, numberdefects9_R, productloss_R, numberdefects_R, numbernodefectiveproducts_R, totalnumbers_R, " +
	        "sparepartnumber1_R, sparepartnumber2_R, sparepartnumber3_R, sparenumberdefects1_R, sparenumberdefects2_R, sparenumberdefects3_R" +
	        ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	    PreparedStatement ps = db.prepareStatement(sql);
	    int parameterCount = sql.split("\\?").length - 1;
	    System.out.println("パラメータ数: " + parameterCount);  // => 65
	    
	    int i = 1;
	    ps.setInt(i++, baseworkinfo_id);
	    ps.setTime(i++, Time.valueOf(prevStarttime));
	    ps.setTime(i++, Time.valueOf(prevEndtime));
	    ps.setFloat(i++, hourlyworkinfo.getAchinemoldtrouble());
	    ps.setFloat(i++, hourlyworkinfo.getBreaktime());
	    ps.setFloat(i++, hourlyworkinfo.getWorkmantime());
	    ps.setFloat(i++, hourlyworkinfo.getMachinetime());

	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode1());
	    ps.setInt(i++, hourlyworkinfo.getNumberdefects1());
	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode2());
	    ps.setInt(i++, hourlyworkinfo.getNumberdefects2());
	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode3());
	    ps.setInt(i++, hourlyworkinfo.getNumberdefects3());
	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode4());
	    ps.setString(i++, hourlyworkinfo.getNumberdefects4());
	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode5());
	    ps.setString(i++, hourlyworkinfo.getNumberdefects5());
	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode6());
	    ps.setString(i++, hourlyworkinfo.getNumberdefects6());
	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode7());
	    ps.setString(i++, hourlyworkinfo.getNumberdefects7());
	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode8());
	    ps.setString(i++, hourlyworkinfo.getNumberdefects8());
	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode9());
	    ps.setString(i++, hourlyworkinfo.getNumberdefects9());

	    ps.setInt(i++, hourlyworkinfo.getProductloss());
	    ps.setInt(i++, hourlyworkinfo.getNumberdefects());
	    ps.setInt(i++, hourlyworkinfo.getNumbernodefectiveproducts());
	    ps.setInt(i++, hourlyworkinfo.getTotalnumbers());

	    ps.setString(i++, hourlyworkinfo.getSparepartnumber1());
	    ps.setString(i++, hourlyworkinfo.getSparepartnumber2());
	    ps.setString(i++, hourlyworkinfo.getSparepartnumber3());
	    ps.setString(i++, hourlyworkinfo.getSparenumberdefects1());
	    ps.setString(i++, hourlyworkinfo.getSparenumberdefects2());
	    ps.setString(i++, hourlyworkinfo.getSparenumberdefects3());

	    ps.setFloat(i++, hourlyworkinfo.getWorkmantime_R());
	    ps.setFloat(i++, hourlyworkinfo.getMachinetime_R());

	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode1_R());
	    ps.setInt(i++, hourlyworkinfo.getNumberdefects1_R());
	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode2_R());
	    ps.setInt(i++, hourlyworkinfo.getNumberdefects2_R());
	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode3_R());
	    ps.setInt(i++, hourlyworkinfo.getNumberdefects3_R());
	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode4_R());
	    ps.setString(i++, hourlyworkinfo.getNumberdefects4_R());
	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode5_R());
	    ps.setString(i++, hourlyworkinfo.getNumberdefects5_R());
	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode6_R());
	    ps.setString(i++, hourlyworkinfo.getNumberdefects6_R());
	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode7_R());
	    ps.setString(i++, hourlyworkinfo.getNumberdefects7_R());
	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode8_R());
	    ps.setString(i++, hourlyworkinfo.getNumberdefects8_R());
	    ps.setString(i++, hourlyworkinfo.getDefectclassificationcode9_R());
	    ps.setString(i++, hourlyworkinfo.getNumberdefects9_R());

	    ps.setInt(i++, hourlyworkinfo.getProductloss_R());
	    ps.setInt(i++, hourlyworkinfo.getNumberdefects_R());
	    ps.setInt(i++, hourlyworkinfo.getNumbernodefectiveproducts_R());
	    ps.setInt(i++, hourlyworkinfo.getTotalnumbers_R());

	    ps.setString(i++, hourlyworkinfo.getSparepartnumber1_R());
	    ps.setString(i++, hourlyworkinfo.getSparepartnumber2_R());
	    ps.setString(i++, hourlyworkinfo.getSparepartnumber3_R());
	    ps.setString(i++, hourlyworkinfo.getSparenumberdefects1_R());
	    ps.setString(i++, hourlyworkinfo.getSparenumberdefects2_R());
	    ps.setString(i++, hourlyworkinfo.getSparenumberdefects3_R());

	    int result = ps.executeUpdate();
	    ps.close();
	    db.close();
	}

}