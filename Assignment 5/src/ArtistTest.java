class Artist {
	String name;
	int age;

	Artist() {
		this.name = "not given";
		this.age = 0;

	}

	Artist(String name, int age) {
		super();
		this.name = name;
		this.age = age;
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

	void display() {
		System.out.println("Artist name:" + name);
		System.out.println("Artist age:" + age);
	}
}

class Painter extends Artist {
	String paintingStyle;
	String mediumUsed;
	int numberOfPaintings;

	Painter() {
		super();
		this.paintingStyle = "not given";
		this.mediumUsed = "not given";
		this.numberOfPaintings = 0;
	}

	Painter(String name, int age, String paintingStyle, String mediumUsed, int numberOfPaintings) {
		super(name, age);
		this.paintingStyle = paintingStyle;
		this.mediumUsed = mediumUsed;
		this.numberOfPaintings = numberOfPaintings;
	}

	String getPaintingStyle() {
		return paintingStyle;
	}

	void setPaintingStyle(String paintingStyle) {
		this.paintingStyle = paintingStyle;
	}

	String getMediumUsed() {
		return mediumUsed;
	}

	void setMediumUsed(String mediumUsed) {
		this.mediumUsed = mediumUsed;
	}

	int getNumberOfPaintings() {
		return numberOfPaintings;
	}

	void setNumberOfPaintings(int numberOfPaintings) {
		this.numberOfPaintings = numberOfPaintings;
	}

	void displayPainter() {
		super.display();
		System.out.println("style of painting:" + paintingStyle);
		System.out.println("medium used:" + mediumUsed);
		System.out.println("number of paintings:" + numberOfPaintings);
	}

}

class Musician extends Artist {
	String instrument;
	String musicGenre;
	int numberOfAlbums;

	Musician() {
		super();
		this.instrument = "not given";
		this.musicGenre = "not given";
		this.numberOfAlbums = 0;
	}

	Musician(String name, int age, String instrument, String musicGenre, int numberOfAlbums) {
		super(name, age);
		this.instrument = instrument;
		this.musicGenre = musicGenre;
		this.numberOfAlbums = numberOfAlbums;
	}

	String getInstrument() {
		return instrument;
	}

	void setInstrument(String instrument) {
		this.instrument = instrument;
	}

	String getMusicGenre() {
		return musicGenre;
	}

	void setMusicGenre(String musicGenre) {
		this.musicGenre = musicGenre;
	}

	int getNumberOfAlbums() {
		return numberOfAlbums;
	}

	void setNumberOfAlbums(int numberOfAlbums) {
		this.numberOfAlbums = numberOfAlbums;
	}

	void displaymusician() {
		super.display();

		System.out.println("instrument:" + instrument);

		System.out.println("music genere:" + musicGenre);
		System.out.println("number of albums:" + numberOfAlbums);
	}

}

class Actor extends Artist {
	String filmIndustry;
	int numberOfMovies;

	Actor() {
		super();
		this.filmIndustry = filmIndustry;
		this.numberOfMovies = numberOfMovies;
	}

	Actor(String name, int age, String filmIndustry, int numberOfMovies) {
		super(name, age);
		this.filmIndustry = filmIndustry;
		this.numberOfMovies = numberOfMovies;
	}

	String getFilmIndustry() {
		return filmIndustry;
	}

	void setFilmIndustry(String filmIndustry) {
		this.filmIndustry = filmIndustry;
	}

	int getNumberOfMovies() {
		return numberOfMovies;
	}

	void setNumberOfMovies(int numberOfMovies) {
		this.numberOfMovies = numberOfMovies;
	}

	void displayActor() {
		super.display();

		System.out.println("film industry is:" + filmIndustry);
		System.out.println("number of movies:" + numberOfMovies);
	}

}

public class ArtistTest {

	public static void main(String[] args) {
		
		
		Painter p = new Painter("Ravi", 40, "Modern Art", "Oil", 120);
		p.displayPainter();

		System.out.println();
		
		Painter p1=new Painter();
		p1.displayPainter();
		
		System.out.println();

		Musician m = new Musician("Arjun", 35, "Guitar", "Rock", 8);
		m.displaymusician();

		System.out.println();

		Actor a = new Actor("Raj", 45, "Bollywood", 50);
		a.displayActor();

	}

}
