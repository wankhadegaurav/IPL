package Repositary;

import Entity.Team;

public class TeamRepository 
{
	// getdetails of MI
	public static Team getTeamDetailsMI() 
	{
		Team team=new Team();
		team.setId(101);
		team.setCaptainName("hardik pandya");
		team.setCoachName("jaivardhan");
		team.setTeamName("Mumbai Indians");
		team.setQualified(false);
		team.setNrp(2.3f);
		team.setShortname("MI");
		
		return team;
		
	}
	// add the remaining team 
	
	public static Team getTeamDetailsCsk() 
	{
		Team team1=new Team();
		team1.setId(102);
		team1.setTeamName("Chennai Super Kings");
		team1.setQualified(false);
		team1.setNrp(12f);
		team1.setCoachName("Jimmy");
		team1.setCaptainName("ms Dhoni");
		return team1;
		
	}
	public static Team getTeamDetailsRcb() 
	{
		Team team2=new Team();
		team2.setId(103);
		team2.setTeamName("Royal Challenges Bangalore");
		team2.setQualified(true);
		team2.setNrp(12f);
		team2.setCoachName("virat");
		team2.setCaptainName("Rajat");
		team2.setShortname("RCB");
		return team2;	
	}
	public static Team getTeamDetailsSrh() 
	{
		Team team3=new Team();
		team3.setId(104);
		team3.setTeamName("Sunriser hydrabad");
		team3.setQualified(true);
		team3.setNrp(12f);
		team3.setCoachName("Nitish");
		team3.setCaptainName("pat cummins");
		team3.setShortname("SRH");
		return team3;	
	}
	public static Team getTeamDetailsDC() 
	{
		Team team4=new Team();
		team4.setId(105);
		team4.setTeamName("Delhi Capital");
		team4.setQualified(true);
		team4.setNrp(12f);
		team4.setCoachName("Axler patel");
		team4.setCaptainName("KL Rahul");
		return team4;	
	}
	
	public static Team getTeamDetailsLucknow() 
	{
		Team team5=new Team();
		team5.setId(106);
		team5.setTeamName("Lucknow");
		team5.setQualified(false);
		team5.setNrp(12f);
		team5.setCoachName("Goyanka");
		team5.setCaptainName("Rishab Pant");
		team5.setShortname("LSG");
		return team5;	
	}
	public static Team getTeamDetailsPks() 
	{
		Team team6=new Team();
		team6.setId(107);
		team6.setTeamName("Punjab Kings ");
		team6.setQualified(true);
		team6.setNrp(12f);
		team6.setCoachName("Shreyash");
		team6.setCaptainName("Shreyash");
		team6.setShortname("PKS");
		return team6;	
	}
	public static Team getTeamDetailsKkr() 
	{
		Team team7=new Team();
		team7.setId(108);
		team7.setTeamName("Kolkata knight rider ");
		team7.setQualified(true);
		team7.setNrp(12f);
		team7.setCoachName("Ajinkya");
		team7.setCaptainName("Ajinkya");
		team7.setShortname("KKR");
		return team7;	
	}
	public static Team getTeamDetailsGt() 
	{
		Team team8=new Team();
		team8.setId(109);
		team8.setTeamName("Gujrat Titans ");
		team8.setQualified(true);
		team8.setNrp(12f);
		team8.setCoachName("Shreyash");
		team8.setCaptainName("Shubman gill");
		team8.setShortname("GT");
		return team8;	
	}

}
