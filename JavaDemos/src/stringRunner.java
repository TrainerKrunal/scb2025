public class stringRunner {
    public static void main(String[] args) {

        String s = "Standard Chartered";
        System.out.println(s);

        String s1 = s + " Bank ";
        System.out.println(s1);

        String s2 = s.concat(" Bank");
        System.out.println(s2);

        //length
        int l1 = s.length();
        int l2 = s1.length();

        System.out.println(l1 + "==========" + l2);

        String x = "standard chartered";
        System.out.println(s.equals(x));
        System.out.println(s.equalsIgnoreCase(x));

        String s3 = "    Standard Chartered    ";
        System.out.println(s3);
        String newstring = s3.trim();
        System.out.println(newstring);

        String y = "";
        System.out.println(y.isEmpty());

        char c = s.charAt(3);
        System.out.println(c);

        int i1 = s.indexOf("d");
        System.out.println(i1);

        //Uppercase and Lowercase
        String u1 = x.toUpperCase();
        System.out.println(u1);

        String lowercase1 = u1.toLowerCase();
        System.out.println(lowercase1);

        String s5  = "jxvx";
        String s6 = s5.replaceAll("x","a");
        System.out.println(s6);

        System.out.println(s1);
        String[] data = s1.split(" ");
        for(String i : data){
            System.out.println(i);
        }

        //substring
        String z1 = s.substring(9);
        System.out.println(z1);

        String z2 = s.substring(0,5);
        System.out.println(z2);

        //StringBuffer creates mutable string
        StringBuffer sb = new StringBuffer(("Welcome all"));
        sb.append(" to Bank");
        System.out.println(sb);


    }
}
