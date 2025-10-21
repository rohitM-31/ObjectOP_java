class Student {
    String name;
    String roll;

    Student(String name, String roll) {
        this.name = name;
        this.roll = roll;
    }

    public void displayInfo() {
        System.out.println(name);
        System.out.println(roll);
    }
}

class UnderGraduate extends Student {
    String branch;

    UnderGraduate(String name, String roll, String branch) {
        super(name, roll);
        this.branch = branch;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(branch);
    }
}

class PostUndergraduate extends Student {
    String branch;
    String project;

  
    PostUndergraduate(String name, String roll, String branch, String project) {
        super(name, roll);
        this.branch = branch;
        this.project = project;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(branch);
        System.out.println(project);
    }
}

class Main {
    public static void main(String args[]) {
        Student s1 = new UnderGraduate("Rohit", "21pa1a1274", "IT");
        Student s2 = new PostUndergraduate("vjnj", "21pa1a12937", "IT", "Threat-EYE");

        s1.displayInfo();
        System.out.println();
        s2.displayInfo();
    }
}
