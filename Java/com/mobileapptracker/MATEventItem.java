package com.mobileapptracker;

import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class MATEventItem {
    public String attribute_sub1;
    public String attribute_sub2;
    public String attribute_sub3;
    public String attribute_sub4;
    public String attribute_sub5;
    public String itemname;
    public int quantity;
    public double revenue;
    public double unitPrice;

    public MATEventItem(String itemname, int quantity, double unitPrice, double revenue) {
        this.itemname = null;
        this.quantity = 0;
        this.unitPrice = 0.0d;
        this.revenue = 0.0d;
        this.attribute_sub1 = null;
        this.attribute_sub2 = null;
        this.attribute_sub3 = null;
        this.attribute_sub4 = null;
        this.attribute_sub5 = null;
        this.itemname = itemname;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.revenue = revenue;
    }

    public MATEventItem(String itemname, int quantity, double unitPrice, double revenue, String att1, String att2, String att3, String att4, String att5) {
        this.itemname = null;
        this.quantity = 0;
        this.unitPrice = 0.0d;
        this.revenue = 0.0d;
        this.attribute_sub1 = null;
        this.attribute_sub2 = null;
        this.attribute_sub3 = null;
        this.attribute_sub4 = null;
        this.attribute_sub5 = null;
        this.itemname = itemname;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.revenue = revenue;
        this.attribute_sub1 = att1;
        this.attribute_sub2 = att2;
        this.attribute_sub3 = att3;
        this.attribute_sub4 = att4;
        this.attribute_sub5 = att5;
    }

    public MATEventItem(String itemname, String att1, String att2, String att3, String att4, String att5) {
        this.itemname = null;
        this.quantity = 0;
        this.unitPrice = 0.0d;
        this.revenue = 0.0d;
        this.attribute_sub1 = null;
        this.attribute_sub2 = null;
        this.attribute_sub3 = null;
        this.attribute_sub4 = null;
        this.attribute_sub5 = null;
        this.itemname = itemname;
        this.attribute_sub1 = att1;
        this.attribute_sub2 = att2;
        this.attribute_sub3 = att3;
        this.attribute_sub4 = att4;
        this.attribute_sub5 = att5;
    }

    public String getAttrStringByName(String name) {
        if (name.equals("itemname")) {
            return this.itemname;
        }
        if (name.equals("quantity")) {
            return Integer.toString(this.quantity);
        }
        if (name.equals("unitPrice")) {
            return Double.toString(this.unitPrice);
        }
        if (name.equals("revenue")) {
            return Double.toString(this.revenue);
        }
        if (name.equals("attribute_sub1")) {
            return this.attribute_sub1;
        }
        if (name.equals("attribute_sub2")) {
            return this.attribute_sub2;
        }
        if (name.equals("attribute_sub3")) {
            return this.attribute_sub3;
        }
        if (name.equals("attribute_sub4")) {
            return this.attribute_sub4;
        }
        if (name.equals("attribute_sub5")) {
            return this.attribute_sub5;
        }
        return null;
    }

    public JSONObject toJSON() {
        HashMap map = new HashMap();
        if (this.itemname != null) {
            map.put("item", this.itemname);
        }
        map.put("quantity", Integer.toString(this.quantity));
        map.put("unit_price", Double.toString(this.unitPrice));
        map.put("revenue", Double.toString(this.revenue));
        if (this.attribute_sub1 != null) {
            map.put("attribute_sub1", this.attribute_sub1);
        }
        if (this.attribute_sub2 != null) {
            map.put("attribute_sub2", this.attribute_sub2);
        }
        if (this.attribute_sub3 != null) {
            map.put("attribute_sub3", this.attribute_sub3);
        }
        if (this.attribute_sub4 != null) {
            map.put("attribute_sub4", this.attribute_sub4);
        }
        if (this.attribute_sub5 != null) {
            map.put("attribute_sub5", this.attribute_sub5);
        }
        return new JSONObject(map);
    }
}
