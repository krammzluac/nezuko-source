package com.google.android.gms.internal.measurement;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class g implements n {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Double f2891s;

    public g(Double d9) {
        if (d9 == null) {
            this.f2891s = Double.valueOf(Double.NaN);
        } else {
            this.f2891s = d9;
        }
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Boolean a() {
        Double d9 = this.f2891s;
        return Boolean.valueOf((Double.isNaN(d9.doubleValue()) || d9.doubleValue() == 0.0d) ? false : true);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            return this.f2891s.equals(((g) obj).f2891s);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final String f() {
        Double d9 = this.f2891s;
        if (Double.isNaN(d9.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(d9.doubleValue())) {
            return d9.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(d9.doubleValue());
        BigDecimal bigDecimal = bigDecimalValueOf.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimalValueOf.stripTrailingZeros();
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimal.scale() > 0 ? bigDecimal.precision() : bigDecimal.scale()) - 1);
        String str = decimalFormat.format(bigDecimal);
        int iIndexOf = str.indexOf("E");
        if (iIndexOf <= 0) {
            return str;
        }
        int i9 = Integer.parseInt(str.substring(iIndexOf + 1));
        return ((i9 >= 0 || i9 <= -7) && (i9 < 0 || i9 >= 21)) ? str.replace("E-", "e-").replace("E", "e+") : bigDecimal.toPlainString();
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Iterator g() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final n h() {
        return new g(this.f2891s);
    }

    public final int hashCode() {
        return this.f2891s.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Double i() {
        return this.f2891s;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final n o(String str, h.h hVar, ArrayList arrayList) {
        if ("toString".equals(str)) {
            return new p(f());
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", f(), str));
    }

    public final String toString() {
        return f();
    }
}
