package ra.entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Project {
    private String projectId;
    private String projectName;
    private LocalDate startDate;
    private LocalDate endDate;
    private Employee[] employees;
    private ProjectStatus status;

    public Project() {
        this.employees = new Employee[0];
    }

    public Project(String projectId, String projectName, LocalDate startDate, LocalDate endDate, Employee[] employees, ProjectStatus status) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.employees = employees;
        this.status = status;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Employee[] getEmployees() {
        return employees;
    }

    public void setEmployees(Employee[] employees) {
        this.employees = employees;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectStatus status) {
        this.status = status;
    }

    public void inputData(Scanner scanner, Project[] arrProject, int index, Employee[] arrEmp, int empIndex) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        while (true) {
            System.out.print("Nhap ma du an (P0001): ");
            String id = scanner.nextLine().trim();
            if (id.matches("^P\\d{4}$")) {
                boolean isExist = false;
                for (int i = 0; i < index; i++) {
                    if (arrProject[i].getProjectId().equals(id)) {
                        isExist = true;
                        break;
                    }
                }
                if (!isExist) {
                    this.projectId = id;
                    break;
                } else {
                    System.out.println("Ma du an da ton tai!");
                }
            } else {
                System.out.println("Ma phai bat dau bang chu P va gom 5 ky tu!");
            }
        }

        while (true) {
            System.out.print("Nhap ten du an (10-50 ky tu): ");
            String name = scanner.nextLine().trim();
            if (name.length() >= 10 && name.length() <= 50) {
                boolean isExist = false;
                for (int i = 0; i < index; i++) {
                    if (arrProject[i].getProjectName().equalsIgnoreCase(name)) {
                        isExist = true;
                        break;
                    }
                }
                if (!isExist) {
                    this.projectName = name;
                    break;
                } else {
                    System.out.println("Ten du an nay da ton tai!");
                }
            } else {
                System.out.println("Do dai ten du an khong hop le!");
            }
        }

        while (true) {
            System.out.print("Nhap ngay bat dau (dd/MM/yyyy): ");
            try {
                this.startDate = LocalDate.parse(scanner.nextLine().trim(), formatter);
                break;
            } catch (Exception e) {
                System.out.println("Dinh dang ngay khong hop le!");
            }
        }

        while (true) {
            System.out.print("Nhap ngay ket thuc (dd/MM/yyyy): ");
            try {
                LocalDate end = LocalDate.parse(scanner.nextLine().trim(), formatter);
                if (end.isAfter(this.startDate) || end.isEqual(this.startDate)) {
                    this.endDate = end;
                    break;
                } else {
                    System.out.println("Ngay ket thuc phai sau hoac bang ngay bat dau!");
                }
            } catch (Exception e) {
                System.out.println("Dinh dang ngay khong hop le!");
            }
        }

        while (true) {
            System.out.print("Chon trang thai (1.PLANNING, 2.RUNNING, 3.FINISHED): ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice == 1) { this.status = ProjectStatus.PLANNING; break; }
                else if (choice == 2) { this.status = ProjectStatus.RUNNING; break; }
                else if (choice == 3) { this.status = ProjectStatus.FINISHED; break; }
                else { System.out.println("Chon tu 1 den 3!"); }
            } catch (Exception e) {
                System.out.println("Vui long nhap so!");
            }
        }
    }

    public void displayData() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.printf("Ma DA: %s | Ten DA: %-20s | Tu: %s -> Den: %s | Trang thai: %s\n",
                projectId, projectName, startDate.format(formatter), endDate.format(formatter), status.toString());
        if (employees != null && employees.length > 0) {
            System.out.println("  [Danh sach nhan vien tham gia]");
            for (Employee emp : employees) {
                System.out.print("   -> ");
                emp.displayData();
            }
        } else {
            System.out.println("  [Chua co nhan vien tham gia du an nay]");
        }
    }
}