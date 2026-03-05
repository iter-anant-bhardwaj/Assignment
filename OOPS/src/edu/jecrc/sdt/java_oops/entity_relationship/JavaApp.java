package edu.jecrc.sdt.java_oops.entity_relationship;


public class JavaApp {
	public static void execution() {
		Engine engine = new Engine(1500, "Water Based", 4);
		
		//constructor injection
		Car car = new Car("Hyundai", "Creta", "Made in India", 1012252.256, engine);
		
		car.displayCarDetails();
		
		car.getEngine().displayEngineDetails();
		
		MediaPlayer mediaPlayer = new MediaPlayer("Music Player", "Boat", 369369.369);
		
		//setter injection
		car.setMediaPlayer(mediaPlayer);
		car.getMediaPlayer().displayMediaPlayerDetails();
	}
}


