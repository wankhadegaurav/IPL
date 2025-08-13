package Services;

import java.util.Scanner;

import Entity.Team;
import Repositary.TeamRepository;

public class TeamServices 
{
	public void selectOption() 
	{
		System.out.println("WELCOME TO IPL PORTAL");
		System.out.println("ENTER CHOICES ");
		System.err.println("ENTER 1 FOR ALL TEAM DETAILS");
		System.err.println("Enter 2 FOR GET SINGLE TEAM DETAILS ");
		System.err.println("ENTER 3 FOR GET SINGLE  TEAM BY ID");
		Scanner sc=new Scanner(System.in);
		int choice=sc.nextInt();
		switch(choice) 
		{
		case 1:
			getAllTeams();
			break;
		case 2:
			System.err.println("ENTER SHORTNAME");
			String shortname=sc.next();
			getTeamByName(shortname);
			break;
			
		case 3:
			System.err.println("ENTER ID ");
			int id=sc.nextInt();
			getTeamById(id);
			break;
			
		default:
			System.err.println("ENTER WRONG CHOICES");
			
			
			
		}
	}
	private void getAllTeams() 
	{
		System.out.println(TeamRepository.getTeamDetailsMI());
		System.out.println(TeamRepository.getTeamDetailsCsk());
		System.out.println(TeamRepository.getTeamDetailsDC());
		System.out.println(TeamRepository.getTeamDetailsGt());
		System.out.println(TeamRepository.getTeamDetailsKkr());
		System.out.println(TeamRepository.getTeamDetailsLucknow());
		System.out.println(TeamRepository.getTeamDetailsPks());
		System.out.println(TeamRepository.getTeamDetailsSrh());
		System.out.println(TeamRepository.getTeamDetailsRcb());	
	}
    private void getTeamByName(String name) 
    {
    	
    	switch(name.toUpperCase()) {
    	case "MI":
    		System.out.println(TeamRepository.getTeamDetailsMI());
    		break;
    	case "CSK":
    		System.out.println(TeamRepository.getTeamDetailsCsk());
    		break;
    	case "RCB":
    		System.out.println(TeamRepository.getTeamDetailsRcb());
    		break;
    	case "SRH":
    		System.out.println(TeamRepository.getTeamDetailsSrh());
    		break;
    	case "PKS":
    		System.out.println(TeamRepository.getTeamDetailsPks());
    		break;
    	case "KKR":
    		System.out.println(TeamRepository.getTeamDetailsKkr());
    		break;
    	case "GT":
    	    System.out.println(TeamRepository.getTeamDetailsGt());
    	    break;
    	case "DC":
    		System.out.println(TeamRepository.getTeamDetailsDC());
    		break;
    	case "LSG":
    		System.out.println(TeamRepository.getTeamDetailsLucknow());
    		break;
    		
    	default :
    		System.err.println("ENTER WRONG CHOICES");
    	}
    }
    
    public void getTeamById(int id) 
    {
    	if(id==101) System.out.println(TeamRepository.getTeamDetailsMI());
    	else if(id==102)System.out.println(TeamRepository.getTeamDetailsCsk());
    	else if(id==103)System.out.println(TeamRepository.getTeamDetailsRcb());
    	else if(id==104)System.out.println(TeamRepository.getTeamDetailsSrh());
    	else if(id==105)System.out.println(TeamRepository.getTeamDetailsDC());
    	else if(id==106)System.out.println(TeamRepository.getTeamDetailsLucknow());
    	else if(id==107)System.out.println(TeamRepository.getTeamDetailsPks());
    	else if(id==108)System.out.println(TeamRepository.getTeamDetailsKkr()); 
    	else System.out.println(TeamRepository.getTeamDetailsGt());
    }
	
	
	
}
