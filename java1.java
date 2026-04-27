class person {
    void work(){
    System.out.println("A person worked as a family member");
    }
    
}
class student extends person{
    void study(){
        System.out.println("As a student they studing in college");
    }
}
class graduatestudent extends student{
   
    void graduate(){
         String p="pass";
         String g="degree";
        if(p==g){
            System.out.println("the student is graduated");
        }
        else{
             System.out.println("the student not gratuated");
        }
    }
}



public class java1 {
    public static void main(String[] args) {
        student s=new student();
        s.study();
        graduatestudent s1=new graduatestudent();
        s1.graduate();
    }
    
}
