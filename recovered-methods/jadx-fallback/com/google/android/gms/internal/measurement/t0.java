package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends com.google.android.gms.internal.measurement.h0 implements com.google.android.gms.internal.measurement.w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference f3148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3149b;

    public t0() {
            r1 = this;
            java.lang.String r0 = "com.google.android.gms.measurement.api.internal.IBundleReceiver"
            r1.<init>(r0)
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r1.f3148a = r0
            return
    }

    public static java.lang.Object v(android.os.Bundle r3, java.lang.Class r4) {
            r0 = 0
            if (r3 == 0) goto L32
            java.lang.String r1 = "r"
            java.lang.Object r3 = r3.get(r1)
            if (r3 == 0) goto L32
            java.lang.Object r3 = r4.cast(r3)     // Catch: java.lang.ClassCastException -> L10
            return r3
        L10:
            r0 = move-exception
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            r1 = 2
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            r1[r2] = r4
            r4 = 1
            r1[r4] = r3
            java.lang.String r3 = "Unexpected object type. Expected, Received: %s, %s"
            java.lang.String r3 = java.lang.String.format(r3, r1)
            java.lang.String r4 = "AM"
            android.util.Log.w(r4, r3, r0)
            throw r0
        L32:
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void c(android.os.Bundle r3) {
            r2 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r2.f3148a
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicReference r1 = r2.f3148a     // Catch: java.lang.Throwable -> L14
            r1.set(r3)     // Catch: java.lang.Throwable -> L14
            r3 = 1
            r2.f3149b = r3     // Catch: java.lang.Throwable -> L14
            java.util.concurrent.atomic.AtomicReference r3 = r2.f3148a     // Catch: java.lang.Throwable -> L12
            r3.notify()     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            return
        L12:
            r3 = move-exception
            goto L1b
        L14:
            r3 = move-exception
            java.util.concurrent.atomic.AtomicReference r1 = r2.f3148a     // Catch: java.lang.Throwable -> L12
            r1.notify()     // Catch: java.lang.Throwable -> L12
            throw r3     // Catch: java.lang.Throwable -> L12
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r3
    }

    @Override // com.google.android.gms.internal.measurement.h0
    public final boolean t(int r2, android.os.Parcel r3, android.os.Parcel r4) {
            r1 = this;
            r0 = 1
            if (r2 != r0) goto L15
            android.os.Parcelable$Creator r2 = android.os.Bundle.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.measurement.g0.a(r3, r2)
            android.os.Bundle r2 = (android.os.Bundle) r2
            com.google.android.gms.internal.measurement.g0.d(r3)
            r1.c(r2)
            r4.writeNoException()
            goto L16
        L15:
            r0 = 0
        L16:
            return r0
    }

    public final android.os.Bundle u(long r3) {
            r2 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r2.f3148a
            monitor-enter(r0)
            boolean r1 = r2.f3149b     // Catch: java.lang.Throwable -> Ld
            if (r1 != 0) goto L12
            java.util.concurrent.atomic.AtomicReference r1 = r2.f3148a     // Catch: java.lang.Throwable -> Ld java.lang.InterruptedException -> Lf
            r1.wait(r3)     // Catch: java.lang.Throwable -> Ld java.lang.InterruptedException -> Lf
            goto L12
        Ld:
            r3 = move-exception
            goto L1c
        Lf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            r3 = 0
            return r3
        L12:
            java.util.concurrent.atomic.AtomicReference r3 = r2.f3148a     // Catch: java.lang.Throwable -> Ld
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> Ld
            android.os.Bundle r3 = (android.os.Bundle) r3     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            return r3
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            throw r3
    }
}
