package kumari.shweta.designpattern.creational.builder;

public class Phone {

    private String os;
    private int osVersion;
    private String brand;
    private String model;
    private String battery;
    private String camera;
    private String processor;
/*   public Phone(Builder builder){   // This constructor used for VERSION 1 way
       if(builder.getOsVersion()<8){
           throw new IllegalArgumentException("Os version should be at least 8");
       }
       this.battery=builder.getBattery();
       this.os=builder.getOs();
       this.osVersion=builder.getOsVersion();
       this.brand=builder.getBrand();
       this.model=builder.getModel();
       this.camera=builder.getCamera();
       this.processor=builder.getProcessor();
   }*/


    private Phone(Builder builder) { //Who is going to stop to create object of Phone without using phoneBuilder so marked this class constructor as private  for V2 onwards
        this.battery = builder.battery;
        this.os = builder.os;
        this.osVersion = builder.osVersion;
        this.brand = builder.brand;
        this.model = builder.model;
        this.camera = builder.camera;
        this.processor = builder.processor;
    }

    public static Builder getBuilder() {  //This method is static so that we can class with class name Phone.
        return new Builder();
    }

    public String getOs() {
        return os;
    }

    public int getOsVersion() {
        return osVersion;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getBattery() {
        return battery;
    }

    public String getCamera() {
        return camera;
    }

    public String getProcessor() {
        return processor;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "os='" + os + '\'' +
                ", osVersion=" + osVersion +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", battery='" + battery + '\'' +
                ", camera='" + camera + '\'' +
                ", processor='" + processor + '\'' +
                '}';
    }

    public static class Builder {   //This inner class should be static  to create the object in getBuilder()
        private String os;
        private int osVersion;
        private String brand;
        private String model;
        private String battery;
        private String camera;
        private String processor;

        public Builder setOs(String os) {
            this.os = os;
            return this;
        }

        public Builder setOsVersion(int osVersion) {
            this.osVersion = osVersion;
            return this;
        }

        public Builder setBrand(String brand) {
            this.brand = brand;
            return this;
        }

        public Builder setModel(String model) {
            this.model = model;
            return this;
        }

        public Builder setBattery(String battery) {
            this.battery = battery;
            return this;
        }

        public Builder setCamera(String camera) {
            this.camera = camera;
            return this;
        }

        public Builder setProcessor(String processor) {
            this.processor = processor;
            return this;
        }

        Phone build() {
            if (osVersion < 8) {
                throw new IllegalArgumentException("OS version should be at least 8");
            }
            return new Phone(this);
        }
    }
}
