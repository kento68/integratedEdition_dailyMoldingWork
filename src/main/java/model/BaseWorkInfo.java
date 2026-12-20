package model;
import java.io.Serializable;

import javax.servlet.annotation.WebServlet;

@WebServlet("/BaseWorkInfo")
public class BaseWorkInfo implements Serializable{
	private int           id;
	private int           flag; //フラグ
	private String        status; //状態
	
	//共有 項目
	private String        partname; //品名
	private String        workperformancedate; //作業実績日
	private int           workmannumber; //作業担当者
	private String        workinghours; //日勤夜勤区分
	private String        machinecode; //機械コード
	private String        materialgrade; //材料グレード
	private String        materiallot; //材料ロット
	private String        crushingmaterial; //粉砕材
	private int           numberofstartingshots; //開始ショット数
	private int           numberofcompletedshots; //終了ショット数
	private int           differenceinnumberofshots; //ショット数差
	private String        remarks; //備考
	
	//単部品 項目
	private int           arrangementnumber; //手配番号
	private String        partnumber; //品番
	
	//複部品 項目
	private int           arrangementnumber_R; //手配番号_R
	private String        partnumber_R; //品番_R
	
	public BaseWorkInfo(){}
	public BaseWorkInfo(int flag,String status, String partname,String workperformancedate,int workmannumber,String workinghours,
			String machinecode,String materialgrade,String materiallot,String crushingmaterial,
			int numberofstartingshots,int numberofcompletedshots,int differenceinnumberofshots,String remarks,
			int arrangementnumber,String partnumber,int arrangementnumber_R,String partnumber_R)
	{
		this.flag=flag;
		this.status=status;
		this.partname=partname;
		this.workperformancedate=workperformancedate;
		this.workmannumber=workmannumber;
		this.workinghours=workinghours;
		this.machinecode=machinecode;
		this.materialgrade=materialgrade;
		this.materiallot=materiallot;
		this.crushingmaterial=crushingmaterial;
		this.numberofstartingshots=numberofstartingshots;
		this.numberofcompletedshots=numberofcompletedshots;
		this.differenceinnumberofshots=differenceinnumberofshots;
		this.remarks=remarks;
		
		this.arrangementnumber=arrangementnumber;
		this.partnumber=partnumber;
		
		this.arrangementnumber_R=arrangementnumber_R;
		this.partnumber_R=partnumber_R;
	}
	
	public BaseWorkInfo(int id,int flag,String status,String partname,String workperformancedate,int workmannumber,String workinghours,
			String machinecode,String materialgrade,String materiallot,String crushingmaterial,
			int numberofstartingshots,int numberofcompletedshots,int differenceinnumberofshots,String remarks,
			int arrangementnumber,String partnumber,int arrangementnumber_R,String partnumber_R)
	{
		this(flag,status,partname,workperformancedate,workmannumber,workinghours,
				machinecode,materialgrade,materiallot,crushingmaterial,
				numberofstartingshots,numberofcompletedshots,differenceinnumberofshots,remarks,
				arrangementnumber,partnumber,arrangementnumber_R,partnumber_R);
		this.id=id;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getFlag() {
		return flag;
	}
	public void setFlag(int flag) {
		this.flag = flag;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getPartname() {
		return partname;
	}
	public void setPartname(String partname) {
		this.partname = partname;
	}
	public String getWorkperformancedate() {
		return workperformancedate;
	}
	public void setWorkperformancedate(String workperformancedate) {
		this.workperformancedate = workperformancedate;
	}
	public int getWorkmannumber() {
		return workmannumber;
	}
	public void setWorkmannumber(int workmannumber) {
		this.workmannumber = workmannumber;
	}
	public String getWorkinghours() {
		return workinghours;
	}
	public void setWorkinghours(String workinghours) {
		this.workinghours = workinghours;
	}
	public String getMachinecode() {
		return machinecode;
	}
	public void setMachinecode(String machinecode) {
		this.machinecode = machinecode;
	}
	public String getMaterialgrade() {
		return materialgrade;
	}
	public void setMaterialgrade(String materialgrade) {
		this.materialgrade = materialgrade;
	}
	public String getMateriallot() {
		return materiallot;
	}
	public void setMateriallot(String materiallot) {
		this.materiallot = materiallot;
	}
	public String getCrushingmaterial() {
		return crushingmaterial;
	}
	public void setCrushingmaterial(String crushingmaterial) {
		this.crushingmaterial = crushingmaterial;
	}
	public int getNumberofstartingshots() {
		return numberofstartingshots;
	}
	public void setNumberofstartingshots(int numberofstartingshots) {
		this.numberofstartingshots = numberofstartingshots;
	}
	public int getNumberofcompletedshots() {
		return numberofcompletedshots;
	}
	public void setNumberofcompletedshots(int numberofcompletedshots) {
		this.numberofcompletedshots = numberofcompletedshots;
	}
	public int getDifferenceinnumberofshots() {
		return differenceinnumberofshots;
	}
	public void setDifferenceinnumberofshots(int differenceinnumberofshots) {
		this.differenceinnumberofshots = differenceinnumberofshots;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public int getArrangementnumber() {
		return arrangementnumber;
	}
	public void setArrangementnumber(int arrangementnumber) {
		this.arrangementnumber = arrangementnumber;
	}
	public String getPartnumber() {
		return partnumber;
	}
	public void setPartnumber(String partnumber) {
		this.partnumber = partnumber;
	}
	public int getArrangementnumber_R() {
		return arrangementnumber_R;
	}
	public void setArrangementnumber_R(int arrangementnumber_R) {
		this.arrangementnumber_R = arrangementnumber_R;
	}
	public String getPartnumber_R() {
		return partnumber_R;
	}
	public void setPartnumber_R(String partnumber_R) {
		this.partnumber_R = partnumber_R;
	}
	
}