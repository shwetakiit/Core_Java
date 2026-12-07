package kumari.shweta.designpattern.creational.builder;

public class Client {

    public static void main(String[] args) {

        //Version 1 to create Phone object
 /*       Builder builder= new Builder();
        builder.setBattery(" 5000 mAh");
        builder.setOs("Note 8");
        builder.setBrand("Red Mi");
        builder.setOsVersion(8);
        Phone phone1=new Phone(builder);*/

        /* Here we are not getting feeling that Phone is creating object .It seems like
        Builder is creating object for Phone .We are just passing builder as parameter in Phone
        */

        //Version 2 To keep control to phone for creating object
        /* Phone phone2=Phone.getBuilder().build();*/

        //Version 3

        Phone phone3 = Phone.getBuilder().setBattery("500 mah").setBrand("RED MI").setOsVersion(8).setModel("MI").build();
        System.out.println(phone3);
        System.out.println(phone3.getBattery());
    }
}
