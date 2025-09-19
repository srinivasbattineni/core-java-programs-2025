package com.sriniit.java.structuralpatterens;

interface MediaPlayer {
    void play(String audioType, String fileName);
}


class Mp4Player {
    public void playMp4(String fileName) {
        System.out.println("Playing mp4 file: " + fileName);
    }
}



class Mp4Adapter implements MediaPlayer {
    private Mp4Player mp4Player;

    public Mp4Adapter() {
        this.mp4Player = new Mp4Player();
    }

    @Override
    public void play(String audioType, String fileName) {
        if ("mp4".equalsIgnoreCase(audioType)) {
            mp4Player.playMp4(fileName);  // delegate call
        } else {
            System.out.println("Invalid media type. Only mp4 supported by adapter.");
        }
    }
}



class AudioPlayer implements MediaPlayer {
    @Override
    public void play(String audioType, String fileName) {
        if ("mp3".equalsIgnoreCase(audioType)) {
            System.out.println("Playing mp3 file: " + fileName);
        } else if ("mp4".equalsIgnoreCase(audioType)) {
            MediaPlayer adapter = new Mp4Adapter();
            adapter.play(audioType, fileName);
        } else {
            System.out.println("Invalid media type. Only mp3/mp4 supported.");
        }
    }
}


public class AdapterPatternDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		AudioPlayer player = new AudioPlayer();

        player.play("mp3", "song.mp3");   // works directly
        player.play("mp4", "movie.mp4"); // goes through adapter
        player.play("avi", "clip.avi");  // unsupported

	}

}
