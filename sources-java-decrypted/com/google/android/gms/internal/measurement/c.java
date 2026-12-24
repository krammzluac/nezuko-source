package com.google.android.gms.internal.measurement;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y5.l f2769d = y5.l.n(3, "_syn", "_err", "_el");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f2772c;

    public c(String str, long j5, HashMap map) {
        this.f2770a = str;
        this.f2771b = j5;
        HashMap map2 = new HashMap();
        this.f2772c = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    public static Object a(Object obj, Object obj2, String str) {
        if (!f2769d.contains(str) || !(obj2 instanceof Double)) {
            if (str.startsWith("_")) {
                return ((obj instanceof String) || obj == null) ? obj2 : obj;
            }
            if (obj instanceof Double) {
                return obj2;
            }
            if (!(obj instanceof Long)) {
                return obj instanceof String ? obj2.toString() : obj2;
            }
        }
        return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
    }

    public final /* synthetic */ Object clone() {
        return new c(this.f2770a, this.f2771b, new HashMap(this.f2772c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f2771b == cVar.f2771b && this.f2770a.equals(cVar.f2770a)) {
            return this.f2772c.equals(cVar.f2772c);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f2770a.hashCode() * 31;
        long j5 = this.f2771b;
        return this.f2772c.hashCode() + ((iHashCode + ((int) (j5 ^ (j5 >>> 32)))) * 31);
    }

    public final String toString() {
        return "Event{name='" + this.f2770a + "', timestamp=" + this.f2771b + ", params=" + String.valueOf(this.f2772c) + "}";
    }
}
