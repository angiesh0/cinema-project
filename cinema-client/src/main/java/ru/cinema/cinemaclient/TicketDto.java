package ru.cinema.cinemaclient;

public class TicketDto {

    private long id;
    private SessionDto session;
    private String seatNumber;
    private String purchaseTime;

    public TicketDto() {
    }

    public long getId() {
        return id;
    }

    public SessionDto getSession() {
        return session;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getPurchaseTime() {
        return purchaseTime;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setSession(SessionDto session) {
        this.session = session;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public void setPurchaseTime(String purchaseTime) {
        this.purchaseTime = purchaseTime;
    }
}
