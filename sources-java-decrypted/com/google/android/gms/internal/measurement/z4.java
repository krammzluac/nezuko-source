package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class z4 extends v4 {
    @Override // com.google.android.gms.internal.measurement.v4
    public final Object c(Object obj) {
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof String) {
            try {
                return Long.valueOf(Long.parseLong((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        String str = this.f3177a.f2776d;
        String strN = this.f3178b;
        if (str == null || !str.isEmpty()) {
            strN = a2.a.n(str, strN);
        }
        Log.e("PhenotypeFlag", "Invalid long value for " + strN + ": " + String.valueOf(obj));
        return null;
    }
}
