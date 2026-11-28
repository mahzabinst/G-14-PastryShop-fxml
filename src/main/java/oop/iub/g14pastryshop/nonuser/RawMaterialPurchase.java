package oop.iub.g14pastryshop.nonuser;

import java.io.Serializable;
import java.time.LocalDate;

public class RawMaterialPurchase {
        private static final long serialVersionUID = 1L;

        private String purchaseId;     // {primary}
        private String materialName;
        private double quantity;
        private double unitCost;
        private LocalDate purchaseDate;

        public RawMaterialPurchase(String purchaseId, String materialName, double quantity, double unitCost, LocalDate purchaseDate) {
            this.purchaseId = purchaseId;
            this.materialName = materialName;
            this.quantity = quantity;
            this.unitCost = unitCost;
            this.purchaseDate = purchaseDate;
        }

        public String getPurchaseId() {
            return purchaseId;
        }
        public String getMaterialName() {

            return materialName;
        }
        public double getQuantity() {

            return quantity;
        }
        public double getUnitCost() {
            return unitCost;
        }
        public LocalDate getPurchaseDate() {

            return purchaseDate;
        }
        public double getTotalCost() {

            return quantity * unitCost;
        }
    }

