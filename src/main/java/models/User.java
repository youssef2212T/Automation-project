package models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record User(String title, String name, String email, String password,
                   String birthDay, String birthMonth, String birthYear,
                   String firstName, String lastName, String company,
                   String address1, String address2, String country, String state,
                   String city, String zipcode, String mobileNumber) {

    public User withEmail(String newEmail) {
        return new User(title, name, newEmail, password, birthDay, birthMonth, birthYear,
                firstName, lastName, company, address1, address2, country, state,
                city, zipcode, mobileNumber);
    }

    public String loggedInText() {
        return "Logged in as " + name;
    }

    public List<String> expectedAddressLines() {
        return List.of(
                title + ". " + firstName + " " + lastName,
                company,
                address1,
                address2,
                city + " " + state + " " + zipcode,
                country,
                mobileNumber);
    }
}
