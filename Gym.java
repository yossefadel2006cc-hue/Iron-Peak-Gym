
import java.util.ArrayList;
import java.io.*;

public class Gym {

    public static ArrayList<Member> members = new ArrayList<>();

    public static void addMember(Member m) {

        members.add(m);

        saveMembers();
    }

    public static void saveMembers() {

        try {

            PrintWriter out = new PrintWriter("members.txt");

            for(Member x : members) {
                out.println(x.toString());
            }

            out.close();
        }

        catch(Exception e) {
            System.out.println("Error Saving");
        }
    }

    public static void loadMembers() {

        try {

            File file = new File("members.txt");

            if(!file.exists()) {
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));

            String line;

            while((line = br.readLine()) != null) {

                String[] data = line.split(",");

                String name = data[0];
                int age = Integer.parseInt(data[1]);
                String plan = data[2];

                Member m = new Member(name, age, plan);

                members.add(m);
            }

            br.close();
        }

        catch(Exception e) {
            System.out.println("Error Loading");
        }
    }
}
