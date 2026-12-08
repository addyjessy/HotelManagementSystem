public abstract class HotelStaff {
    protected String staffId;
    protected String staffName;
    protected String department;

    public HotelStaff(String staffId, String staffName, String department) {
        this.staffId = staffId;
        this.staffName = staffName;
        this.department = department;
    }

    public abstract double calculateMonthlyPay();

    public void displayStaffDetails() {
        System.out.println("Staff ID  : " + staffId);
        System.out.println("Name      : " + staffName);
        System.out.println("Department: " + department);
    }
}