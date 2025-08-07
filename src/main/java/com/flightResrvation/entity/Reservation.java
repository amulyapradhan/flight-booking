package com.flightResrvation.entity;

import javax.persistence.Entity;
import javax.persistence.OneToOne;

@Entity
public class Reservation extends Abstract {
private boolean checkedIn;
private int numberOfBags;
@OneToOne
private Passenger PassengerId;
@OneToOne
private Flight flightId;
public boolean isCheckedIn() {
	return checkedIn;
}
public void setCheckedIn(boolean checkedIn) {
	this.checkedIn = checkedIn;
}
public int getNumberOfBags() {
	return numberOfBags;
}
public void setNumberOfBags(int numberOfBags) {
	this.numberOfBags = numberOfBags;
}
public Passenger getPassengerId() {
	return PassengerId;
}
public void setPassengerId(Passenger passengerId) {
	PassengerId = passengerId;
}
public Flight getFlightId() {
	return flightId;
}
public void setFlightId(Flight flightId) {
	this.flightId = flightId;
}

}
