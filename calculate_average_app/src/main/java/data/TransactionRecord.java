package data;

import java.math.BigDecimal;

public class TransactionRecord {
    private String user;
    private String date;
    private String category;
    private BigDecimal amount;

    public TransactionRecord(String user, String date, String category, BigDecimal amount) {
        this.user = user;
        this.date = date;
        this.category = category;
        this.amount = amount;
    }

    public String getUser() {
        return user;
    }

    public String getDate() {
        return date;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
