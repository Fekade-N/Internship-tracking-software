package internship;

public class openintern extends requestQuery {
    private String url;

    public openintern(String title, String country, boolean is_remote, String season,
                      String custom, String unused, String role, String duration_mon) {
        super(title, country, is_remote, season, custom, role, duration_mon);
        this.url = "https://openintern.dev/api/v1/jobs?";
    }

    @Override
    public String getapiurlform() {
        return url + "q=" + gettitle()
                + "&role=" + getrole()
                + "&region=" + getcountry()
                + "&duration_months=" + getduration_mon()
                + "&limit=100";
    }
}
