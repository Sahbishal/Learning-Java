package Intro.com;

public class str2 {
    public static void main(String[] args) {
        String name = "Ramesh";
        int value = name.length();
        System.out.println(value);
        String s = name.toUpperCase();
        System.out.println(s);
        System.out.println(name.substring(2));
        System.out.println(name.replace('a', 's'));
        System.out.println(name.startsWith("R"));
        System.out.println(name.charAt(3));
        System.out.println(name.indexOf("am"));


        String modifiedName = "Harryrry";
        System.out.println(modifiedName.indexOf("rry"));
        System.out.println(modifiedName.indexOf("rry", 4));
        System.out.println(modifiedName.lastIndexOf("rry"));


        String letter="Dear name,Thanks a lot";
        letter=letter.replace("name","Ravi");
        System.out.println(letter);
        String myletter="Dear Ramesh,\n Have a good day";
        System.out.println(myletter);

    }
}
