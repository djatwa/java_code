package learning.interpractice;

public class EmployeesGrig {
    int id;
    String name;
    long mobileNumber;
    String techStack;
    String client;
    String localtion;

    public EmployeesGrig(int id, String name, long mobileNumber, String techStack, String client, String localtion) {
        this.id = id;
        this.name = name;
        this.mobileNumber = mobileNumber;
        this.techStack = techStack;
        this.client = client;
        this.localtion = localtion;
    }

    public String getClient() {
        return client;
    }


}
