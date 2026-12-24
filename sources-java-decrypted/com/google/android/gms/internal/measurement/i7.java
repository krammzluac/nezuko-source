package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public abstract class i7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g7 f2955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g7 f2956b;

    static {
        g7 g7Var;
        try {
            g7Var = (g7) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            g7Var = null;
        }
        f2955a = g7Var;
        f2956b = new g7();
    }
}
