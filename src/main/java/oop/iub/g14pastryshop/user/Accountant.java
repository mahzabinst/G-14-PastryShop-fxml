package oop.iub.g14pastryshop.user;

import oop.iub.g14pastryshop.nonuser.*;

import java.io.Serializable;
import java.util.ArrayList;

public class Accountant implements Serializable {
        private static final long serialVersionUID = 1L;

        private String accountantId;
        private String fullName;
        private String email;
        private ArrayList<FinancialEntry> entries;

        public Accountant() {
            this.entries = new ArrayList<>();
        }

        public Accountant(String accountantId, String fullName, String email) {
            this.accountantId = accountantId;
            this.fullName = fullName;
            this.email = email;
            this.entries = new ArrayList<>();
        }

        public void addFinancialEntry(FinancialEntry entry) {
            if (entry != null) {
                entries.add(entry);
            }
        }

        public double getTotalNetFinancialImpact() {
            double total = 0.0;
            for (FinancialEntry entry : entries) {
                total += entry.calculateNetFinancialImpact();
            }
            return total;
        }

        public double getTotalGrossAmount() {
            double total = 0.0;
            for (FinancialEntry entry : entries) {
                total += entry.getGrossAmount();
            }
            return total;
        }

        public String getAccountantId() {
            return accountantId;
        }

        public void setAccountantId(String accountantId) {
            this.accountantId = accountantId;
        }

        public String getFullName() {
            return fullName;
        }

        public void setFullName(String fullName) {
            this.fullName = fullName;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public ArrayList<FinancialEntry> getEntries() {
            return entries;
        }

        public void setEntries(ArrayList<FinancialEntry> entries) {
            this.entries = (entries != null) ? entries : new ArrayList<>();
        }
    }