package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class f implements n {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f2834s;

    public f(Boolean bool) {
        this.f2834s = bool == null ? false : bool.booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Boolean a() {
        return Boolean.valueOf(this.f2834s);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f2834s == ((f) obj).f2834s;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final String f() {
        return Boolean.toString(this.f2834s);
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Iterator g() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final n h() {
        return new f(Boolean.valueOf(this.f2834s));
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f2834s).hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Double i() {
        return Double.valueOf(this.f2834s ? 1.0d : 0.0d);
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final n o(String str, h.h hVar, ArrayList arrayList) {
        boolean zEquals = "toString".equals(str);
        boolean z = this.f2834s;
        if (zEquals) {
            return new p(Boolean.toString(z));
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", Boolean.toString(z), str));
    }

    public final String toString() {
        return String.valueOf(this.f2834s);
    }
}
