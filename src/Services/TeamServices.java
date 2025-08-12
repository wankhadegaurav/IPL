package Services;

import Entity.Team;
import Repositary.TeamRepository;

public class TeamServices 
{
	public void printTeamServicesMI()
	{
		Team team=TeamRepository.getTeamDetailsMI();
		System.out.println(team.getId());
		System.out.println(team.getCaptainName());
		System.out.println(team.isQualified());
		System.out.println(team.getTeamName());
		System.out.println(team.getNrp());
		System.out.println(team.getCoachName());
		
	}
	public void printTeamServicesCsk() {
		Team team=TeamRepository.getTeamDetailsCsk();
		System.out.println(team.getId());
		System.out.println(team.getCaptainName());
		System.out.println(team.getCoachName());
		System.out.println(team.getNrp());
		System.out.println(team.getTeamName());
		System.out.println(team.isQualified());
	}

	public void printTeamServicesPks() {
		Team team=TeamRepository.getTeamDetailsPks();
		System.out.println(team.getId());
		System.out.println(team.getCaptainName());
		System.out.println(team.getCoachName());
		System.out.println(team.getNrp());
		System.out.println(team.getTeamName());
		System.out.println(team.isQualified());
	}
	
	public void printTeamServicesRcb() {
		Team team=TeamRepository.getTeamDetailsRcb();
		System.out.println(team.getId());
		System.out.println(team.getCaptainName());
		System.out.println(team.getCoachName());
		System.out.println(team.getNrp());
		System.out.println(team.getTeamName());
		System.out.println(team.isQualified());
	}
	
	public void printTeamServicesGt() {
		Team team=TeamRepository.getTeamDetailsGt();
		System.out.println(team.getId());
		System.out.println(team.getCaptainName());
		System.out.println(team.getCoachName());
		System.out.println(team.getNrp());
		System.out.println(team.getTeamName());
		System.out.println(team.isQualified());
	}
	
	public void printTeamServicesSrh() {
		Team team=TeamRepository.getTeamDetailsSrh();
		System.out.println(team.getId());
		System.out.println(team.getCaptainName());
		System.out.println(team.getCoachName());
		System.out.println(team.getNrp());
		System.out.println(team.getTeamName());
		System.out.println(team.isQualified());
	}
	public void printTeamServicesKkr() {
		Team team=TeamRepository.getTeamDetailsKkr();
		System.out.println(team.getId());
		System.out.println(team.getCaptainName());
		System.out.println(team.getCoachName());
		System.out.println(team.getNrp());
		System.out.println(team.getTeamName());
		System.out.println(team.isQualified());
	}
	
	public void printTeamServicesDc() {
		Team team=TeamRepository.getTeamDetailsDC();
		System.out.println(team.getId());
		System.out.println(team.getCaptainName());
		System.out.println(team.getCoachName());
		System.out.println(team.getNrp());
		System.out.println(team.getTeamName());
		System.out.println(team.isQualified());
	}
	
	public void printTeamServicesLoknow() {
		Team team=TeamRepository.getTeamDetailsLucknow();
		System.out.println(team.getId());
		System.out.println(team.getCaptainName());
		System.out.println(team.getCoachName());
		System.out.println(team.getNrp());
		System.out.println(team.getTeamName());
		System.out.println(team.isQualified());
	}
}
