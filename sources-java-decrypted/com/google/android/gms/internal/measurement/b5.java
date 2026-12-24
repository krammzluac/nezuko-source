package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class b5 extends v4 {
    @Override // com.google.android.gms.internal.measurement.v4
    public final Object c(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (g4.f2898c.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (g4.f2899d.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        String str2 = this.f3177a.f2776d;
        String strN = this.f3178b;
        if (str2 == null || !str2.isEmpty()) {
            strN = a2.a.n(str2, strN);
        }
        Log.e("PhenotypeFlag", "Invalid boolean value for " + strN + ": " + String.valueOf(obj));
        return null;
    }
}
