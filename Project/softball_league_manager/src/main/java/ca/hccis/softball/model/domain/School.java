package ca.hccis.softball.model.domain;

import org.json.JSONObject;

public record School(String name,
                     String conferenceW,
                     String conferenceL,
                     String overallW,
                     String overallL,
                     String overallPF,
                     String overallPA,
                     String overallHome,
                     String overallAway,
                     String overallStreak
)
{
    public static School from(JSONObject obj) {
        return new School(
                obj.getString("School"),
                obj.getString("Conference W"),
                obj.getString("Conference L"),
                obj.getString("Overall W"),
                obj.getString("Overall L"),
                obj.getString("Overall PF"),
                obj.getString("Overall PA"),
                obj.getString("Overall HOME"),
                obj.getString("Overall AWAY"),
                obj.getString("Overall STREAK")
        );
    }
}
