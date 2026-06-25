package entity;

public class Farmer {

    private String farmerId;
    private String name;
    private String village;
    private String phone;

    public Farmer() {
    }

    public Farmer(String farmerId, String name, String village, String phone) {
        this.farmerId = farmerId;
        this.name = name;
        this.village = village;
        this.phone = phone;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Farmer ID : " + farmerId +
                "\nName      : " + name +
                "\nVillage   : " + village +
                "\nPhone     : " + phone;
    }
}