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

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0003, code lost:
    
        r3 = r3.get("r");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object v(Bundle bundle, Class cls) {
        Object obj;
        if (bundle == null || obj == null) {
            return null;
        }
        try {
            return cls.cast(obj);
        } catch (ClassCastException e9) {
            Log.w("AM", String.format("Unexpected object type. Expected, Received: %s, %s", cls.getCanonicalName(), obj.getClass().getCanonicalName()), e9);
            throw e9;
        }
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void c(Bundle bundle) {
        synchronized (this.f3148a) {
            try {
                try {
                    this.f3148a.set(bundle);
                    this.f3149b = true;
                    this.f3148a.notify();
                } catch (Throwable th) {
                    this.f3148a.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.h0
    public final boolean t(int i9, Parcel parcel, Parcel parcel2) {
        if (i9 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) g0.a(parcel, Bundle.CREATOR);
        g0.d(parcel);
        c(bundle);
        parcel2.writeNoException();
        return true;
    }

    public final Bundle u(long j5) {
        Bundle bundle;
        synchronized (this.f3148a) {
            if (!this.f3149b) {
                try {
                    this.f3148a.wait(j5);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.f3148a.get();
        }
        return bundle;
    }
}
