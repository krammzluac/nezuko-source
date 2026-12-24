package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class j implements i, n {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f2963s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final HashMap f2964t = new HashMap();

    public j(String str) {
        this.f2963s = str;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Boolean a() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.i
    public final n b(String str) {
        HashMap map = this.f2964t;
        return map.containsKey(str) ? (n) map.get(str) : n.f3039c;
    }

    public abstract n c(h.h hVar, List list);

    @Override // com.google.android.gms.internal.measurement.i
    public final boolean d(String str) {
        return this.f2964t.containsKey(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        String str = this.f2963s;
        if (str != null) {
            return str.equals(jVar.f2963s);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final String f() {
        return this.f2963s;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Iterator g() {
        return new k(this.f2964t.keySet().iterator());
    }

    @Override // com.google.android.gms.internal.measurement.n
    public n h() {
        return this;
    }

    public final int hashCode() {
        String str = this.f2963s;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Double i() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.i
    public final void n(String str, n nVar) {
        HashMap map = this.f2964t;
        if (nVar == null) {
            map.remove(str);
        } else {
            map.put(str, nVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final n o(String str, h.h hVar, ArrayList arrayList) {
        return "toString".equals(str) ? new p(this.f2963s) : z5.n(this, new p(str), hVar, arrayList);
    }
}
