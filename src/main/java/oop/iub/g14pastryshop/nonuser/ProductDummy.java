package oop.iub.g14pastryshop.nonuser;

import oop.iub.g14pastryshop.nonuser.model.BranchProduct;

public class ProductDummy {

    public static BranchProduct[] getProducts() {
        return new BranchProduct[]{
                new BranchProduct("P001", "Chocolate Cake", 20, "Available"),
                new BranchProduct("P002", "Butter Croissant", 35, "Available"),
                new BranchProduct("P003", "Cheese Danish", 0, "Out of Stock"),
                new BranchProduct("P004", "Blueberry Cupcake", 15, "Available"),
                new BranchProduct("P005", "Fudge Brownie", 0, "Out of Stock"),
                new BranchProduct("P006", "Glazed Donut", 40, "Available")
        };
    }
}