package com.heima.extendsDemo.assignment.assignment01;

/**
 * 在黑马程序员中有很多员工(Employee)。
 *
 * 按照工作内容不同分教研部员工(Teacher)和行政部员工(AdminStaff)
 *
 * 1. 教研部根据教学的方式不同又分为讲师(Lecturer)和助教(Tutor)
 * 2. 行政部根据负责事项不同,又分为维护专员(Maintainer),采购专员(Buyer)
 * 3. 公司的每一个员工都编号,姓名和其负责的工作
 * 4. 每个员工都有工作的功能，但是具体的工作内容又不一样。
 */
public class Test {
    static void main(String[] args) {
        Lecturer lecturer = new Lecturer("0001","张三");
        lecturer.work();

        Tutor tutor = new Tutor("0002","李四");
        tutor.work();

        Maintainer maintainer = new Maintainer("0003","王五");
        maintainer.work();

        Buyer buyer = new Buyer("0004","赵六");
        buyer.work();

        AdminStaff adminStaff = new AdminStaff("0005","小七");
        adminStaff.work();

        Teacher teacher = new Teacher("0006","小八");
        teacher.work();

        Employee employee = new Employee("0007","小九");
        employee.work();
    }
}
