package main;

//this is the FilesToShow's parent class
public abstract class FatherFiles {
	private String name, score, time;

	FatherFiles(String name, String score, String time) {
		super();
		this.name = name;
		this.score = score;
		this.time = time;

	}

	FatherFiles() {

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getScore() {
		return score;
	}

	public void setScore(String score) {
		this.score = score;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

}
