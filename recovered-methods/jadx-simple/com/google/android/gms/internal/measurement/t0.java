package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends h0 implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f3148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3149b;

    public t0() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        this.f3148a = new AtomicReference();
    }

    public static Object v(Bundle r8, Class r9) {
        if (r8 == null) goto L11;
        Object r10 = r8.get("r");
        if (r10 == null) goto L11;
        return r9.cast(r10);
    L8:
        e = move-exception;
        Log.w("AM", String.format("Unexpected object type. Expected, Received: %s, %s", new Object[]{r9.getCanonicalName(), r10.getClass().getCanonicalName()}), e);
        throw e;
    L11:
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void c(Bundle r8) {
        AtomicReference r9 = this.f3148a;
        monitor-enter(r9);
        this.f3148a.set(r8);     // Catch: Throwable -> L10
        this.f3149b = true;     // Catch: Throwable -> L10
        this.f3148a.notify();     // Catch: Throwable -> L8
        monitor-exit(r9);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    L10:
        th = move-exception;
        this.f3148a.notify();     // Catch: Throwable -> L8
        throw th;     // Catch: Throwable -> L8
    }

    @Override // com.google.android.gms.internal.measurement.h0
    public final boolean t(int r8, Parcel r9, Parcel r10) {
        if (r8 != 1) goto L5;
        Bundle r11 = (Bundle) g0.a(r9, Bundle.CREATOR);
        g0.d(r9);
        c(r11);
        r10.writeNoException();
        return true;
    L5:
        return false;
    }

    public final Bundle u(long r8) {
        AtomicReference r9 = this.f3148a;
        monitor-enter(r9);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.f3149b == false) goto L18;
    L13:
        Bundle r10 = (Bundle) this.f3148a.get();     // Catch: Throwable -> L8
        monitor-exit(r9);     // Catch: Throwable -> L8
        return r10;
    L18:
        this.f3148a.wait(r8);     // Catch: Throwable -> L8 InterruptedException -> L10
    L11:
        return null;
    }
}
