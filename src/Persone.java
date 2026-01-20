public class Persone{
    private  String fullName;
    private  int age;



    public Persone( String fulName, int ageP){
        fullName = fulName;
        age = ageP;
    }


    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Persone{" +
                ", fullName='" + fullName + '\'' +
                ", age=" + age +
                '}';
    }
}





