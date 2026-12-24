/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.os.Parcel
 *  android.os.Parcelable$Creator
 *  android.util.Log
 *  com.google.android.gms.internal.measurement.g0
 *  com.google.android.gms.internal.measurement.h0
 *  com.google.android.gms.internal.measurement.w0
 */
package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.internal.measurement.g0;
import com.google.android.gms.internal.measurement.h0;
import com.google.android.gms.internal.measurement.w0;
import java.util.concurrent.atomic.AtomicReference;

public final class t0
extends h0
implements w0 {
    public final AtomicReference a = new AtomicReference();
    public boolean b;

    public t0() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    public static Object v(Bundle object, Class clazz) {
        if (object != null && (object = object.get("r")) != null) {
            try {
                Object t = clazz.cast(object);
                return t;
            }
            catch (ClassCastException classCastException) {
                Log.w((String)"AM", (String)String.format("Unexpected object type. Expected, Received: %s, %s", clazz.getCanonicalName(), object.getClass().getCanonicalName()), (Throwable)classCastException);
                throw classCastException;
            }
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c(Bundle bundle) {
        AtomicReference atomicReference = this.a;
        synchronized (atomicReference) {
            try {
                this.a.set(bundle);
                this.b = true;
            }
            catch (Throwable throwable) {
                this.a.notify();
                throw throwable;
            }
            try {
                this.a.notify();
                return;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public final boolean t(int n, Parcel parcel, Parcel parcel2) {
        boolean bl = true;
        if (n == 1) {
            Bundle bundle = (Bundle)g0.a((Parcel)parcel, (Parcelable.Creator)Bundle.CREATOR);
            g0.d((Parcel)parcel);
            this.c(bundle);
            parcel2.writeNoException();
        } else {
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Bundle u(long l) {
        AtomicReference atomicReference = this.a;
        synchronized (atomicReference) {
            try {
                boolean bl = this.b;
                if (bl) return (Bundle)this.a.get();
                try {
                    this.a.wait(l);
                    return (Bundle)this.a.get();
                }
                catch (InterruptedException interruptedException) {
                    return null;
                }
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }
}
