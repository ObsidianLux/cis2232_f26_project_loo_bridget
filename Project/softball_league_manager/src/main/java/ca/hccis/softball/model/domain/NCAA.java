package ca.hccis.softball.model.domain;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NCAA {
    private List<String> conferences = new ArrayList<>();
    private Map<String, JSONArray> standings = new HashMap<>();

    private String selectedConference;

    public NCAA(String division) {
        getConferences(division);
    }

    public static String getConnectionString(String division) {
        return "https://ncaa-api.henrygd.me/standings/football/%s".formatted(division);
    }

    private void getConferences(String division) {
        JSONObject jsonObject = new JSONObject(division);
        JSONArray data = jsonObject.getJSONArray("data");

        for (int i = 0; i < data.length(); i++) {
            JSONObject conference = data.getJSONObject(i);
            this.conferences.add(conference.getString("conference"));
            this.standings.put(conference.getString("conference"), conference.getJSONArray("standings"));
        }
    }

    public String getSelectedConference() {
        return selectedConference;
    }

    public void setSelectedConference(String selectedConference) {
        this.selectedConference = selectedConference;
    }

    public List<String> getConferences() {
        return conferences;
    }

    public void setConferences(List<String> conferences) {
        this.conferences = conferences;
    }

    public Map<String, JSONArray> getStandings() {
        return standings;
    }

    public void setStandings(Map<String, JSONArray> standings) {
        this.standings = standings;
    }

    public List<School> getSelectedStandings() {
        JSONArray selectedStandings = this.standings.get(this.selectedConference);

        List<School> selectedStandingList = new ArrayList<>();

        for (int i = 0; i < selectedStandings.length(); i++) {
            JSONObject obj = selectedStandings.getJSONObject(i);
            selectedStandingList.add(School.from(obj));
        }

        return selectedStandingList;
    }
}
