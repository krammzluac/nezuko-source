package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public abstract class v5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u5 f3183a = new u5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u5 f3184b;

    static {
        u5 u5Var;
        try {
            u5Var = (u5) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            u5Var = null;
        }
        f3184b = u5Var;
    }
}
