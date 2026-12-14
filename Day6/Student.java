package Day6;

 class Student {
    static String institute = "The Tech Forge Academy";
    int rollNo;
    Student(int rollNo){
        this.rollNo=rollNo;
    }
    static void showInstitute(){
        System.out.println(institute);
    }
    
}
class Main{
    public static void main(String args[]){
        Student.showInstitute();
        Student a=new Student(101);
        Student b=new Student(102);
        a.rollNo=30;
        System.out.println(a.rollNo);
        System.out.println(b.rollNo);
        a.institute="xyz";
        System.out.println(a.institute);
        System.out.println(b.institute);

}
}

