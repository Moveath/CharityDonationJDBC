package model;
public class Donation
{
    private int donorId;
    private int charityId;
    private double amount;
    public Donation(int donorId, int charityId, double amount)
    {
        this.donorId = donorId;
        this.charityId = charityId;
        this.amount = amount;
    }
}

