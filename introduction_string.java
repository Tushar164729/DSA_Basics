
public class introduction_string {
    public static void main(String args[])
    {
        String a="Tushar";
        String b="Tushar";
        System.out.println(a==b);

        //this above code works because in this both the reference variable a and b are pointing to the same object in the string pool..Now you will think what is string pool it is a space that is defined under the heap memory which will help the string objects to make the objects there and point to them there.....And in above code we used comprator opertor whcih compares that we are pointing to the same objcet or not


        //Now let's learn if we create the object/values outside the string pool then the value with same object character makes the two object in the memory

        String a1=new String("Kunal");
        String b1=new String("Kunal");

        System.out.println(a1==b1);  //creates the two objects with the same object characters and the reference variable are pointing to the two different objects

        //if we wnat to check that reference variable inn the heap have same value characters or not 

        //for that we use .equals method in String which is the inbuilt method in string class

        System.out.println(a1.equals(b1));//it return true

        System.out.println(a1.charAt(0));//it prints K

        String s="Tushar";
        System.out.println(s.length());

        String surname="Gupta";
        String fullName=s+" "+surname;
        System.out.println(fullName);

        int n=fullName.length();
        System.out.println(n);

        for(int i=0;i<n;i++){
            System.out.print(fullName.charAt(i));
            
        }
        System.out.println('\n');
        String s2="Hi! I am Tushar";
        String s1=s2.replaceAll("[^a-zA-Z0-9]"," "); //this is the regular expression which is used to remove the special characters from the string and provide the string with only the alphanumeric characters
        System.out.println(s1);

        String s3="what is your name";
        System.out.println(s3.substring(8,12));

        String s4="Tushar is the good boy";
        String s5[]=s4.split("//s+");
        for(String i:s5){
            System.out.print(i);
        }

        String s6=" hello world ";
        System.out.println(s.trim());
        
    }
}
