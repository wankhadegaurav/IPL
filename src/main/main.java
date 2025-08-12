package main;

import Repositary.TeamRepository;
import Services.TeamServices;


public class main {

	public static void main(String[] args) 
	{
		TeamServices teamservices=new TeamServices();
		teamservices.printTeamServicesMI();
		System.out.println("========================");
		teamservices.printTeamServicesCsk();
		System.out.println("=========================");
		teamservices.printTeamServicesDc();
		System.out.println("=========================");
		teamservices.printTeamServicesGt();
		System.out.println("==========================");
		teamservices.printTeamServicesLoknow();
		System.out.println("===========================");
		teamservices.printTeamServicesKkr();
		System.out.println("======================");
		teamservices.printTeamServicesPks();
		System.out.println("====================");
		teamservices.printTeamServicesSrh();
		
		System.out.println("Testing github");	

	}

}
