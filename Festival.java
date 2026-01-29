public class Festival {
    private String name;
    private String sdate, edate;
    private int dis;

    Festival(String n, String sd, String ed, int d){
        name = n;
        sdate = sd;
        edate = ed;
        dis = d;
    }

    public String getName(){
        return name;
    }
    public String getSdate(){
        return sdate;
    }
    public String getEdate(){
        return edate;
    }
    public int getDis(){
        return dis;
    }
}
