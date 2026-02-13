import java.util.ArrayList;

//Создаём класс EmployeeBook
public class EmployeeBook {
    //Определяем поля класса
    private static final ArrayList<Employee> employees = new ArrayList<Employee>(); //Определяем динамический массив
    private static int midlSalary = 0;//Определим заготовку для вычисления среднего значения зарплат
    private static final ArrayList<Double> taxes = new ArrayList<Double>();

    //Заполним массив и вычислим сумму зарплат
    public static void fillAnArray(Employee employee) {
        employees.add(employee);
    }

    //Выведем в консоль всех сотрудников кроме значений null
    public static void listAllEmployees() {
        System.out.println("\nСписок всех сотрудников с их данными:");
        for (Employee e : employees) {
            if (e != null) {
                System.out.println(e);
            }
        }
    }

    //Вычисляем среднее значение зарплат
    public static void getMidlSalary() {
        //В цикле вычислим общую сумму зарплат сотрудников
        for (int i = 0; i < employees.size(); i++) {
            midlSalary = (midlSalary + employees.get(i).getSalary());

        }
        midlSalary = midlSalary / employees.size();
        System.out.println("\nСреднее значение зарплат: " + midlSalary);
    }


    //Вычисляем налоги для каждого сотрудника
    public static void calculateTaxes(String taxShema) {
        switch (taxShema) {
            //Вычисляем по прогрессивной шкале
            case "PROGRESSIVE":
                for (int i = 0; i < employees.size(); i++) {
                    if (employees.get(i) != null && employees.get(i).getSalary() <= 150000) {
                        taxes.add((double) employees.get(i).getSalary() * 0.13);
                        System.out.println("Для сотрудника " + employees.get(i).getFullName() + " при зарплате " + employees.get(i).getSalary() + " налог составит " + taxes.get(i));
                    } else if (employees.get(i) != null && employees.get(i).getSalary() > 150000 && employees.get(i).getSalary() <= 350000) {
                        taxes.add((double) employees.get(i).getSalary() * 0.17);
                        System.out.println("Для сотрудника " + employees.get(i).getFullName() + " при зарплате " + employees.get(i).getSalary() + " налог составит " + taxes.get(i));
                    } else if (employees.get(i) != null && employees.get(i).getSalary() > 350000) {
                        taxes.add((double) employees.get(i).getSalary() * 0.21);
                        System.out.println("Для сотрудника " + employees.get(i).getFullName() + " при зарплате " + employees.get(i).getSalary() + " налог составит " + taxes.get(i));
                    }
                }
                break;
            //Вычисляем по пропорциональной шкале
            case "PROPORTIONAL":
                for (int i = 0; i < employees.size(); i++) {
                    if (employees.get(i) != null) {
                        taxes.add((double) employees.get(i).getSalary() * 0.13);
                        System.out.println("Для сотрудника " + employees.get(i).getFullName() + " при зарплате " + employees.get(i).getSalary() + " налог составит " + taxes.get(i));
                    }
                }
                break;
            //Учитываем неверный ввод параметра
            default:
                System.out.println("Невозможно рассчитать налог!");
        }
    }

    //Проведём индексацию зарплат для выбранного отдела
    public static void salaryIndexation(int departmentId, int salaryRiseGrade) {
        //Запустим цикл проверки и вычислений
        for (int i = 0; i < employees.size(); i++) {
            //Вводим условия: сотрудник существует (элемент массива не null), номер отдела сотрудника соответствует запрашиваемому
            if (employees.get(i) != null && departmentId == employees.get(i).getDepartment()) {
                //Вводим дополнительные переменные для изменения элемента массива, с именами полей класса Employee
                String fullName = employees.get(i).getFullName();
                int department = employees.get(i).getDepartment();
                int salary = employees.get(i).getSalary();
                //Создаём новый элемент класса Employee
                Employee employee = new Employee(fullName, department, salary);
                //Проводим индексацию зарплаты нужного сотрудника
                salary = salary + employees.get(i).getSalary() * salaryRiseGrade / 100;
                //Присваиваем новое значение полю salary нового элемента
                employee.setSalary(salary);
                //Обновляем элемент в массиве employees
                employees.set(i, employee);
//                System.out.println(employee);
            }
        }
    }

