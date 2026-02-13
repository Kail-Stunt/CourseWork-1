//Создаём класс Employee, который содержит в себе данные о ФИО, номере отдела и зарплате работника
public class Employee {
    private String fullName;
    private int department;
    private int salary;
    //private int idCounter = 0;
    private static int id = 0;

    //Создаём коснтруктор для полей класса
    public Employee(String fullName, int department, int salary) {
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
        //Добавим статическую переменную, отвечающую за счётчик
        id++;

    }

    //Создадим геты для полей класса
    public String getFullName() {
        return fullName;
    }

    public int getDepartment() {
        return department;
    }

    public int getSalary() {
        return this.salary;
    }

    public int getId() {
        return id;
    }

    //Создадим сеттеры для полей "отдел" и "зарплата"
    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    //Переопределяем toString согласно задания
    @Override
    public String toString() {
        return "Сотрудник " + fullName + " из отдела № " + department + " с зарплатой " + salary;
    }

    //Прописываем printShortInfo
    public void printShortInfo() {
        System.out.print("Сотрудник с именем " + this.fullName + " и зарплатой " + this.salary + ".");
    }

    //Переопределяем equals согласно задания
    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Employee employee = (Employee) object;
        return salary == employee.salary;
    }

    // Переопределение hashCode обязательно при переопределении equals
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
