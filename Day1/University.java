class UniversityMember {
    int memberId;
    public void checkIn() {
        System.out.println("Member checked in");
    }
}
class Staff extends UniversityMember {
    String department;
    public void attendMeeting() {
        System.out.println("Attending meeting in " + department + " department.");
    }
}
class professor extends Staff {
    String subject;
    public void conductLecture() {
        System.out.println("Conducting lecture on " + subject);
    }
}
class AdminOfficer extends Staff {
    String officeRoom;
    public void processFiles() {
        System.out.println("Processing files in office room " + officeRoom);
    }
}
class University {
    public static void main(String[] args) {
        professor prof = new professor();
        prof.memberId = 101;
        prof.department = "Computer Science";
        prof.subject = "Data Structures";
        prof.checkIn();
        prof.attendMeeting();
        prof.conductLecture();

        AdminOfficer admin = new AdminOfficer();
        admin.memberId = 102;
        admin.department = "Administration";
        admin.officeRoom = "A-101";
        admin.checkIn();
        admin.attendMeeting();
        admin.processFiles();
    }
}