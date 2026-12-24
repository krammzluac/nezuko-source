package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class ea implements fa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b5 f2829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a5 f2830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z4 f2831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z4 f2832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d5 f2833e;

    static {
        c5 c5Var = new c5(null, w4.a("com.google.android.gms.measurement"), "", "", true, false, true, false, null);
        f2829a = c5Var.b("measurement.test.boolean_flag", false);
        Double dValueOf = Double.valueOf(-3.0d);
        Object obj = v4.f3173g;
        f2830b = new a5(c5Var, "measurement.test.double_flag", dValueOf);
        f2831c = c5Var.a("measurement.test.int_flag", -2L);
        f2832d = c5Var.a("measurement.test.long_flag", -1L);
        f2833e = c5Var.c("measurement.test.string_flag", "---");
    }
}
