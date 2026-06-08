package ra.presentation;

import java.util.Scanner;
import ra.entity.Employee;
import ra.entity.Project;
import ra.entity.ProjectStatus;
import ra.entity.Role;

public class ProjectManagement {
    private static Employee[] arrEmp = new Employee[100];
    private static int empCount = 0;
    private static Project[] arrProject = new Project[100];
    private static int projectCount = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("==================== QUAN LY DU AN ====================");
            System.out.println("1. Quan ly nhan vien");
            System.out.println("2. Quan ly du an");
            System.out.println("3. Thoat");
            System.out.println("=======================================================");
            System.out.print("Lua chon cua ban: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice == 1) {
                    menuEmployee(scanner);
                } else if (choice == 2) {
                    menuProject(scanner);
                } else if (choice == 3) {
                    System.out.println("Da thoat chuong trinh!");
                    break;
                } else {
                    System.out.println("Vui long chon tu 1 den 3!");
                }
            } catch (Exception e) {
                System.out.println("Vui long nhap mot so nguyen!");
            }
        }
    }

    private static void menuEmployee(Scanner scanner) {
        while (true) {
            System.out.println("==================== QUAN LY NHAN VIEN ====================");
            System.out.println("1. Them nhan vien");
            System.out.println("2. Hien thi danh sach nhan vien");
            System.out.println("3. Cap nhat thong tin nhan vien");
            System.out.println("4. Xoa nhan vien");
            System.out.println("5. Tim kiem nhan vien theo ten");
            System.out.println("6. Sap xep nhan vien theo luong giam dan");
            System.out.println("7. Thoat");
            System.out.println("===========================================================");
            System.out.print("Lua chon cua ban: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice == 1) {
                    System.out.print("Nhap so luong nhan vien muon them: ");
                    int n = Integer.parseInt(scanner.nextLine());
                    for (int i = 0; i < n; i++) {
                        System.out.println("Nhap thong tin nhan vien thu " + (i + 1) + ":");
                        Employee emp = new Employee();
                        emp.inputData(scanner, arrEmp, empCount);
                        arrEmp[empCount++] = emp;
                    }
                } else if (choice == 2) {
                    if (empCount == 0) {
                        System.out.println("Danh sach nhan vien dang trong!");
                    } else {
                        for (int i = 0; i < empCount; i++) {
                            arrEmp[i].displayData();
                        }
                    }
                } else if (choice == 3) {
                    System.out.print("Nhap ma nhan vien can cap nhat: ");
                    String id = scanner.nextLine().trim();
                    int foundIdx = -1;
                    for (int i = 0; i < empCount; i++) {
                        if (arrEmp[i].getEmployeeId().equals(id)) {
                            foundIdx = i;
                            break;
                        }
                    }
                    if (foundIdx != -1) {
                        System.out.println("Nhap lai ten nhan vien (6-30 ky tu): ");
                        String name = scanner.nextLine().trim();
                        if (name.length() >= 6 && name.length() <= 30) {
                            arrEmp[foundIdx].setEmployeeName(name);
                        }
                        System.out.print("Chon vai tro moi (1.DEV, 2.TESTER, 3.PM, 4.BA): ");
                        int rChoice = Integer.parseInt(scanner.nextLine());
                        if (rChoice == 1) arrEmp[foundIdx].setRole(Role.DEV);
                        else if (rChoice == 2) arrEmp[foundIdx].setRole(Role.TESTER);
                        else if (rChoice == 3) arrEmp[foundIdx].setRole(Role.PM);
                        else if (rChoice == 4) arrEmp[foundIdx].setRole(Role.BA);

                        System.out.print("Nhap luong moi: ");
                        double sal = Double.parseDouble(scanner.nextLine());
                        if (sal > 0) arrEmp[foundIdx].setSalary(sal);
                        System.out.println("Cap nhat thong tin thanh cong!");
                    } else {
                        System.out.println("Khong tim thay ma nhan vien nay!");
                    }
                } else if (choice == 4) {
                    System.out.print("Nhap ma nhan vien can xoa: ");
                    String id = scanner.nextLine().trim();
                    int foundIdx = -1;
                    for (int i = 0; i < empCount; i++) {
                        if (arrEmp[i].getEmployeeId().equals(id)) {
                            foundIdx = i;
                            break;
                        }
                    }
                    if (foundIdx != -1) {
                        boolean isBusy = false;
                        for (int i = 0; i < projectCount; i++) {
                            for (Employee e : arrProject[i].getEmployees()) {
                                if (e.getEmployeeId().equals(id)) {
                                    isBusy = true;
                                    break;
                                }
                            }
                        }
                        if (!isBusy) {
                            for (int i = foundIdx; i < empCount - 1; i++) {
                                arrEmp[i] = arrEmp[i + 1];
                            }
                            arrEmp[empCount - 1] = null;
                            empCount--;
                            System.out.println("Xoa nhan vien thanh cong!");
                        } else {
                            System.out.println("Nhan vien dang tham gia du an, khong the xoa!");
                        }
                    } else {
                        System.out.println("Khong tim thay ma nhan vien!");
                    }
                } else if (choice == 5) {
                    System.out.print("Nhap ten nhan vien can tim: ");
                    String keyword = scanner.nextLine().trim().toLowerCase();
                    boolean found = false;
                    for (int i = 0; i < empCount; i++) {
                        if (arrEmp[i].getEmployeeName().toLowerCase().contains(keyword)) {
                            arrEmp[i].displayData();
                            found = true;
                        }
                    }
                    if (!found) System.out.println("Khong tim thay ket qua!");
                } else if (choice == 6) {
                    for (int i = 0; i < empCount - 1; i++) {
                        for (int j = i + 1; j < empCount; j++) {
                            if (arrEmp[i].getSalary() < arrEmp[j].getSalary()) {
                                Employee temp = arrEmp[i];
                                arrEmp[i] = arrEmp[j];
                                arrEmp[j] = temp;
                            }
                        }
                    }
                    System.out.println("Da sap xep danh sach theo luong giam dan!");
                } else if (choice == 7) {
                    break;
                }
            } catch (Exception e) {
                System.out.println("Loi thao tac! Vui long kiem tra lai.");
            }
        }
    }

    private static void menuProject(Scanner scanner) {
        while (true) {
            System.out.println("==================== QUAN LY DU AN ====================");
            System.out.println("1. Them du an");
            System.out.println("2. Hien thi danh sach du an");
            System.out.println("3. Cap nhat thong tin du an");
            System.out.println("4. Xoa du an (chi khi chua co nhan vien tham gia)");
            System.out.println("5. Them nhan vien vao du an");
            System.out.println("6. Tim du an theo ten");
            System.out.println("7. Thong ke so luong nhan vien theo vai tro trong tung du an");
            System.out.println("8. Tim du an dang chay va gan ket thuc nhat");
            System.out.println("9. Thoat");
            System.out.println("=======================================================");
            System.out.print("Lua chon cua ban: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice == 1) {
                    Project proj = new Project();
                    proj.inputData(scanner, arrProject, projectCount, arrEmp, empCount);
                    arrProject[projectCount++] = proj;
                    System.out.println("Them du an moi thanh cong!");
                } else if (choice == 2) {
                    if (projectCount == 0) {
                        System.out.println("Danh sach du an dang trong!");
                    } else {
                        for (int i = 0; i < projectCount; i++) {
                            arrProject[i].displayData();
                        }
                    }
                } else if (choice == 3) {
                    System.out.print("Nhap ma du an can cap nhat: ");
                    String id = scanner.nextLine().trim();
                    int foundIdx = -1;
                    for (int i = 0; i < projectCount; i++) {
                        if (arrProject[i].getProjectId().equals(id)) {
                            foundIdx = i;
                            break;
                        }
                    }
                    if (foundIdx != -1) {
                        System.out.print("Nhap ten du an moi: ");
                        String name = scanner.nextLine().trim();
                        if (name.length() >= 10 && name.length() <= 50) {
                            arrProject[foundIdx].setProjectName(name);
                        }
                        System.out.print("Chon trang thai moi (1.PLANNING, 2.RUNNING, 3.FINISHED): ");
                        int stChoice = Integer.parseInt(scanner.nextLine());
                        if (stChoice == 1) arrProject[foundIdx].setStatus(ProjectStatus.PLANNING);
                        else if (stChoice == 2) arrProject[foundIdx].setStatus(ProjectStatus.RUNNING);
                        else if (stChoice == 3) arrProject[foundIdx].setStatus(ProjectStatus.FINISHED);
                        System.out.println("Cap nhat thong tin du an thanh cong!");
                    } else {
                        System.out.println("Khong tim thay ma du an!");
                    }
                } else if (choice == 4) {
                    System.out.print("Nhap ma du an can xoa: ");
                    String id = scanner.nextLine().trim();
                    int foundIdx = -1;
                    for (int i = 0; i < projectCount; i++) {
                        if (arrProject[i].getProjectId().equals(id)) {
                            foundIdx = i;
                            break;
                        }
                    }
                    if (foundIdx != -1) {
                        if (arrProject[foundIdx].getEmployees().length == 0) {
                            for (int i = foundIdx; i < projectCount - 1; i++) {
                                arrProject[i] = arrProject[i + 1];
                            }
                            arrProject[projectCount - 1] = null;
                            projectCount--;
                            System.out.println("Xoa du an thanh cong!");
                        } else {
                            System.out.println("Du an da co nhan vien tham gia, khong the xoa!");
                        }
                    } else {
                        System.out.println("Khong tim thay ma du an!");
                    }
                } else if (choice == 5) {
                    System.out.print("Nhap ma du an: ");
                    String pId = scanner.nextLine().trim();
                    int pIdx = -1;
                    for (int i = 0; i < projectCount; i++) {
                        if (arrProject[i].getProjectId().equals(pId)) {
                            pIdx = i;
                            break;
                        }
                    }
                    if (pIdx != -1) {
                        System.out.print("Nhap ma nhan vien muon them vao du an: ");
                        String eId = scanner.nextLine().trim();
                        Employee targetEmp = null;
                        for (int i = 0; i < empCount; i++) {
                            if (arrEmp[i].getEmployeeId().equals(eId)) {
                                targetEmp = arrEmp[i];
                                break;
                            }
                        }
                        if (targetEmp != null) {
                            Employee[] currentEmps = arrProject[pIdx].getEmployees();
                            boolean isAlreadyIn = false;
                            for (Employee e : currentEmps) {
                                if (e.getEmployeeId().equals(eId)) {
                                    isAlreadyIn = true;
                                    break;
                                }
                            }
                            if (!isAlreadyIn) {
                                Employee[] newEmps = new Employee[currentEmps.length + 1];
                                System.arraycopy(currentEmps, 0, newEmps, 0, currentEmps.length);
                                newEmps[currentEmps.length] = targetEmp;
                                arrProject[pIdx].setEmployees(newEmps);
                                System.out.println("Them nhan vien vao du an thanh cong!");
                            } else {
                                System.out.println("Nhan vien nay da o trong du an tu truoc!");
                            }
                        } else {
                            System.out.println("Ma nhan vien khong ton tai!");
                        }
                    } else {
                        System.out.println("Ma du an khong ton tai!");
                    }
                } else if (choice == 6) {
                    System.out.print("Nhap ten du an can tim: ");
                    String keyword = scanner.nextLine().trim().toLowerCase();
                    boolean found = false;
                    for (int i = 0; i < projectCount; i++) {
                        if (arrProject[i].getProjectName().toLowerCase().contains(keyword)) {
                            arrProject[i].displayData();
                            found = true;
                        }
                    }
                    if (!found) System.out.println("Khong tim thay du an phu hop!");
                } else if (choice == 7) {
                    for (int i = 0; i < projectCount; i++) {
                        Project p = arrProject[i];
                        int dev = 0, tester = 0, pm = 0, ba = 0;
                        for (Employee e : p.getEmployees()) {
                            if (e.getRole() == Role.DEV) dev++;
                            else if (e.getRole() == Role.TESTER) tester++;
                            else if (e.getRole() == Role.PM) pm++;
                            else if (e.getRole() == Role.BA) ba++;
                        }
                        System.out.printf("Du an: %s | DEV: %d, TESTER: %d, PM: %d, BA: %d\n",
                                p.getProjectName(), dev, tester, pm, ba);
                    }
                } else if (choice == 8) {
                    Project nearestEndProject = null;
                    for (int i = 0; i < projectCount; i++) {
                        if (arrProject[i].getStatus() == ProjectStatus.RUNNING) {
                            if (nearestEndProject == null) {
                                nearestEndProject = arrProject[i];
                            } else if (arrProject[i].getEndDate().isBefore(nearestEndProject.getEndDate())) {
                                nearestEndProject = arrProject[i];
                            }
                        }
                    }
                    if (nearestEndProject != null) {
                        System.out.println("Du an dang chay va sap hoan thanh nhat la:");
                        nearestEndProject.displayData();
                    } else {
                        System.out.println("Khong co du an nao dang chay (RUNNING)!");
                    }
                } else if (choice == 9) {
                    break;
                }
            } catch (Exception e) {
                System.out.println("Thao tac loi! Kiem tra lai du lieu dau vao.");
            }
        }
    }
}