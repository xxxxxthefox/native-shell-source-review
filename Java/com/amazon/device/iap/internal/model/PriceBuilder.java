package com.amazon.device.iap.internal.model;

import com.amazon.device.iap.model.Price;
import java.math.BigDecimal;
import java.util.Currency;

/* JADX INFO: loaded from: classes.dex */
public class PriceBuilder {
    private Currency currency;
    private BigDecimal value;

    public Price build() {
        return new Price(this);
    }

    public PriceBuilder setCurrency(Currency currency) {
        this.currency = currency;
        return this;
    }

    public PriceBuilder setValue(BigDecimal bigDecimal) {
        this.value = bigDecimal;
        return this;
    }

    public Currency getCurrency() {
        return this.currency;
    }

    public BigDecimal getValue() {
        return this.value;
    }
}
