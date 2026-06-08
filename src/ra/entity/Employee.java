package ra.entity;

import java.util.Scanner;

public class Employee {
    private String employeeId;
    private String employeeName;
    private Role role;
    private double salary;

    public Employee() {
    }

    public Employee(String employeeId, String employeeName, Role role, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.role = role;
        this.salary = salary;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void inputData(Scanner scanner, Employee[] arrEmp, int index) {
        while (true) {
            System.out.print("Nhap ma nhan vien (E0001): ");
            String id = scanner.nextLine().trim();
            if (id.matches("^E\\d{4}$")) {
                boolean isExist = false;
                for (int i = 0; i < index; i++) {
                    if (arrEmp[i].getEmployeeId().equals(id)) {
                        isExist = true;
                        break;
                    }
                }
                if (!isExist) {
                    this.employeeId = id;
                    break;
                } else {
                    System.out.println("Ma nhan vien da ton tai!");
                }
            } else {
                System.out.println("Ma phai bat dau bang chu E va gom 5 ky tu!");
            }
        }

        while (true) {
            System.out.print("Nhap ten nhan vien (6-30 ky tu): ");
            String name = scanner.nextLine().trim();
            if (name.length() >= 6 && name.length() <= 30) {
                this.employeeName = name;
                break;
            } else {
                System.out.println("Do dai ten khong hop le!");
            }
        }

        while (true) {
            System.out.print("Chon vai tro (1.DEV, 2.TESTER, 3.PM, 4.BA): ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice == 1) { this.role = Role.DEV; break; }
                else if (choice == 2) { this.role = Role.TESTER; break; }
                else if (choice == 3) { this.role = Role.PM; break; }
                else if (choice == 4) { this.role = Role.BA; break; }
                else { System.out.println("Chon tu 1 den 4!"); }
            } catch (Exception e) {
                System.out.println("Vui long nhap so!");
            }
        }

        while (true) {
            System.out.print("Nhap luong (> 0): ");
            try {
                double sal = Double.parseDouble(scanner.nextLine());
                if (sal > 0) {
                    this.salary = sal;
                    break;
                } else {
                    System.out.println("Luong phai lon hon 0!");
                }
            } catch (Exception e) {
                System.out.println("Vui long nhap so thuc!");
            }
        }
    }

    public void displayData() {
        System.out.printf("Ma NV: %s | Ten: %-15s | Vai tro: %-7s | Luong: %.2f\n",
                employeeId, employeeName, role.toString(), salary);
    }
}