import java.util.Scanner;

//Создаём основной класс для курсовой работы
public class CourseWork_1 {
    public static void main(String[] args) {
        //Добавим класс Scanner для ввода данных с клавиатуры
        Scanner scanner = new Scanner(System.in);
        //Запускаем бесконечный цикл
        String fullName;
        int department;
        int salary;
        for (int i = 1; i != 0; ) {
            System.out.print("Вы готовы к вводу? (1 - да, 0 - нет) -  ");
            i = scanner.nextInt();
            switch (i) {
                //Выходим из цикла
                case 0:
                    System.out.println("Отлично! Закончим ввод сотрудников.\n");
                    break;
                //Вводим сотрудника
                case 1:
                    System.out.println("Введите ФИО сотрудника:");
                    fullName = scanner.next();
                    System.out.println("Введите номер отдела (от 1 до 5): ");
                    department = scanner.nextByte();
                    if (department < 1 || department > 5) {
                        System.out.println("Такого отдела у нас не существует!");
                        continue;
                    }
                    System.out.println("Введите заработную плату: ");
                    salary = scanner.nextInt();
                    if (salary < 0) {
                        System.out.println("У сотрудника не может быть зарплата ноль или ниже нуля!");
                        continue;
                    }
                    //Передаём информацию в класс Employee
                    Employee employee = new Employee(fullName, department, salary);
                    //Заполняем массив значений класса EmployeeBook
                    EmployeeBook.fillAnArray(employee);
                    break;
                default:
                    System.out.println("Нужно ввести 0 или 1!");
            }
        }

//Выведем в консоль всех добавленных сотрудников
        EmployeeBook.listAllEmployees();

//Вычислим среднюю зарплату сотрудников
        EmployeeBook.getMidlSalary();

//Вычисляем налоги
        String taxShema = "";
        for (int i = 1; i != 0; ) {
            System.out.print("\nВведите схему налогооблажения: 0 для пропорциональной и 1 для прогрессивной - ");
            byte taxId = scanner.nextByte();
            switch (taxId) {
                case 0:
                    taxShema = "PROPORTIONAL";
                    i = 0;
                    break;
                case 1:
                    taxShema = "PROGRESSIVE";
                    i = 0;
                    break;
                default:
                    System.out.println("Нет такой схемы налогооблажения!");
            }
        }
        EmployeeBook.calculateTaxes(taxShema);

//Проведём индексацию зарплат
        System.out.println("\nПроведём индексацию по отделам");
//Запрашиваем номер отдела
        int departmentId = 0;
        int salaryRiseGrade = 0;
        for (int i = 1; i != 0; ) {
            System.out.print("Введите номер отдела (от 1 до 5) - ");
            departmentId = scanner.nextByte();
            if (departmentId < 1 || departmentId > 5) {
                System.out.println("Нет такого отдела!");
                continue;
            } else {
                i = 0;
            }
        }
//Запрашиваем уровень индексации
        for (int i = 1; i != 0; ) {
            System.out.print("Для отдела - " + departmentId + " проведём индексацию зарплат. На какой процент повысим оплату труда?");
            salaryRiseGrade = scanner.nextInt();
            if (salaryRiseGrade < 0 || salaryRiseGrade > 100) {
                System.out.println("Невозможно повысить зарплату на " + salaryRiseGrade + " процентов!");
                continue;
            } else {
                i = 0;
            }
        }
        EmployeeBook.salaryIndexation(departmentId, salaryRiseGrade);

//Получить в качестве параметра номер отдела (1–5) и цифру зарплаты и вывести первого сотрудника этого отдела с зарплатой больше указанной вместе с порядковым номером в списке.
//Запросим уровень зарплаты сотрудника, больше которой нужно получить результат
        System.out.println("\nВыведем первого сотрудника с зарплатой больше запрошенной");
        for (int i = 1; i != 0; ) {
            System.out.print("Введите номер отдела, в котором найдём зарплату выше заданной (от 1 до 5):");
            departmentId = scanner.nextInt();
            if (departmentId < 1 || departmentId > 5) {
                System.out.println("Нет такого отдела!");
                continue;
            } else {
                i = 0;
            }
            System.out.print("Ищем в отделе " + departmentId + ". Выше какого уровня зарплаты вывести первого сотрудника? ");
            int salaryMaxDep = scanner.nextInt();
            EmployeeBook.calculateSalaryMaxDep(departmentId, salaryMaxDep);
        }

//Получить в качестве параметра цифру зарплаты wage и число сотрудников employeeNumber и вывести первые employeeNumber сотрудников с зарплатой меньше wage.
        System.out.println("\nВведите уровень зарплаты, ниже которой нужно найти сотрудников: ");
        int wage = scanner.nextInt();
        for (int i = 1; i != 0; ) {
            if (wage < 0) {
                System.out.println("Вы ввели зарплату ниже нуля!");
                continue;
            } else {
                i = 0;
            }
            System.out.println("Введите число сотрудников, до которого будем искать: ");
            int employeeNumber = scanner.nextInt();
            if (employeeNumber <= 0) {
                System.out.println("Вы ввели количество сотрудников ниже нуля или равно нулю!");
                continue;
            } else {
                i = 0;
            }
            EmployeeBook.findeMinSalaryEmployee(wage, employeeNumber);
        }


//Получить в качестве параметра объект сотрудника и вернуть boolean, есть ли такой сотрудник в массиве с точки зрения бухгалтерского учета (по зарплате) или нет.
        System.out.println("\nВведём данные по сотруднику и сравним его с введёнными ранее по зарплате:");
        for (int i = 1; i != 0; ) {
            //Вводим сотрудника
            System.out.println("Введите ФИО сотрудника:");
            fullName = scanner.next();
            System.out.println("Введите номер отдела (от 1 до 5): ");
            department = scanner.nextInt();
            if (department < 1 || department > 5) {
                System.out.println("Такого отдела у нас не существует!");
                continue;
            }
            System.out.println("Введите заработную плату: ");
            salary = scanner.nextInt();
            if (salary <= 0) {
                System.out.println("Вы ввели неверное значение зарплаты!");
                continue;
            }
            //Создадим элемент типа Employee
            Employee employee = new Employee(fullName, department, salary);
            EmployeeBook.employeeSalaryBoolean(employee);
            i = 0;
        }
//Находим свободную ячейку
        EmployeeBook.findNullCell();
    }
}