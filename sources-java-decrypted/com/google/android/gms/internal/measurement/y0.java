package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends u4.a implements w0 {
    public y0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver", 1);
    }

    @Override // com.google.android.gms.internal.measurement.w0
    public final void c(Bundle bundle) {
        Parcel parcelT = t();
        g0.c(parcelT, bundle);
        x(parcelT, 1);
    }
}
