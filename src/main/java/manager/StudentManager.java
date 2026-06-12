package manager;

import entity.Student;
import dao.StudentDao;

import java.util.List;

public class StudentManager {
    private StudentDao studentdao = new StudentDao();

    public StudentManager(){
        System.out.println("学生管理系统已启动，当前使用 MySQL 数据库");
    }

    public void addStudent(Student student){
        if(findStudent(student.getId()) != null){
            System.out.println("添加失败，id重复");
            return;
        }
        boolean result = studentdao.addStudent(student);
        if(result){
            System.out.println("添加成功");
        }else {
            System.out.println("添加失败");
        }
    }

    public void showAllStudent(){
        List<Student> list = studentdao.findAllStudents();
        if(list.size() == 0){
            System.out.println("当前无学生信息");
            return;
        }
        System.out.printf("%-10s%-10s%-10s%-10s","id","name","age","score");
        System.out.println();
        for(Student student : list){
            System.out.printf("%-10s%-10s%-10s%-10s",
                    student.getId(),
                    student.getName(),
                    student.getAge(),
                    student.getScore()
            );
            System.out.println();
        }
    }

    public void deleteStudent(String id){
        boolean result = studentdao.deleteStudent(id);
        if(result){
            System.out.println("删除成功");
        }else{
            System.out.println("该学生不存在");
        }
    }

    public Student findStudent(String id){
        return studentdao.findStudentById(id);
    }

    public void updateStudent(String id,String newName,int newAge,double newScore){
        Student student = findStudent(id);
        if(student == null){
            System.out.println("该学生不存在");
            return;
        }
        student.setName(newName);
        student.setAge(newAge);
        student.setScore(newScore);
        boolean result = studentdao.updateStudent(student);
        if(result){
            System.out.println("修改成功");
        }else{
            System.out.println("修改失败");
        }
    }
}
