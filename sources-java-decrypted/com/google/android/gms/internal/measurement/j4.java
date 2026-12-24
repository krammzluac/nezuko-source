package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public abstract class j4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static i4 f2966a;

    public static synchronized void a(k4 k4Var) {
        if (f2966a != null) {
            throw new IllegalStateException("init() already called");
        }
        f2966a = k4Var;
    }
}
