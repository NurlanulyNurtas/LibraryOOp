package library;

public final class Loan {
    private Book book;
    private LibraryMember member;
    private int daysBorrowed;
    private int allowedDays;
    private double dailyFine;
    private boolean active;

    public Loan() {
        this(null, null, 0, 14, 0.5, false);
    }

    public Loan(Book book, LibraryMember member, int daysBorrowed, int allowedDays,
                double dailyFine, boolean active) {
        this.book = book;
        this.member = member;
        this.setDaysBorrowed(daysBorrowed);
        this.setAllowedDays(allowedDays);
        this.setDailyFine(dailyFine);
        this.active = active;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public LibraryMember getMember() {
        return member;
    }

    public void setMember(LibraryMember member) {
        this.member = member;
    }

    public int getDaysBorrowed() {
        return daysBorrowed;
    }

    public void setDaysBorrowed(int daysBorrowed) {
        if (daysBorrowed < 0) {
            throw new IllegalArgumentException("Days borrowed must not be negative.");
        }
        this.daysBorrowed = daysBorrowed;
    }

    public double getDailyFine() {
        return dailyFine;
    }

    public int getAllowedDays() {
        return allowedDays;
    }

    public void setAllowedDays(int allowedDays) {
        if (allowedDays <= 0) {
            throw new IllegalArgumentException("Allowed days must be positive.");
        }
        this.allowedDays = allowedDays;
    }

    public void setDailyFine(double dailyFine) {
        if (!Double.isFinite(dailyFine) || dailyFine < 0) {
            throw new IllegalArgumentException("Daily fine must be a finite, non-negative number.");
        }
        this.dailyFine = dailyFine;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public double calculateFine() {
        int overdueDays = Math.max(0, daysBorrowed - allowedDays);
        return overdueDays * dailyFine;
    }

    public boolean startLoan() {
        if (active || book == null || member == null || !member.canBorrow()) {
            return false;
        }
        if (!book.borrow()) {
            return false;
        }
        this.daysBorrowed = 0;
        this.active = true;
        return true;
    }

    public boolean extend(int additionalDays) {
        if (!active || additionalDays <= 0 || additionalDays > Integer.MAX_VALUE - allowedDays) {
            return false;
        }
        this.allowedDays += additionalDays;
        return true;
    }

    public boolean closeLoan() {
        if (!active || book == null || !book.returnToShelf()) {
            return false;
        }
        this.active = false;
        return true;
    }
}
