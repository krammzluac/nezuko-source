package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends u4.a implements s0 {
    @Override // com.google.android.gms.internal.measurement.s0
    public final void beginAdUnitExposure(String str, long j5) {
        Parcel parcelT = t();
        parcelT.writeString(str);
        parcelT.writeLong(j5);
        x(parcelT, 23);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelT = t();
        parcelT.writeString(str);
        parcelT.writeString(str2);
        g0.c(parcelT, bundle);
        x(parcelT, 9);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void endAdUnitExposure(String str, long j5) {
        Parcel parcelT = t();
        parcelT.writeString(str);
        parcelT.writeLong(j5);
        x(parcelT, 24);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void generateEventId(w0 w0Var) {
        Parcel parcelT = t();
        g0.b(parcelT, w0Var);
        x(parcelT, 22);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void getCachedAppInstanceId(w0 w0Var) {
        Parcel parcelT = t();
        g0.b(parcelT, w0Var);
        x(parcelT, 19);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void getConditionalUserProperties(String str, String str2, w0 w0Var) {
        Parcel parcelT = t();
        parcelT.writeString(str);
        parcelT.writeString(str2);
        g0.b(parcelT, w0Var);
        x(parcelT, 10);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void getCurrentScreenClass(w0 w0Var) {
        Parcel parcelT = t();
        g0.b(parcelT, w0Var);
        x(parcelT, 17);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void getCurrentScreenName(w0 w0Var) {
        Parcel parcelT = t();
        g0.b(parcelT, w0Var);
        x(parcelT, 16);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void getGmpAppId(w0 w0Var) {
        Parcel parcelT = t();
        g0.b(parcelT, w0Var);
        x(parcelT, 21);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void getMaxUserProperties(String str, w0 w0Var) {
        Parcel parcelT = t();
        parcelT.writeString(str);
        g0.b(parcelT, w0Var);
        x(parcelT, 6);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void getUserProperties(String str, String str2, boolean z, w0 w0Var) {
        Parcel parcelT = t();
        parcelT.writeString(str);
        parcelT.writeString(str2);
        ClassLoader classLoader = g0.f2892a;
        parcelT.writeInt(z ? 1 : 0);
        g0.b(parcelT, w0Var);
        x(parcelT, 5);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void initialize(r4.a aVar, d1 d1Var, long j5) {
        Parcel parcelT = t();
        g0.b(parcelT, aVar);
        g0.c(parcelT, d1Var);
        parcelT.writeLong(j5);
        x(parcelT, 1);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z8, long j5) {
        Parcel parcelT = t();
        parcelT.writeString(str);
        parcelT.writeString(str2);
        g0.c(parcelT, bundle);
        parcelT.writeInt(z ? 1 : 0);
        parcelT.writeInt(z8 ? 1 : 0);
        parcelT.writeLong(j5);
        x(parcelT, 2);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void logHealthData(int i9, String str, r4.a aVar, r4.a aVar2, r4.a aVar3) {
        Parcel parcelT = t();
        parcelT.writeInt(i9);
        parcelT.writeString(str);
        g0.b(parcelT, aVar);
        g0.b(parcelT, aVar2);
        g0.b(parcelT, aVar3);
        x(parcelT, 33);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void onActivityCreated(r4.a aVar, Bundle bundle, long j5) {
        Parcel parcelT = t();
        g0.b(parcelT, aVar);
        g0.c(parcelT, bundle);
        parcelT.writeLong(j5);
        x(parcelT, 27);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void onActivityDestroyed(r4.a aVar, long j5) {
        Parcel parcelT = t();
        g0.b(parcelT, aVar);
        parcelT.writeLong(j5);
        x(parcelT, 28);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void onActivityPaused(r4.a aVar, long j5) {
        Parcel parcelT = t();
        g0.b(parcelT, aVar);
        parcelT.writeLong(j5);
        x(parcelT, 29);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void onActivityResumed(r4.a aVar, long j5) {
        Parcel parcelT = t();
        g0.b(parcelT, aVar);
        parcelT.writeLong(j5);
        x(parcelT, 30);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void onActivitySaveInstanceState(r4.a aVar, w0 w0Var, long j5) {
        Parcel parcelT = t();
        g0.b(parcelT, aVar);
        g0.b(parcelT, w0Var);
        parcelT.writeLong(j5);
        x(parcelT, 31);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void onActivityStarted(r4.a aVar, long j5) {
        Parcel parcelT = t();
        g0.b(parcelT, aVar);
        parcelT.writeLong(j5);
        x(parcelT, 25);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void onActivityStopped(r4.a aVar, long j5) {
        Parcel parcelT = t();
        g0.b(parcelT, aVar);
        parcelT.writeLong(j5);
        x(parcelT, 26);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void setConditionalUserProperty(Bundle bundle, long j5) {
        Parcel parcelT = t();
        g0.c(parcelT, bundle);
        parcelT.writeLong(j5);
        x(parcelT, 8);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void setCurrentScreen(r4.a aVar, String str, String str2, long j5) {
        Parcel parcelT = t();
        g0.b(parcelT, aVar);
        parcelT.writeString(str);
        parcelT.writeString(str2);
        parcelT.writeLong(j5);
        x(parcelT, 15);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public final void setDataCollectionEnabled(boolean z) {
        Parcel parcelT = t();
        ClassLoader classLoader = g0.f2892a;
        parcelT.writeInt(z ? 1 : 0);
        x(parcelT, 39);
    }
}
