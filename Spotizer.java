
import java.util.*; 

class Artist {
    String name;      
    double balance;   


    Artist(String name) {
        this.name = name;  
        this.balance = 0;  
    }


    void addRevenue(double amount) {
        balance += amount;  
    }


    void showInfo() {
        System.out.println("Artiste : " + name + " | Solde : " + balance + "€");
    }
}


class Track {
    String title;      
    Artist artist;     
    double duration;   

    
    Track(String title, Artist artist, double duration) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }

    
    void play() {
        System.out.println("Lecture du titre : " + title + " par " + artist.name);
    }
}


class Album {
    String title;               
    Artist artist;              
    ArrayList<Track> tracks;    

    
    Album(String title, Artist artist) {
        this.title = title;
        this.artist = artist;
        this.tracks = new ArrayList<>(); 
    }


    void addTrack(Track t) {
        tracks.add(t); 
    }

    
    void showTracks() {
        System.out.println("Album : " + title + " de " + artist.name);
        for (Track t : tracks) { 
            System.out.println(" - " + t.title); 
        }
    }
}


class User {
    String username;     
    double bill;         
    ArrayList<Playlist> playlists;  


    User(String username) {
        this.username = username;
        this.bill = 0; 
        this.playlists = new ArrayList<>(); 
    }

    void addPlaylist(Playlist p) {
        playlists.add(p);
    }

    void listen(Track t) {
        System.out.println(username + " écoute " + t.title + " par " + t.artist.name);
        t.artist.addRevenue(0.02); 
        bill += 0.02;              
    }

    void showInfo() {
        System.out.println("Utilisateur : " + username + " | Facture : " + bill + "€");
    }
}


class Playlist {
    String name;            
    User owner;             
    ArrayList<Track> tracks; 

    Playlist(String name, User owner) {
        this.name = name;
        this.owner = owner;
        this.tracks = new ArrayList<>(); 
    }

    void addTrack(Track t) {
        tracks.add(t);
    }

    void showPlaylist() {
        System.out.println("Playlist : " + name + " (créée par " + owner.username + ")");
        for (Track t : tracks) {
            System.out.println(" - " + t.title + " par " + t.artist.name);
        }
    }
}


public class Spotizer {
    ArrayList<User> users = new ArrayList<>();    
    ArrayList<Artist> artists = new ArrayList<>(); 
    ArrayList<Album> albums = new ArrayList<>();   
    ArrayList<Track> tracks = new ArrayList<>();   

    void addUser(User u) {
        users.add(u);
    }

    void addArtist(Artist a) {
        artists.add(a);
    }

    void addAlbum(Album al) {
        albums.add(al);
    }

    void addTrack(Track t) {
        tracks.add(t);
    }

    void showSummary() {
        System.out.println("");
        System.out.println("Utilisateurs : " + users.size());
        System.out.println("Artistes : " + artists.size());
        System.out.println("Albums : " + albums.size());
        System.out.println("Titres : " + tracks.size());
    }


    public static void main(String[] args) {

        Spotizer plateforme = new Spotizer();

        Artist adele = new Artist("Adele"); 
        Artist drake = new Artist("Drake"); 
        plateforme.addArtist(adele); 
        plateforme.addArtist(drake); 

        Track hello = new Track("Hello", adele, 4.5); 
        Track hotline = new Track("Hotline Bling", drake, 4.0); 
        plateforme.addTrack(hello);   
        plateforme.addTrack(hotline); 

        Album albumAdele = new Album("25", adele); 
        albumAdele.addTrack(hello); 
        plateforme.addAlbum(albumAdele); 

        User ray = new User("Ray");
        User amy = new User("Amy"); 
        plateforme.addUser(ray); 
        plateforme.addUser(amy);

        Playlist hits = new Playlist("Mes Hits", ray); 
        hits.addTrack(hello);  
        hits.addTrack(hotline); 
        ray.addPlaylist(hits); 

        ray.listen(hello);   
        amy.listen(hotline); 

        plateforme.showSummary(); 
        adele.showInfo();         
        drake.showInfo();         
        ray.showInfo();           
        amy.showInfo();          
        hits.showPlaylist();      
        albumAdele.showTracks(); 
    

    }
}
