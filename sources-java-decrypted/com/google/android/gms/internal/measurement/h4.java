package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public abstract class h4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i4 f2918a;

    static {
        i4 i4Var;
        Uri uri = g4.f2896a;
        synchronized (j4.class) {
            try {
                if (j4.f2966a == null) {
                    j4.a(new k4());
                }
                i4Var = j4.f2966a;
            } catch (Throwable th) {
                throw th;
            }
        }
        f2918a = i4Var;
    }
}
