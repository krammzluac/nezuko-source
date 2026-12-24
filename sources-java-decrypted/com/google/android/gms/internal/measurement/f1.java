package com.google.android.gms.internal.measurement;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public abstract class f1 implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f2868s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f2869t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f2870u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ h1 f2871v;

    public f1(h1 h1Var, boolean z) {
        this.f2871v = h1Var;
        h1Var.f2911b.getClass();
        this.f2868s = System.currentTimeMillis();
        h1Var.f2911b.getClass();
        this.f2869t = SystemClock.elapsedRealtime();
        this.f2870u = z;
    }

    public abstract void a();

    public void b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        h1 h1Var = this.f2871v;
        if (h1Var.f2915f) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e9) {
            h1Var.c(e9, false, this.f2870u);
            b();
        }
    }
}
