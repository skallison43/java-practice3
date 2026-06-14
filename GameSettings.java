package practice3;

public class GameSettings {
    static int maxPlayers = 6;
    final String gameName;
    int currentPlayers;

    GameSettings(String someGameName, int someCurrentPlayers){
        this.gameName = someGameName;
        this.currentPlayers = someCurrentPlayers;
    }
    static void setMaxPlayers(int newMaxPlayers){
        maxPlayers = newMaxPlayers;
    }
    void addPlayer(){
        currentPlayers ++;
    }
    void printGameStatus(){
        System.out.println("Название игры " + this.gameName + ", текущее количество игроков " + this.currentPlayers + ", максимальное количество игроков " + maxPlayers);
    }
}
