package kumari.shweta.objectoriented;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Driver {

    public static void main(String[] args) {
        Address address1=new Address("MHA","PUNE");
        Address address2=new Address("Karnataka","Bangalore");
        List<Address> addressList= new ArrayList<>();
        addressList.add(address1);
        addressList.add(address2);
        Employee employee=new Employee(1,"Aananya",address1,addressList);
        System.out.println(employee);
        employee.getAddress().setState("Bihar");
        System.out.println(employee);
        //employee.getAddressList().add(new Address("Odisha","BBSR"));
        //System.out.println(employee);

    }
}
