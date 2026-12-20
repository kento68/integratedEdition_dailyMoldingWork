package dao;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import model.AsplusInfo;

public class AsplusDAO {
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
	public List<AsplusInfo> findAll(){

		List<AsplusInfo> asplusinfoList=new ArrayList<>();
		try {
			this.getConnection();
			ps=db.prepareStatement("SELECT * FROM asplusinfo ORDER BY id DESC");
			rs=ps.executeQuery();
			while(rs.next()){
				int id=rs.getInt("id");
				int baseworkinfo_id=rs.getInt("baseworkinfo_id");
				int flag=rs.getInt("flag");
				DateFormat dateFormat =new SimpleDateFormat("yyyy/MM/dd");
				String workperformancedate=dateFormat.format(rs.getTimestamp("workperformancedate"));
				int workmannumber=rs.getInt("workmannumber");
				String workinghours=rs.getString("workinghours");
				String machinecode=rs.getString("machinecode");
				String remarks=rs.getString("remarks");
				
				int arrangementnumber=rs.getInt("arrangementnumber");
				float workmantime=rs.getFloat("workmantime");
				float machinetime=rs.getFloat("machinetime");
				int numbernodefectiveproducts=rs.getInt("numbernodefectiveproducts");
				int totalnumberdefects=rs.getInt("totalnumberdefects");
				String defectclassificationcode1=rs.getString("defectclassificationcode1");
				int numberdefects1=rs.getInt("numberdefects1");
				String defectclassificationcode2=rs.getString("defectclassificationcode2");
				int numberdefects2=rs.getInt("numberdefects2");
				String defectclassificationcode3=rs.getString("defectclassificationcode3");
				int numberdefects3=rs.getInt("numberdefects3");
				String defectclassificationcode4=rs.getString("defectclassificationcode4");
				int numberdefects4=rs.getInt("numberdefects4");
				String defectclassificationcode5=rs.getString("defectclassificationcode5");
				int numberdefects5=rs.getInt("numberdefects5");
				String defectclassificationcode6=rs.getString("defectclassificationcode6");
				int numberdefects6=rs.getInt("numberdefects6");
				String defectclassificationcode7=rs.getString("defectclassificationcode7");
				int numberdefects7=rs.getInt("numberdefects7");
				String defectclassificationcode8=rs.getString("defectclassificationcode8");
				int numberdefects8=rs.getInt("numberdefects8");
				String defectclassificationcode9=rs.getString("defectclassificationcode9");
				int numberdefects9=rs.getInt("numberdefects9");
				String sparepartnumber1=rs.getString("sparepartnumber1");
				String sparepartnumber2=rs.getString("sparepartnumber2");
				String sparepartnumber3=rs.getString("sparepartnumber3");
				String sparenumberdefects1=rs.getString("sparenumberdefects1");
				String sparenumberdefects2=rs.getString("sparenumberdefects2");
				String sparenumberdefects3=rs.getString("sparenumberdefects3");
				
				int arrangementnumber_R=rs.getInt("arrangementnumber_R");
				float workmantime_R=rs.getFloat("workmantime_R");
				float machinetime_R=rs.getFloat("machinetime_R");
				int numbernodefectiveproducts_R=rs.getInt("numbernodefectiveproducts_R");
				int totalnumberdefects_R=rs.getInt("totalnumberdefects_R");
				String defectclassificationcode1_R=rs.getString("defectclassificationcode1_R");
				int numberdefects1_R=rs.getInt("numberdefects1_R");
				String defectclassificationcode2_R=rs.getString("defectclassificationcode2_R");
				int numberdefects2_R=rs.getInt("numberdefects2_R");
				String defectclassificationcode3_R=rs.getString("defectclassificationcode3_R");
				int numberdefects3_R=rs.getInt("numberdefects3_R");
				String defectclassificationcode4_R=rs.getString("defectclassificationcode4_R");
				int numberdefects4_R=rs.getInt("numberdefects4_R");
				String defectclassificationcode5_R=rs.getString("defectclassificationcode5_R");
				int numberdefects5_R=rs.getInt("numberdefects5_R");
				String defectclassificationcode6_R=rs.getString("defectclassificationcode6_R");
				int numberdefects6_R=rs.getInt("numberdefects6_R");
				String defectclassificationcode7_R=rs.getString("defectclassificationcode7_R");
				int numberdefects7_R=rs.getInt("numberdefects7_R");
				String defectclassificationcode8_R=rs.getString("defectclassificationcode8_R");
				int numberdefects8_R=rs.getInt("numberdefects8_R");
				String defectclassificationcode9_R=rs.getString("defectclassificationcode9_R");
				int numberdefects9_R=rs.getInt("numberdefects9_R");
				String sparepartnumber1_R=rs.getString("sparepartnumber1_R");
				String sparepartnumber2_R=rs.getString("sparepartnumber2_R");
				String sparepartnumber3_R=rs.getString("sparepartnumber3_R");
				String sparenumberdefects1_R=rs.getString("sparenumberdefects1_R");
				String sparenumberdefects2_R=rs.getString("sparenumberdefects2_R");
				String sparenumberdefects3_R=rs.getString("sparenumberdefects3_R");

				AsplusInfo asplusinfo=new AsplusInfo(
						id,baseworkinfo_id,flag,workperformancedate,workmannumber,workinghours,machinecode,remarks,
						arrangementnumber,workmantime,machinetime,numbernodefectiveproducts,totalnumberdefects,
						defectclassificationcode1,numberdefects1,defectclassificationcode2,numberdefects2,
						defectclassificationcode3,numberdefects3,defectclassificationcode4,numberdefects4,
						defectclassificationcode5,numberdefects5,defectclassificationcode6,numberdefects6,
						defectclassificationcode7,numberdefects7,defectclassificationcode8,numberdefects8,
						defectclassificationcode9,numberdefects9,
						sparepartnumber1,sparepartnumber2,sparepartnumber3,
						sparenumberdefects1,sparenumberdefects2,sparenumberdefects3,
						
						arrangementnumber_R,workmantime_R,machinetime_R,numbernodefectiveproducts_R,totalnumberdefects_R,
						defectclassificationcode1_R,numberdefects1_R,defectclassificationcode2_R,numberdefects2_R,
						defectclassificationcode3_R,numberdefects3_R,defectclassificationcode4_R,numberdefects4_R,
						defectclassificationcode5_R,numberdefects5_R,defectclassificationcode6_R,numberdefects6_R,
						defectclassificationcode7_R,numberdefects7_R,defectclassificationcode8_R,numberdefects8_R,
						defectclassificationcode9_R,numberdefects9_R,
						sparepartnumber1_R,sparepartnumber2_R,sparepartnumber3_R,
						sparenumberdefects1_R,sparenumberdefects2_R,sparenumberdefects3_R);
				
				asplusinfoList.add(asplusinfo);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return asplusinfoList;
	}
	public boolean insertOne(AsplusInfo asplusinfo){
		try {
			this.getConnection();
			ps = db.prepareStatement("INSERT INTO asplusinfo("
					+ "baseworkinfo_id,flag,workperformancedate,workmannumber,workinghours,machinecode,remarks,"
					+ "arrangementnumber, workmantime, machinetime, numbernodefectiveproducts, totalnumberdefects,"
					+ "defectclassificationcode1,numberdefects1,defectclassificationcode2,numberdefects2,defectclassificationcode3,numberdefects3,"
					+ "defectclassificationcode4,numberdefects4,defectclassificationcode5,numberdefects5,defectclassificationcode6,numberdefects6,"
					+ "defectclassificationcode7,numberdefects7,defectclassificationcode8,numberdefects8,defectclassificationcode9,numberdefects9,"
					+ "sparepartnumber1,sparepartnumber2,sparepartnumber3,"
					+ "sparenumberdefects1,sparenumberdefects2,sparenumberdefects3,"
					+ "arrangementnumber_R, workmantime_R, machinetime_R, numbernodefectiveproducts_R, totalnumberdefects_R,"
					+ "defectclassificationcode1_R,numberdefects1_R,defectclassificationcode2_R,numberdefects2_R,"
					+ "defectclassificationcode3_R,numberdefects3_R,defectclassificationcode4_R,numberdefects4_R,"
					+ "defectclassificationcode5_R,numberdefects5_R,defectclassificationcode6_R,numberdefects6_R,"
					+ "defectclassificationcode7_R,numberdefects7_R,defectclassificationcode8_R,numberdefects8_R,"
					+ "defectclassificationcode9_R,numberdefects9_R,"
					+ "sparepartnumber1_R,sparepartnumber2_R,sparepartnumber3_R,"
					+ "sparenumberdefects1_R,sparenumberdefects2_R,sparenumberdefects3_R) "
					+ "VALUES("
					+ "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"
					+ "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
			
			ps.setInt(1, asplusinfo.getBaseworkinfo_id());
			ps.setInt(2, asplusinfo.getFlag());
			ps.setString(3, asplusinfo.getWorkperformancedate());
			ps.setInt(4, asplusinfo.getWorkmannumber());
			ps.setString(5, asplusinfo.getWorkinghours());
			ps.setString(6, asplusinfo.getMachinecode());
			ps.setString(7, asplusinfo.getRemarks());
			
			ps.setInt(8, asplusinfo.getArrangementnumber());
			ps.setFloat(9, asplusinfo.getWorkmantime());
			ps.setFloat(10, asplusinfo.getMachinetime());
			ps.setInt(11, asplusinfo.getNumbernodefectiveproducts());
			ps.setInt(12, asplusinfo.getTotalnumberdefects());
			ps.setString(13, asplusinfo.getDefectclassificationcode1());
			ps.setInt(14, asplusinfo.getNumberdefects1());
			ps.setString(15, asplusinfo.getDefectclassificationcode2());
			ps.setInt(16, asplusinfo.getNumberdefects2());
			ps.setString(17, asplusinfo.getDefectclassificationcode3());
			ps.setInt(18, asplusinfo.getNumberdefects3());
			ps.setString(19, asplusinfo.getDefectclassificationcode4());
			ps.setInt(20, asplusinfo.getNumberdefects4());
			ps.setString(21, asplusinfo.getDefectclassificationcode5());
			ps.setInt(22, asplusinfo.getNumberdefects5());
			ps.setString(23, asplusinfo.getDefectclassificationcode6());
			ps.setInt(24, asplusinfo.getNumberdefects6());
			ps.setString(25, asplusinfo.getDefectclassificationcode7());
			ps.setInt(26, asplusinfo.getNumberdefects7());
			ps.setString(27, asplusinfo.getDefectclassificationcode8());
			ps.setInt(28, asplusinfo.getNumberdefects8());
			ps.setString(29, asplusinfo.getDefectclassificationcode9());
			ps.setInt(30, asplusinfo.getNumberdefects9());
			ps.setString(31, asplusinfo.getSparepartnumber1());
			ps.setString(32, asplusinfo.getSparepartnumber2());
			ps.setString(33, asplusinfo.getSparepartnumber3());
			ps.setString(34, asplusinfo.getSparenumberdefects1());
			ps.setString(35, asplusinfo.getSparenumberdefects2());
			ps.setString(36, asplusinfo.getSparenumberdefects3());
			
			ps.setInt(37, asplusinfo.getArrangementnumber_R());
			ps.setFloat(38, asplusinfo.getWorkmantime_R());
			ps.setFloat(39, asplusinfo.getMachinetime_R());
			ps.setInt(40, asplusinfo.getNumbernodefectiveproducts_R());
			ps.setInt(41, asplusinfo.getTotalnumberdefects_R());
			ps.setString(42, asplusinfo.getDefectclassificationcode1_R());
			ps.setInt(43, asplusinfo.getNumberdefects1_R());
			ps.setString(44, asplusinfo.getDefectclassificationcode2_R());
			ps.setInt(45, asplusinfo.getNumberdefects2_R());
			ps.setString(46, asplusinfo.getDefectclassificationcode3_R());
			ps.setInt(47, asplusinfo.getNumberdefects3_R());
			ps.setString(48, asplusinfo.getDefectclassificationcode4_R());
			ps.setInt(49, asplusinfo.getNumberdefects4_R());
			ps.setString(50, asplusinfo.getDefectclassificationcode5_R());
			ps.setInt(51, asplusinfo.getNumberdefects5_R());
			ps.setString(52, asplusinfo.getDefectclassificationcode6_R());
			ps.setInt(53, asplusinfo.getNumberdefects6_R());
			ps.setString(54, asplusinfo.getDefectclassificationcode7_R());
			ps.setInt(55, asplusinfo.getNumberdefects7_R());
			ps.setString(56, asplusinfo.getDefectclassificationcode8_R());
			ps.setInt(57, asplusinfo.getNumberdefects8_R());
			ps.setString(58, asplusinfo.getDefectclassificationcode9_R());
			ps.setInt(59, asplusinfo.getNumberdefects9_R());
			ps.setString(60, asplusinfo.getSparepartnumber1_R());
			ps.setString(61, asplusinfo.getSparepartnumber2_R());
			ps.setString(62, asplusinfo.getSparepartnumber3_R());
			ps.setString(63, asplusinfo.getSparenumberdefects1_R());
			ps.setString(64, asplusinfo.getSparenumberdefects2_R());
			ps.setString(65, asplusinfo.getSparenumberdefects3_R());
			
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
	public AsplusInfo findOne(int id){
		AsplusInfo asplusinfo=null;
		try{
			this.getConnection();
			ps=db.prepareStatement("SELECT * FROM asplusinfo WHERE id=?");
			ps.setInt(1, id);
			rs=ps.executeQuery();
			if(rs.next()){
				int baseworkinfo_id=rs.getInt("baseworkinfo_id");
				int flag=rs.getInt("flag");
				DateFormat dateFormat =new SimpleDateFormat("yyyy/MM/dd");
				String workperformancedate=dateFormat.format(rs.getTimestamp("workperformancedate"));
				int workmannumber=rs.getInt("workmannumber");
				String workinghours=rs.getString("workinghours");
				String machinecode=rs.getString("machinecode");
				String remarks=rs.getString("remarks");
				
				int arrangementnumber=rs.getInt("arrangementnumber");
				float workmantime=rs.getFloat("workmantime");
				float machinetime=rs.getFloat("machinetime");
				int numbernodefectiveproducts=rs.getInt("numbernodefectiveproducts");
				int totalnumberdefects=rs.getInt("totalnumberdefects");
				String defectclassificationcode1=rs.getString("defectclassificationcode1");
				int numberdefects1=rs.getInt("numberdefects1");
				String defectclassificationcode2=rs.getString("defectclassificationcode2");
				int numberdefects2=rs.getInt("numberdefects2");
				String defectclassificationcode3=rs.getString("defectclassificationcode3");
				int numberdefects3=rs.getInt("numberdefects3");
				String defectclassificationcode4=rs.getString("defectclassificationcode4");
				int numberdefects4=rs.getInt("numberdefects4");
				String defectclassificationcode5=rs.getString("defectclassificationcode5");
				int numberdefects5=rs.getInt("numberdefects5");
				String defectclassificationcode6=rs.getString("defectclassificationcode6");
				int numberdefects6=rs.getInt("numberdefects6");
				String defectclassificationcode7=rs.getString("defectclassificationcode7");
				int numberdefects7=rs.getInt("numberdefects7");
				String defectclassificationcode8=rs.getString("defectclassificationcode8");
				int numberdefects8=rs.getInt("numberdefects8");
				String defectclassificationcode9=rs.getString("defectclassificationcode9");
				int numberdefects9=rs.getInt("numberdefects9");
				String sparepartnumber1=rs.getString("sparepartnumber1");
				String sparepartnumber2=rs.getString("sparepartnumber2");
				String sparepartnumber3=rs.getString("sparepartnumber3");
				String sparenumberdefects1=rs.getString("sparenumberdefects1");
				String sparenumberdefects2=rs.getString("sparenumberdefects2");
				String sparenumberdefects3=rs.getString("sparenumberdefects3");
				
				int arrangementnumber_R=rs.getInt("arrangementnumber_R");
				float workmantime_R=rs.getFloat("workmantime_R");
				float machinetime_R=rs.getFloat("machinetime_R");
				int numbernodefectiveproducts_R=rs.getInt("numbernodefectiveproducts_R");
				int totalnumberdefects_R=rs.getInt("totalnumberdefects_R");
				String defectclassificationcode1_R=rs.getString("defectclassificationcode1_R");
				int numberdefects1_R=rs.getInt("numberdefects1_R");
				String defectclassificationcode2_R=rs.getString("defectclassificationcode2_R");
				int numberdefects2_R=rs.getInt("numberdefects2_R");
				String defectclassificationcode3_R=rs.getString("defectclassificationcode3_R");
				int numberdefects3_R=rs.getInt("numberdefects3_R");
				String defectclassificationcode4_R=rs.getString("defectclassificationcode4_R");
				int numberdefects4_R=rs.getInt("numberdefects4_R");
				String defectclassificationcode5_R=rs.getString("defectclassificationcode5_R");
				int numberdefects5_R=rs.getInt("numberdefects5_R");
				String defectclassificationcode6_R=rs.getString("defectclassificationcode6_R");
				int numberdefects6_R=rs.getInt("numberdefects6_R");
				String defectclassificationcode7_R=rs.getString("defectclassificationcode7_R");
				int numberdefects7_R=rs.getInt("numberdefects7_R");
				String defectclassificationcode8_R=rs.getString("defectclassificationcode8_R");
				int numberdefects8_R=rs.getInt("numberdefects8_R");
				String defectclassificationcode9_R=rs.getString("defectclassificationcode9_R");
				int numberdefects9_R=rs.getInt("numberdefects9_R");
				String sparepartnumber1_R=rs.getString("sparepartnumber1_R");
				String sparepartnumber2_R=rs.getString("sparepartnumber2_R");
				String sparepartnumber3_R=rs.getString("sparepartnumber3_R");
				String sparenumberdefects1_R=rs.getString("sparenumberdefects1_R");
				String sparenumberdefects2_R=rs.getString("sparenumberdefects2_R");
				String sparenumberdefects3_R=rs.getString("sparenumberdefects3_R");
				
				asplusinfo=new AsplusInfo(baseworkinfo_id,flag,workperformancedate,workmannumber,workinghours,machinecode,remarks,
						arrangementnumber,workmantime,machinetime,numbernodefectiveproducts,totalnumberdefects,
						defectclassificationcode1,numberdefects1,defectclassificationcode2,numberdefects2,
						defectclassificationcode3,numberdefects3,defectclassificationcode4,numberdefects4,
						defectclassificationcode5,numberdefects5,defectclassificationcode6,numberdefects6,
						defectclassificationcode7,numberdefects7,defectclassificationcode8,numberdefects8,
						defectclassificationcode9,numberdefects9,
						sparepartnumber1,sparepartnumber2,sparepartnumber3,
						sparenumberdefects1,sparenumberdefects2,sparenumberdefects3,
						
						arrangementnumber_R,workmantime_R,machinetime_R,numbernodefectiveproducts_R,totalnumberdefects_R,
						defectclassificationcode1_R,numberdefects1_R,defectclassificationcode2_R,numberdefects2_R,
						defectclassificationcode3_R,numberdefects3_R,defectclassificationcode4_R,numberdefects4_R,
						defectclassificationcode5_R,numberdefects5_R,defectclassificationcode6_R,numberdefects6_R,
						defectclassificationcode7_R,numberdefects7_R,defectclassificationcode8_R,numberdefects8_R,
						defectclassificationcode9_R,numberdefects9_R,
						sparepartnumber1_R,sparepartnumber2_R,sparepartnumber3_R,
						sparenumberdefects1_R,sparenumberdefects2_R,sparenumberdefects3_R);
			}
		}catch (SQLException e) {
			e.printStackTrace();
		} catch (NamingException e) {
			e.printStackTrace();
		}finally{
			this.disconnect();
		}
		return asplusinfo;
	}
	public boolean updateOne(AsplusInfo asplusinfo){
		try{
			this.getConnection();
			ps=db.prepareStatement("UPDATE asplusinfo SET baseworkinfo_id=?,flag=?,workperformancedate=?,workmannumber=?,workinghours=?,machinecode=?,remarks=?,"
						+ "arrangementnumber=?,workmantime=?,machinetime=?,numbernodefectiveproducts=?,totalnumberdefects=?,"
						+ "defectclassificationcode1=?,numberdefects1=?,defectclassificationcode2=?,numberdefects2=?,"
					    + "defectclassificationcode3=?,numberdefects3=?,defectclassificationcode4=?,numberdefects4=?,"
					    + "defectclassificationcode5=?,numberdefects5=?,defectclassificationcode6=?,numberdefects6=?,"
					    + "defectclassificationcode7=?,numberdefects7=?,defectclassificationcode8=?,numberdefects8=?,"
					    + "defectclassificationcode9=?,numberdefects9=?,"
					    + "sparepartnumber1=?,sparepartnumber2=?,sparepartnumber3=?,"
					    + "sparenumberdefects1=?,sparenumberdefects2=?,sparenumberdefects3=?,"
					    
					    + "arrangementnumber_R=?,workmantime_R=?,machinetime_R=?,numbernodefectiveproducts_R=?,totalnumberdefects_R=?,"
					    + "defectclassificationcode1_R=?,numberdefects1_R=?,defectclassificationcode2_R=?,numberdefects2_R=?,"
					    + "defectclassificationcode3_R=?,numberdefects3_R=?,defectclassificationcode4_R=?,numberdefects4_R=?,"
					    + "defectclassificationcode5_R=?,numberdefects5_R=?,defectclassificationcode6_R=?,numberdefects6_R=?,"
					    + "defectclassificationcode7_R=?,numberdefects7_R=?,defectclassificationcode8_R=?,numberdefects8_R=?,"
					    + "defectclassificationcode9_R=?,numberdefects9_R=?,"
					    + "sparepartnumber1_R=?,sparepartnumber2_R=?,sparepartnumber3_R=?,"
					    + "sparenumberdefects1_R=?,sparenumberdefects2_R=?,sparenumberdefects3_R=? "
					    + "WHERE id=?");
			
			ps.setInt(1, asplusinfo.getBaseworkinfo_id());
			ps.setInt(2, asplusinfo.getFlag());
			ps.setString(3, asplusinfo.getWorkperformancedate());
			ps.setInt(4, asplusinfo.getWorkmannumber());
			ps.setString(5, asplusinfo.getWorkinghours());
			ps.setString(6, asplusinfo.getMachinecode());
			ps.setString(7, asplusinfo.getRemarks());
			
			ps.setInt(8, asplusinfo.getArrangementnumber());
			ps.setFloat(9, asplusinfo.getWorkmantime());
			ps.setFloat(10, asplusinfo.getMachinetime());
			ps.setInt(11, asplusinfo.getNumbernodefectiveproducts());
			ps.setInt(12, asplusinfo.getTotalnumberdefects());
			ps.setString(13, asplusinfo.getDefectclassificationcode1());
			ps.setInt(14, asplusinfo.getNumberdefects1());
			ps.setString(15, asplusinfo.getDefectclassificationcode2());
			ps.setInt(16, asplusinfo.getNumberdefects2());
			ps.setString(17, asplusinfo.getDefectclassificationcode3());
			ps.setInt(18, asplusinfo.getNumberdefects3());
			ps.setString(19, asplusinfo.getDefectclassificationcode4());
			ps.setInt(20, asplusinfo.getNumberdefects4());
			ps.setString(21, asplusinfo.getDefectclassificationcode5());
			ps.setInt(22, asplusinfo.getNumberdefects5());
			ps.setString(23, asplusinfo.getDefectclassificationcode6());
			ps.setInt(24, asplusinfo.getNumberdefects6());
			ps.setString(25, asplusinfo.getDefectclassificationcode7());
			ps.setInt(26, asplusinfo.getNumberdefects7());
			ps.setString(27, asplusinfo.getDefectclassificationcode8());
			ps.setInt(28, asplusinfo.getNumberdefects8());
			ps.setString(29, asplusinfo.getDefectclassificationcode9());
			ps.setInt(30, asplusinfo.getNumberdefects9());
			ps.setString(31, asplusinfo.getSparepartnumber1());
			ps.setString(32, asplusinfo.getSparepartnumber2());
			ps.setString(33, asplusinfo.getSparepartnumber3());
			ps.setString(34, asplusinfo.getSparenumberdefects1());
			ps.setString(35, asplusinfo.getSparenumberdefects2());
			ps.setString(36, asplusinfo.getSparenumberdefects3());
			
			ps.setInt(37, asplusinfo.getArrangementnumber_R());
			ps.setFloat(38, asplusinfo.getWorkmantime_R());
			ps.setFloat(39, asplusinfo.getMachinetime_R());
			ps.setInt(40, asplusinfo.getNumbernodefectiveproducts_R());
			ps.setInt(41, asplusinfo.getTotalnumberdefects_R());
			ps.setString(42, asplusinfo.getDefectclassificationcode1_R());
			ps.setInt(43, asplusinfo.getNumberdefects1_R());
			ps.setString(44, asplusinfo.getDefectclassificationcode2_R());
			ps.setInt(45, asplusinfo.getNumberdefects2_R());
			ps.setString(46, asplusinfo.getDefectclassificationcode3_R());
			ps.setInt(47, asplusinfo.getNumberdefects3_R());
			ps.setString(48, asplusinfo.getDefectclassificationcode4_R());
			ps.setInt(49, asplusinfo.getNumberdefects4_R());
			ps.setString(50, asplusinfo.getDefectclassificationcode5_R());
			ps.setInt(51, asplusinfo.getNumberdefects5_R());
			ps.setString(52, asplusinfo.getDefectclassificationcode6_R());
			ps.setInt(53, asplusinfo.getNumberdefects6_R());
			ps.setString(54, asplusinfo.getDefectclassificationcode7_R());
			ps.setInt(55, asplusinfo.getNumberdefects7_R());
			ps.setString(56, asplusinfo.getDefectclassificationcode8_R());
			ps.setInt(57, asplusinfo.getNumberdefects8_R());
			ps.setString(58, asplusinfo.getDefectclassificationcode9_R());
			ps.setInt(59, asplusinfo.getNumberdefects9_R());
			ps.setString(60, asplusinfo.getSparepartnumber1_R());
			ps.setString(61, asplusinfo.getSparepartnumber2_R());
			ps.setString(62, asplusinfo.getSparepartnumber3_R());
			ps.setString(63, asplusinfo.getSparenumberdefects1_R());
			ps.setString(64, asplusinfo.getSparenumberdefects2_R());
			ps.setString(65, asplusinfo.getSparenumberdefects3_R());

			ps.setInt(66, asplusinfo.getId());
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
	
	public List<AsplusInfo> searchOne(String search) {
	    List<AsplusInfo> asplusinfoList = new ArrayList<>();
	    try {
	        this.getConnection();
	        ps = db.prepareStatement("SELECT * FROM asplusinfo WHERE "
	                + "workperformancedate LIKE ? OR workmannumber LIKE ? OR workinghours LIKE ? OR "
	                + "machinecode LIKE ? OR remarks LIKE ? OR arrangementnumber LIKE ? OR "
	                + "workmantime LIKE ? OR machinetime LIKE ? OR arrangementnumber_R LIKE ?");

	        String searchPattern = "%" + search + "%";

	        // プリペアードステートメントのパラメータを設定
	        for (int i = 1; i <= 9; i++) {
	            ps.setString(i, searchPattern);
	        }

	        rs = ps.executeQuery();
	        while (rs.next()) {
	        	int id=rs.getInt("id");
	        	int baseworkinfo_id=rs.getInt("baseworkinfo_id");
	        	int flag=rs.getInt("flag");
				DateFormat dateFormat =new SimpleDateFormat("yyyy/MM/dd");
				String workperformancedate=dateFormat.format(rs.getTimestamp("workperformancedate"));
				int workmannumber=rs.getInt("workmannumber");
				String workinghours=rs.getString("workinghours");
				String machinecode=rs.getString("machinecode");
				String remarks=rs.getString("remarks");
				
				int arrangementnumber=rs.getInt("arrangementnumber");
				float workmantime=rs.getFloat("workmantime");
				float machinetime=rs.getFloat("machinetime");
				int numbernodefectiveproducts=rs.getInt("numbernodefectiveproducts");
				int totalnumberdefects=rs.getInt("totalnumberdefects");
				String defectclassificationcode1=rs.getString("defectclassificationcode1");
				int numberdefects1=rs.getInt("numberdefects1");
				String defectclassificationcode2=rs.getString("defectclassificationcode2");
				int numberdefects2=rs.getInt("numberdefects2");
				String defectclassificationcode3=rs.getString("defectclassificationcode3");
				int numberdefects3=rs.getInt("numberdefects3");
				String defectclassificationcode4=rs.getString("defectclassificationcode4");
				int numberdefects4=rs.getInt("numberdefects4");
				String defectclassificationcode5=rs.getString("defectclassificationcode5");
				int numberdefects5=rs.getInt("numberdefects5");
				String defectclassificationcode6=rs.getString("defectclassificationcode6");
				int numberdefects6=rs.getInt("numberdefects6");
				String defectclassificationcode7=rs.getString("defectclassificationcode7");
				int numberdefects7=rs.getInt("numberdefects7");
				String defectclassificationcode8=rs.getString("defectclassificationcode8");
				int numberdefects8=rs.getInt("numberdefects8");
				String defectclassificationcode9=rs.getString("defectclassificationcode9");
				int numberdefects9=rs.getInt("numberdefects9");
				String sparepartnumber1=rs.getString("sparepartnumber1");
				String sparepartnumber2=rs.getString("sparepartnumber2");
				String sparepartnumber3=rs.getString("sparepartnumber3");
				String sparenumberdefects1=rs.getString("sparenumberdefects1");
				String sparenumberdefects2=rs.getString("sparenumberdefects2");
				String sparenumberdefects3=rs.getString("sparenumberdefects3");
				
				int arrangementnumber_R=rs.getInt("arrangementnumber_R");
				float workmantime_R=rs.getFloat("workmantime_R");
				float machinetime_R=rs.getFloat("machinetime_R");
				int numbernodefectiveproducts_R=rs.getInt("numbernodefectiveproducts_R");
				int totalnumberdefects_R=rs.getInt("totalnumberdefects_R");
				String defectclassificationcode1_R=rs.getString("defectclassificationcode1_R");
				int numberdefects1_R=rs.getInt("numberdefects1_R");
				String defectclassificationcode2_R=rs.getString("defectclassificationcode2_R");
				int numberdefects2_R=rs.getInt("numberdefects2_R");
				String defectclassificationcode3_R=rs.getString("defectclassificationcode3_R");
				int numberdefects3_R=rs.getInt("numberdefects3_R");
				String defectclassificationcode4_R=rs.getString("defectclassificationcode4_R");
				int numberdefects4_R=rs.getInt("numberdefects4_R");
				String defectclassificationcode5_R=rs.getString("defectclassificationcode5_R");
				int numberdefects5_R=rs.getInt("numberdefects5_R");
				String defectclassificationcode6_R=rs.getString("defectclassificationcode6_R");
				int numberdefects6_R=rs.getInt("numberdefects6_R");
				String defectclassificationcode7_R=rs.getString("defectclassificationcode7_R");
				int numberdefects7_R=rs.getInt("numberdefects7_R");
				String defectclassificationcode8_R=rs.getString("defectclassificationcode8_R");
				int numberdefects8_R=rs.getInt("numberdefects8_R");
				String defectclassificationcode9_R=rs.getString("defectclassificationcode9_R");
				int numberdefects9_R=rs.getInt("numberdefects9_R");
				String sparepartnumber1_R=rs.getString("sparepartnumber1_R");
				String sparepartnumber2_R=rs.getString("sparepartnumber2_R");
				String sparepartnumber3_R=rs.getString("sparepartnumber3_R");
				String sparenumberdefects1_R=rs.getString("sparenumberdefects1_R");
				String sparenumberdefects2_R=rs.getString("sparenumberdefects2_R");
				String sparenumberdefects3_R=rs.getString("sparenumberdefects3_R");

				AsplusInfo asplusinfo=new AsplusInfo(id,baseworkinfo_id,flag,workperformancedate,workmannumber,workinghours,machinecode,remarks,
						arrangementnumber,workmantime,machinetime,numbernodefectiveproducts,totalnumberdefects,
						defectclassificationcode1,numberdefects1,defectclassificationcode2,numberdefects2,
						defectclassificationcode3,numberdefects3,defectclassificationcode4,numberdefects4,
						defectclassificationcode5,numberdefects5,defectclassificationcode6,numberdefects6,
						defectclassificationcode7,numberdefects7,defectclassificationcode8,numberdefects8,
						defectclassificationcode9,numberdefects9,
						sparepartnumber1,sparepartnumber2,sparepartnumber3,
						sparenumberdefects1,sparenumberdefects2,sparenumberdefects3,
						
						arrangementnumber_R,workmantime_R,machinetime_R,numbernodefectiveproducts_R,totalnumberdefects_R,
						defectclassificationcode1_R,numberdefects1_R,defectclassificationcode2_R,numberdefects2_R,
						defectclassificationcode3_R,numberdefects3_R,defectclassificationcode4_R,numberdefects4_R,
						defectclassificationcode5_R,numberdefects5_R,defectclassificationcode6_R,numberdefects6_R,
						defectclassificationcode7_R,numberdefects7_R,defectclassificationcode8_R,numberdefects8_R,
						defectclassificationcode9_R,numberdefects9_R,
						sparepartnumber1_R,sparepartnumber2_R,sparepartnumber3_R,
						sparenumberdefects1_R,sparenumberdefects2_R,sparenumberdefects3_R);
				
				asplusinfoList.add(asplusinfo);
	        }
	    } catch (SQLException | NamingException e) {
	        e.printStackTrace();
	    } finally {
	        this.disconnect();
	    }
	    return asplusinfoList;
	}
	
	public boolean deleteOne(int id){

		try{
			this.getConnection();
			ps=db.prepareStatement("DELETE FROM asplusinfo WHERE id=?");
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
	public AsplusInfo downloadOne(int id){
		AsplusInfo asplusinfo=null;
		
		try{
			this.getConnection();
			ps=db.prepareStatement("SELECT * FROM asplusinfo WHERE id=?");
			ps.setInt(1, id);
			rs=ps.executeQuery();
			
			if(rs.next()){
				
				//csvのファイル名
				String fileName = generateFileName(rs.getString("workperformancedate"),rs.getInt("arrangementnumber"),rs.getString("machinecode"),rs.getString("workinghours"));
				PrintWriter csvWriter = new PrintWriter("."+ fileName, "Shift-JIS");
				
		        //<!-- UM425QA-KIR915W -->
				//<!-- DESKTOP-KBUH9GC -->
				//<!-- PrintWriter csvWriter = new PrintWriter("."+ fileName, "Shift-JIS"); -->

				//<!-- Raspberry Pi(127.0.0.1 ) -->
				//<!-- Raspberry Pi(127.0.0.1 ) -->
			    //<!-- PrintWriter csvWriter = new PrintWriter("/var/samba/Data_Transfer/DailyMoldingWork_tomcat/Download_Files/"+ fileName, "Shift-JIS"); -->
				
				// ヘッダー行
				csvWriter.append("フラグ,手配番号,作業実績日,作業担当者,日勤夜勤区分,良品数,合計不良数,作業工数,機械時間,機械コード,備考,"
						+ "不良分類コード1,不良数1,不良分類コード2,不良数2,不良分類コード3,不良数3,"
						+ "不良分類コード4,不良数4,不良分類コード5,不良数5,不良分類コード6,不良数6,"
						+ "不良分類コード7,不良数7,不良分類コード8,不良数8,不良分類コード9,不良数9,"
						+ "予備品番1,予備品番2,予備品番3,予備不良数1,予備不良数2,予備不良数3");
                csvWriter.append("\n");
                
                //日付フォーマット調整
                DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
                String workperformancedate=dateFormat.format(rs.getTimestamp("workperformancedate"));
                
                // データ行
                csvWriter.append(rs.getInt("flag") + ",");
                csvWriter.append(rs.getInt("arrangementnumber") + ",");
                csvWriter.append((workperformancedate) + ",");
                csvWriter.append(rs.getInt("workmannumber") + ",");
                csvWriter.append(rs.getString("workinghours") + ",");
                csvWriter.append(rs.getInt("numbernodefectiveproducts") + ",");
                csvWriter.append(rs.getInt("totalnumberdefects") + ",");
                csvWriter.append(rs.getFloat("workmantime") + ",");
                csvWriter.append(rs.getFloat("machinetime") + ",");
                csvWriter.append(rs.getString("machinecode") + ",");
                csvWriter.append(rs.getString("remarks") + ",");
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
		return asplusinfo;
	}
	
	public AsplusInfo downloadOne_L(int id){
		AsplusInfo asplusinfo=null;
		
		try{
			this.getConnection();
			ps=db.prepareStatement("SELECT * FROM asplusinfo WHERE id=?");
			ps.setInt(1, id);
			rs=ps.executeQuery();
			
			if(rs.next()){
				
				//csvのファイル名
				String fileName = generateFileName(rs.getString("workperformancedate"),rs.getInt("arrangementnumber"),rs.getString("machinecode"),rs.getString("workinghours"));
				PrintWriter csvWriter = new PrintWriter("."+ fileName, "Shift-JIS");
				
		        //<!-- UM425QA-KIR915W -->
				//<!-- DESKTOP-KBUH9GC -->
				//<!-- PrintWriter csvWriter = new PrintWriter("."+ fileName, "Shift-JIS"); -->

				//<!-- Raspberry Pi(127.0.0.1 ) -->
				//<!-- Raspberry Pi(127.0.0.1 ) -->
			    //<!-- PrintWriter csvWriter = new PrintWriter("/var/samba/Data_Transfer/DailyMoldingWork_tomcat/Download_Files/"+ fileName, "Shift-JIS"); -->
				
				// ヘッダー行
				csvWriter.append("フラグ,手配番号,作業実績日,作業担当者,日勤夜勤区分,良品数,合計不良数,作業工数,機械時間,機械コード,備考,"
						+ "不良分類コード1,不良数1,不良分類コード2,不良数2,不良分類コード3,不良数3,"
						+ "不良分類コード4,不良数4,不良分類コード5,不良数5,不良分類コード6,不良数6,"
						+ "不良分類コード7,不良数7,不良分類コード8,不良数8,不良分類コード9,不良数9,"
						+ "予備品番1,予備品番2,予備品番3,予備不良数1,予備不良数2,予備不良数3");
                csvWriter.append("\n");
                
                //flagが2の場合に1に変換
                int flagValue = rs.getInt("flag");
                if (flagValue == 2) {
                    flagValue = 1;  // 2なら1に変換
                }
                
                //日付フォーマット調整
                DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
                String workperformancedate=dateFormat.format(rs.getTimestamp("workperformancedate"));

                // データ行
                csvWriter.append((flagValue)+ ",");
                csvWriter.append(rs.getInt("arrangementnumber") + ",");
                csvWriter.append((workperformancedate) + ",");
                csvWriter.append(rs.getInt("workmannumber") + ",");
                csvWriter.append(rs.getString("workinghours") + ",");
                csvWriter.append(rs.getInt("numbernodefectiveproducts") + ",");
                csvWriter.append(rs.getInt("totalnumberdefects") + ",");
                csvWriter.append(rs.getFloat("workmantime") + ",");
                csvWriter.append(rs.getFloat("machinetime") + ",");
                csvWriter.append(rs.getString("machinecode") + ",");
                csvWriter.append(rs.getString("remarks") + ",");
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
		return asplusinfo;
	}
	
	private String generateFileName(String  workperformancedate,int  arrangementnumber,String  machinecode,String  workinghours) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyMMdd");
        String formattedDate = dateFormat.format(Date.valueOf(workperformancedate));
        
        String working = null;
        if ("日勤".equals(workinghours)) {
            working = "Dayshift";
        } else if ("夜勤".equals(workinghours)) {
            working = "Nightshift";
        }
        
        return "SG_" + formattedDate + "_" + arrangementnumber + "_" + machinecode + "_" + (working != null ? working : "") + ".csv";
    }
	
	public AsplusInfo downloadOne_R(int id){
		AsplusInfo asplusinfo=null;
		
		try{
			this.getConnection();
			ps=db.prepareStatement("SELECT * FROM asplusinfo WHERE id=?");
			ps.setInt(1, id);
			rs=ps.executeQuery();
			
			if(rs.next()){
				
				//csvのファイル名
				String fileName = generateFileName_R(rs.getString("workperformancedate"),rs.getInt("arrangementnumber_R"),rs.getString("machinecode"),rs.getString("workinghours"));
				PrintWriter csvWriter = new PrintWriter("."+ fileName, "Shift-JIS");
				
		        //<!-- UM425QA-KIR915W -->
				//<!-- DESKTOP-KBUH9GC -->
				//<!-- PrintWriter csvWriter = new PrintWriter("."+ fileName, "Shift-JIS"); -->

				//<!-- Raspberry Pi(127.0.0.1 ) -->
				//<!-- Raspberry Pi(127.0.0.1 ) -->
			    //<!-- PrintWriter csvWriter = new PrintWriter("/var/samba/Data_Transfer/DailyMoldingWork_tomcat/Download_Files/"+ fileName, "Shift-JIS"); -->
				
				// ヘッダー行
				csvWriter.append("フラグ,手配番号,作業実績日,作業担当者,日勤夜勤区分,良品数,合計不良数,作業工数,機械時間,機械コード,備考,"
						+ "不良分類コード1,不良数1,不良分類コード2,不良数2,不良分類コード3,不良数3,"
						+ "不良分類コード4,不良数4,不良分類コード5,不良数5,不良分類コード6,不良数6,"
						+ "不良分類コード7,不良数7,不良分類コード8,不良数8,不良分類コード9,不良数9,"
						+ "予備品番1,予備品番2,予備品番3,予備不良数1,予備不良数2,予備不良数3");
                csvWriter.append("\n");

                
                //flagが2の場合に1に変換
                int flagValue = rs.getInt("flag");
                if (flagValue == 2) {
                    flagValue = 1;  // 2なら1に変換
                }
                
                //日付フォーマット調整
                DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
                String workperformancedate=dateFormat.format(rs.getTimestamp("workperformancedate"));

                // データ行
                csvWriter.append((flagValue)+ ",");
                csvWriter.append(rs.getInt("arrangementnumber_R") + ",");
                csvWriter.append((workperformancedate) + ",");
                csvWriter.append(rs.getInt("workmannumber") + ",");
                csvWriter.append(rs.getString("workinghours") + ",");
                csvWriter.append(rs.getInt("numbernodefectiveproducts_R") + ",");
                csvWriter.append(rs.getInt("totalnumberdefects_R") + ",");
                csvWriter.append(rs.getFloat("workmantime_R") + ",");
                csvWriter.append(rs.getFloat("machinetime_R") + ",");
                csvWriter.append(rs.getString("machinecode") + ",");
                csvWriter.append(rs.getString("remarks") + ",");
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
		return asplusinfo;
	}
	
	private String generateFileName_R(String  workperformancedate,int  arrangementnumber_R,String  machinecode,String  workinghours) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyMMdd");
        String formattedDate = dateFormat.format(Date.valueOf(workperformancedate));
        
        String working = null;
        if ("日勤".equals(workinghours)) {
            working = "Dayshift";
        } else if ("夜勤".equals(workinghours)) {
            working = "Nightshift";
        }
        
        return "SG_" + formattedDate + "_" + arrangementnumber_R + "_" + machinecode + "_" + (working != null ? working : "") + ".csv";
    }
	
	public AsplusInfo downloadOne_All(int id, PrintWriter csvWriter,int flag){
		AsplusInfo asplusinfo=null;
		
		try{
			this.getConnection();
			ps=db.prepareStatement("SELECT * FROM products WHERE id=?");
			ps.setInt(1, id);
			rs=ps.executeQuery();

			while (rs.next()) {
				//日付フォーマット調整
                DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd");
                String workperformancedate=dateFormat.format(rs.getTimestamp("workperformancedate"));

                if (flag == 1) {
                    // フラグが1の場合の処理
                	
                    //flagが2の場合に1に変換
                    int flagValue = rs.getInt("flag");
                    if (flagValue == 2) {
                        flagValue = 1;  // 2なら1に変換
                    }
                	csvWriter.append((flagValue)+ ",");
                    csvWriter.append(rs.getInt("arrangementnumber") + ",");
                    csvWriter.append(rs.getString("partnumber") + ",");
                    csvWriter.append((workperformancedate) + ",");
                    csvWriter.append(rs.getInt("workmannumber") + ",");
                    csvWriter.append(rs.getString("workinghours") + ",");
                    csvWriter.append(rs.getInt("numbernodefectiveproducts") + ",");
                    csvWriter.append(rs.getInt("totalnumberdefects") + ",");
                    csvWriter.append(rs.getFloat("workmantime") + ",");
                    csvWriter.append(rs.getFloat("machinetime") + ",");
                    csvWriter.append(rs.getString("machinecode") + ",");
                    csvWriter.append(rs.getString("remarks") + ",");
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
                    int flagValue = rs.getInt("flag");
                    if (flagValue == 2) {
                        flagValue = 1;  // 2なら1に変換
                    }
                    
                    // `_R` なしのデータを別の行に出力
                    csvWriter.append(flagValue + ",");
                    csvWriter.append(rs.getInt("arrangementnumber") + ",");
                    csvWriter.append(rs.getString("partnumber") + ",");
                    csvWriter.append(workperformancedate + ",");
                    csvWriter.append(rs.getInt("workmannumber") + ",");
                    csvWriter.append(rs.getString("workinghours") + ",");
                    csvWriter.append(rs.getInt("numbernodefectiveproducts") + ",");
                    csvWriter.append(rs.getInt("totalnumberdefects") + ",");
                    csvWriter.append(rs.getFloat("workmantime") + ",");
                    csvWriter.append(rs.getFloat("machinetime") + ",");
                    csvWriter.append(rs.getString("machinecode") + ",");
                    csvWriter.append(rs.getString("remarks") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode1") + ",");
                    csvWriter.append(rs.getInt("numberdefects1") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode2") + ",");
                    csvWriter.append(rs.getInt("numberdefects2") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode3") + ",");
                    csvWriter.append(rs.getInt("numberdefects3") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode4") + ",");
                    csvWriter.append(rs.getInt("numberdefects4") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode5") + ",");
                    csvWriter.append(rs.getInt("numberdefects5") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode6") + ",");
                    csvWriter.append(rs.getInt("numberdefects6") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode7") + ",");
                    csvWriter.append(rs.getInt("numberdefects7") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode8") + ",");
                    csvWriter.append(rs.getInt("numberdefects8") + ",");
                    csvWriter.append(rs.getString("defectclassificationcode9") + ",");
                    csvWriter.append(rs.getInt("numberdefects9") + ",");
                    csvWriter.append(rs.getString("sparepartnumber1") + ",");
                    csvWriter.append(rs.getString("sparepartnumber2") + ",");
                    csvWriter.append(rs.getString("sparepartnumber3") + ",");
                    csvWriter.append(rs.getString("sparenumberdefects1") + ",");
                    csvWriter.append(rs.getString("sparenumberdefects2") + ",");
                    csvWriter.append(rs.getString("sparenumberdefects3"));
                    
                    // 改行して次のデータへ
                    csvWriter.append("\n"); 
                    
                    // `_R` のデータを別の行に出力
                    csvWriter.append((flagValue)+ ",");
                    csvWriter.append(rs.getInt("arrangementnumber_R") + ",");
                    csvWriter.append(rs.getString("partnumber_R") + ",");
                    csvWriter.append((workperformancedate) + ",");
                    csvWriter.append(rs.getInt("workmannumber") + ",");
                    csvWriter.append(rs.getString("workinghours") + ",");
                    csvWriter.append(rs.getInt("numbernodefectiveproducts_R") + ",");
                    csvWriter.append(rs.getInt("totalnumberdefects_R") + ",");
                    csvWriter.append(rs.getFloat("workmantime_R") + ",");
                    csvWriter.append(rs.getFloat("machinetime_R") + ",");
                    csvWriter.append(rs.getString("machinecode") + ",");
                    csvWriter.append(rs.getString("remarks") + ",");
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
	    return asplusinfo;
	}
}