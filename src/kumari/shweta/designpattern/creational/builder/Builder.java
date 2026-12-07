package kumari.shweta.designpattern.creational.builder;
/*

public class Builder {

    private String os;
    private int osVersion;
    private String brand;
    private String model;
    private String battery;
    private String camera;
    private String processor;

    public String getOs() {
        return os;
    }

    public Builder setOs(String os) {
        this.os = os;
        return this;
    }

    public int getOsVersion() {
        return osVersion;
    }

    public Builder setOsVersion(int osVersion) {
        this.osVersion = osVersion;
        return this;
    }

    public String getBrand() {
        return brand;
    }

    public Builder setBrand(String brand) {
        this.brand = brand;
        return this;
    }

    public String getModel() {
        return model;
    }

    public Builder setModel(String model) {
        this.model = model;
        return this;
    }

    public String getBattery() {
        return battery;
    }

    public Builder setBattery(String battery) {
        this.battery = battery;
        return this;
    }

    public String getCamera() {
        return camera;
    }

    public Builder setCamera(String camera) {
        this.camera = camera;
        return this;
    }

    public String getProcessor() {
        return processor;
    }

    public Builder setProcessor(String processor) {
        this.processor = processor;
        return this;
    }

    public Phone build(){
        if(osVersion<8){
            throw new IllegalArgumentException("Os version should be atleast 8");
        }

        return new Phone(this); //To avoid the access issue of Private constructor of Phone in Builder class . Create this builder class in Phone class  as inner class.
    }
}
*/