    //Найдём первую зарплату выше заданной в отделе после индексации
    public static void calculateSalaryMaxDep(int departmentId, int salaryMaxDep) {
        //Введём переменную счётчик
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i) != null && departmentId == employees.get(i).getDepartment()) {
                if (employees.get(i).getSalary() > salaryMaxDep) {
                    //Вводим дополнительные переменные для создания объекта employee, с именами полей класса Employee
                    String fullName = employees.get(i).getFullName();
                    int department = employees.get(i).getDepartment();
                    int salary = employees.get(i).getSalary();
                    //Создаём новый элемент класса Employee
                    Employee employeeMaxSal = new Employee(fullName, department, salary);
                    //Используем введённый ранее в Employee метод printShortInfo()
                    employeeMaxSal.printShortInfo();
                    System.out.println(" Является " + (i + 1) + " по порядку.");
                    break;
                }
            }
        }

    }

    //Найдём заданное число первых сотрудников с зарплатой, ниже указанной
    public static void findeMinSalaryEmployee(int wage, int employeeNumber) {
        //Введём переменную для вычисления минимальной зарплаты
        int minWage = Integer.MAX_VALUE;
        //Проверим не больше ли имеющихся в компании сотрудников запрашивается
        if (employeeNumber > employees.size()) {
            System.out.println("Вы ввели количество сотрудников для поиска более имеющихся в компании! Ищем по всем сотрудникам");
            //Приведём переменную employeeNumber к нумерации массива employees
            int numberCalculate = employeeNumber - employees.size();
            employeeNumber = employeeNumber - numberCalculate - 1;
        }
        //Проверяем что введёна зарплата больше нуля и количество запрошенных сотрудников не меньше 0
        if (wage <= 0 || employeeNumber < 0) {
            System.out.println("Введёно неверное число сотрудников или запрошенная зарплата равная или ниже нуля!");
        } else {
            int i = 0;
            while (i <= employeeNumber) {
                //Вводим дополнительные переменные для изменения элемента массива, с именами полей класса Employee
//                String fullName = employees.get(i).getFullName();
//                int department = employees.get(i).getDepartment();
//                int salary = employees.get(i).getSalary();
//                //Создаём новый элемент класса Employee
//                Employee employee = new Employee(fullName, department, salary);
                if (minWage >= employees.get(i).getSalary()) {
                    minWage = employees.get(i).getSalary();
                    System.out.println("Сотрудник " + employees.get(i) + " № " + (i + 1) + " по порядку с зарплатой ниже " + wage);
                    ++i;
                }
            }
        }
    }

    //Найдём сотрудника с указанной зарплатой
    public static void employeeSalaryBoolean(Employee employee) {
        boolean employeeBool;
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).equals(employee)) {
                employeeBool = true;
                System.out.println(employees.get(i) + " в сопоставлении с заданным " + employee + " сочетается по зарплате со значением - " + employeeBool);
            } else {
                employeeBool = false;
                System.out.println(employees.get(i) + " в сопоставлении с заданным " + employee + " сочетается по зарплате со значением - " + employeeBool);
            }
        }
    }

    //Найдём пустую ячейку в массиве (я использую динамический массив и проверку на нуль, ниже нуля при вводе номера отдела и зарплаты! Потому введу элемент массива самостоятельно.)
    public static void findNullCell() {
        boolean nullCell = false;
        int i;
        for (i = 0; i < employees.size(); i++) {
            if (employees.get(i).equals(null)) {
                nullCell = true;
            }
        }
        System.out.println("\nВ массиве есть свободные ячейки? - " + nullCell);
        System.out.println("Добавим пустую ячейку");
        Employee nullEmployee = new Employee(null, 0, 0);
        employees.add(nullEmployee);
        if (employees.get(i) == nullEmployee) {
            nullCell = true;
        }
        System.out.println("\nВ массиве есть свободные ячейки? - " + nullCell);
    }
}