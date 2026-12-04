public class Clubs {
    public void clubInfo(String name,String members,String schedule,String mentor,String location){
    }
}
class chessClub extends Clubs {
    public String members;
    public String schedule;
    public String location;
    public String mentor;

    public chessClub(String members,String schedule,String location,String mentor){
        this.members=members;
        this.schedule=schedule;
        this.location=location;
        this.mentor=mentor;

    }
}
class esportsClub extends Clubs {
    public String members;
    public String schedule;
    public String location;
    public String mentor;

    public esportsClub(String members,String schedule,String location,String mentor){
        this.members=members;
        this.schedule=schedule;
        this.location=location;
        this.mentor=mentor;

    }
}
class readingClub extends Clubs {
    public String members;
    public String schedule;
    public String location;
    public String mentor;

    public readingClub(String members,String schedule,String location,String mentor){
        this.members=members;
        this.schedule=schedule;
        this.location=location;
        this.mentor=mentor;

    }
}
class animeClub extends Clubs {
    public String members;
    public String schedule;
    public String location;
    public String mentor;

    public animeClub(String members,String schedule,String location,String mentor){
        this.members=members;
        this.schedule=schedule;
        this.location=location;
        this.mentor=mentor;

    }
}
class clubActivities extends Clubs {
    public String devWorkshops;
    public String training;
    public String guestLectures;
    public String devActivities;
    public String studentOrg;

    public clubActivities(String devWorkshops,String training,String guestLectures,String devActivities,String studentOrg){
        this.devWorkshops=devWorkshops;
        this.training=training;
        this.guestLectures=guestLectures;
        this.devActivities=devActivities;
        this.studentOrg=studentOrg;

    }
}