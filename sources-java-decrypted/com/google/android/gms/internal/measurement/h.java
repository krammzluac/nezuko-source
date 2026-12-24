package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class h implements n {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final n f2907s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f2908t;

    public h(String str) {
        this.f2907s = n.f3039c;
        this.f2908t = str;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Boolean a() {
        throw new IllegalStateException("Control is not a boolean");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f2908t.equals(hVar.f2908t) && this.f2907s.equals(hVar.f2907s);
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final String f() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Iterator g() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final n h() {
        return new h(this.f2908t, this.f2907s.h());
    }

    public final int hashCode() {
        return this.f2907s.hashCode() + (this.f2908t.hashCode() * 31);
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Double i() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final n o(String str, h.h hVar, ArrayList arrayList) {
        throw new IllegalStateException("Control does not have functions");
    }

    public h(String str, n nVar) {
        this.f2907s = nVar;
        this.f2908t = str;
    }
}
