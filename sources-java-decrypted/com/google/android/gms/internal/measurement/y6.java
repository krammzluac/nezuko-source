package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public abstract class y6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z6 f3223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z6 f3224b;

    static {
        z6 z6Var;
        try {
            z6Var = (z6) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            z6Var = null;
        }
        f3223a = z6Var;
        f3224b = new z6();
    }
}
