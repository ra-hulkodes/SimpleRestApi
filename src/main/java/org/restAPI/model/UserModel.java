package org.restAPI.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.apache.catalina.User;

public class UserModel {
    private String firstName;
    private String lastName;

    @JsonProperty("membershipId")
    private Integer memberShipId;


    private String creationTime;

    public UserModel(){

    }

    public UserModel(String firstName, String lastName, Integer memberShipId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.memberShipId = memberShipId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Integer getMemberShipId() {
        return memberShipId;
    }

    public void setMemberShipId(Integer memberShipId) {
        this.memberShipId = memberShipId;
    }

    public String getCreationTime() {
        return creationTime;
    }

    public void setCreationTime(String creationTime) {
        this.creationTime = creationTime;
    }
}
