package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class a9 implements b9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b5 f2760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b5 f2761b;

    static {
        c5 c5Var = new c5(null, w4.a("com.google.android.gms.measurement"), "", "", true, false, true, false, null);
        c5Var.b("measurement.collection.event_safelist", true);
        f2760a = c5Var.b("measurement.service.store_null_safelist", true);
        f2761b = c5Var.b("measurement.service.store_safelist", true);
    }
}
