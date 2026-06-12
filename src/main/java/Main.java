import entity.Student;
import manager.StudentManager;
import utils.InputUtil;

public class Main {
    public static void main(String[] args) {

        StudentManager manager = new StudentManager();
        while (true){
            System.out.println("-----学生管理系统-----");
            System.out.println("1 添加学生");
            System.out.println("2 删除学生");
            System.out.println("3 修改学生");
            System.out.println("4 查询学生");
            System.out.println("5 显示全部");
            System.out.println("0 退出");

            int choice = InputUtil.getInt();
            switch(choice){
                case 1:

                    addStudent(manager);
                    break;

                case 2:

                    System.out.println("请输入删除id：");
                    manager.deleteStudent(InputUtil.getString());
                    break;

                case 3:

                    updateStudent(manager);
                    break;

                case 4:

                    findStudent(manager);
                    break;

                case 5:

                    manager.showAllStudent();
                    break;

                case 0:

                    System.out.println("退出成功");
                    return;

                default:
                    System.out.println("输入有误，请重新输入");
            }
        }
    }

    private static void findStudent(StudentManager manager) {
        System.out.println("请输入查询id");
        Student student = manager.findStudent(InputUtil.getString());
        if(student == null){
            System.out.println("该学生不存在");
        }else{
            System.out.printf("%-10s%-10s%-10s%-10s",
                    student.getId(),
                    student.getName(),
                    student.getAge(),
                    student.getScore()
            );
            System.out.println();
        }
    }

    private static void updateStudent(StudentManager manager) {
        System.out.println("请输入修改id：");
        String updateId = InputUtil.getString();
        System.out.println("新姓名：");
        String newName = InputUtil.getString();
        System.out.println("新年龄：");
        int newAge = InputUtil.getInt();
        System.out.println("新成绩：");
        double newScore = InputUtil.getDouble();

        manager.updateStudent(updateId,newName,newAge,newScore);
        System.out.println("修改完成");
    }

    private static void addStudent(StudentManager manager) {
        System.out.println("请输入id：");
        String id = InputUtil.getString();
        System.out.println("请输入姓名：");
        String name = InputUtil.getString();
        System.out.println("请输入年龄：");
        int age = InputUtil.getInt();
        System.out.println("请输入成绩：");
        double score = InputUtil.getDouble();

        Student student = new Student(id,name,age,score);
        manager.addStudent(student);
    }
}
