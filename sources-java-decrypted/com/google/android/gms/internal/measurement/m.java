package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class m implements i, n {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final HashMap f3022s = new HashMap();

    @Override // com.google.android.gms.internal.measurement.n
    public final Boolean a() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.i
    public final n b(String str) {
        HashMap map = this.f3022s;
        return map.containsKey(str) ? (n) map.get(str) : n.f3039c;
    }

    @Override // com.google.android.gms.internal.measurement.i
    public final boolean d(String str) {
        return this.f3022s.containsKey(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            return this.f3022s.equals(((m) obj).f3022s);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final String f() {
        return "[object Object]";
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Iterator g() {
        return new k(this.f3022s.keySet().iterator());
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final n h() {
        String str;
        n nVarH;
        m mVar = new m();
        for (Map.Entry entry : this.f3022s.entrySet()) {
            boolean z = entry.getValue() instanceof i;
            HashMap map = mVar.f3022s;
            if (z) {
                str = (String) entry.getKey();
                nVarH = (n) entry.getValue();
            } else {
                str = (String) entry.getKey();
                nVarH = ((n) entry.getValue()).h();
            }
            map.put(str, nVarH);
        }
        return mVar;
    }

    public final int hashCode() {
        return this.f3022s.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.n
    public final Double i() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.i
    public final void n(String str, n nVar) {
        HashMap map = this.f3022s;
        if (nVar == null) {
            map.remove(str);
        } else {
            map.put(str, nVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.n
    public n o(String str, h.h hVar, ArrayList arrayList) {
        return "toString".equals(str) ? new p(toString()) : z5.n(this, new p(str), hVar, arrayList);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        HashMap map = this.f3022s;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb.append(String.format("%s: %s,", str, map.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }
}
