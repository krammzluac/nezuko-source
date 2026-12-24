package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class u6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t6 f3165b = new t6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a7 f3166a;

    public u6() {
        a7 a7Var;
        a7[] a7VarArr = new a7[2];
        a7VarArr[0] = y5.f3222a;
        try {
            a7Var = (a7) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            a7Var = f3165b;
        }
        a7VarArr[1] = a7Var;
        v6 v6Var = new v6();
        v6Var.f3185a = a7VarArr;
        Charset charset = e6.f2811a;
        this.f3166a = v6Var;
    }
}
