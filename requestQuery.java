package internship;

public abstract class requestQuery {
    protected String title;
    protected String role;
    protected String country;
    protected boolean is_remote;
    protected String season;
    protected String custom;
    protected String duration_mon;

    public requestQuery(String title, String country, boolean is_remote,
                        String season, String custom, String role, String duration_mon) {
        this.title = title;
        this.country = country;
        this.is_remote = is_remote;
        this.season = season;
        this.custom = custom;
        this.role = role;
        this.duration_mon = duration_mon;
    }

    public String gettitle() { return title; }
    public String getcountry() { return country; }
    public boolean getis_remote() { return is_remote; }
    public String getlocalgate() { return season; }
    public String getcustom() { return custom; }
    public String getrole() { return role; }
    public String getduration_mon() { return duration_mon; }

    public abstract String getapiurlform();
}
