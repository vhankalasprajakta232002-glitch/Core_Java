class Player
{
	String name;
	int age;
	String country;
	int matchesPlayed;
	int jerseyNumber;
	
	
	Player()
	{
		this.name="not given";
		this.age=0;
		this.country="not given";
		this.matchesPlayed=4;
		this.jerseyNumber=3;	
	}


	Player(String name, int age, String country, int matchesPlayed, int jerseyNumber) 
	{
		this.name = name;
		this.age = age;
		this.country = country;
		this.matchesPlayed = matchesPlayed;
		this.jerseyNumber = jerseyNumber;
	}


	String getName() {
		return name;
	}


	void setName(String name) {
		this.name = name;
	}


	int getAge() {
		return age;
	}


	void setAge(int age) {
		this.age = age;
	}


	String getCountry() {
		return country;
	}


	void setCountry(String country) {
		this.country = country;
	}


	int getMatchesPlayed() {
		return matchesPlayed;
	}


	void setMatchesPlayed(int matchesPlayed) {
		this.matchesPlayed = matchesPlayed;
	}


	int getJerseyNumber() {
		return jerseyNumber;
	}


	void setJerseyNumber(int jerseyNumber) {
		this.jerseyNumber = jerseyNumber;
	}
	
	void display()
	{
		System.out.println("name of player:"+name);
		System.out.println("age of player:"+age);
		System.out.println("country of player:"+country);
		System.out.println("matchesPlayed of player:"+matchesPlayed);
		System.out.println("jersey number of player:"+jerseyNumber);
	}
	
	
}


class CricketPlayer extends Player
{
	int totalRuns;
	int totalWickets;
   String  battingStyle;
	String bowlingStyle;
	
	
	CricketPlayer() 
	{
	
		super();
		this.totalRuns = 0;
		this.totalWickets =0;
		this.battingStyle = "not given";
		this.bowlingStyle = "not given";
	}


	CricketPlayer(String name, int age, String country, int matchesPlayed, int jerseyNumber,int totalRuns, int totalWickets, String battingStyle, String bowlingStyle) 
	{
		super( name,  age, country, matchesPlayed, jerseyNumber);
		
		
		this.totalRuns = totalRuns;
		this.totalWickets = totalWickets;
		this.battingStyle = battingStyle;
		this.bowlingStyle = bowlingStyle;
	}


	int getTotalRuns() {
		return totalRuns;
	}


	void setTotalRuns(int totalRuns) {
		this.totalRuns = totalRuns;
	}


	int getTotalWickets() {
		return totalWickets;
	}


	void setTotalWickets(int totalWickets) {
		this.totalWickets = totalWickets;
	}


	String getBattingStyle() {
		return battingStyle;
	}


	void setBattingStyle(String battingStyle) {
		this.battingStyle = battingStyle;
	}


	String getBowlingStyle() {
		return bowlingStyle;
	}


	void setBowlingStyle(String bowlingStyle) {
		this.bowlingStyle = bowlingStyle;
	}
	
	void displayCricketPlayer()
	{
		super.display();
		System.out.println("total runs:"+totalRuns);
		System.out.println("total wickets:"+totalWickets);
		System.out.println("batting style:"+battingStyle);
		System.out.println("bowling style:"+bowlingStyle);
	}

	
}


class FootballPlayer extends Player
{
	int totalGoals;
	String playingPosition;
	
	FootballPlayer()
	{
		super();
		
		this.totalGoals=0;
		this.playingPosition="not given";
		
	}

	FootballPlayer(String name, int age, String country, int matchesPlayed, int jerseyNumber ,int totalGoals, String playingPosition) {
		super(name, age, country, matchesPlayed, jerseyNumber);
		this.totalGoals = totalGoals;
		this.playingPosition = playingPosition;
	}

	int getTotalGoals() {
		return totalGoals;
	}

	void setTotalGoals(int totalGoals) {
		this.totalGoals = totalGoals;
	}

	String getPlayingPosition() {
		return playingPosition;
	}

	void setPlayingPosition(String playingPosition) {
		this.playingPosition = playingPosition;
	}
	
	void displayFootballPlayer()
	{
		super.display();
		
		System.out.println("goals of player:"+totalGoals);
		System.out.println("playing Position:"+playingPosition);
	}
	
}
public class PlayerTest {

	public static void main(String[] args) {
		
		
		CricketPlayer cp=new CricketPlayer("shiv",20,"india",7,143,23 ,24,"Right Hand","LEFT ARM FAST");
		cp.displayCricketPlayer();
		
		System.out.println();
		
		
		FootballPlayer fp=new FootballPlayer("Rani",20,"Australia",5,50,20,"Bowler");
		fp.displayFootballPlayer();
		
		
		System.out.println();
		
		FootballPlayer fp1 = new FootballPlayer();   // default values

		fp1.setName("Rani");
		fp1.setAge(22);
		fp1.setCountry("India");
		fp1.setTotalGoals(15);
		fp1.setPlayingPosition("Forward");

		fp1.displayFootballPlayer();
	
		

	}

}
