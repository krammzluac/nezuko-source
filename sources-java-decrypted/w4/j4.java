package w4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j4 extends u4.a implements i4 {
    public j4(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService", 1);
    }

    @Override // w4.i4
    public final List b(Bundle bundle, u7 u7Var) {
        Parcel parcelT = t();
        com.google.android.gms.internal.measurement.g0.c(parcelT, u7Var);
        com.google.android.gms.internal.measurement.g0.c(parcelT, bundle);
        Parcel parcelW = w(parcelT, 24);
        ArrayList arrayListCreateTypedArrayList = parcelW.createTypedArrayList(q7.CREATOR);
        parcelW.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // w4.i4
    public final String d(u7 u7Var) {
        Parcel parcelT = t();
        com.google.android.gms.internal.measurement.g0.c(parcelT, u7Var);
        Parcel parcelW = w(parcelT, 11);
        String string = parcelW.readString();
        parcelW.recycle();
        return string;
    }

    @Override // w4.i4
    public final void e(e eVar, u7 u7Var) {
        Parcel parcelT = t();
        com.google.android.gms.internal.measurement.g0.c(parcelT, eVar);
        com.google.android.gms.internal.measurement.g0.c(parcelT, u7Var);
        x(parcelT, 12);
    }

    @Override // w4.i4
    public final List f(String str, String str2, u7 u7Var) {
        Parcel parcelT = t();
        parcelT.writeString(str);
        parcelT.writeString(str2);
        com.google.android.gms.internal.measurement.g0.c(parcelT, u7Var);
        Parcel parcelW = w(parcelT, 16);
        ArrayList arrayListCreateTypedArrayList = parcelW.createTypedArrayList(e.CREATOR);
        parcelW.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // w4.i4
    public final void g(u7 u7Var) {
        Parcel parcelT = t();
        com.google.android.gms.internal.measurement.g0.c(parcelT, u7Var);
        x(parcelT, 20);
    }

    @Override // w4.i4
    public final byte[] i(w wVar, String str) {
        Parcel parcelT = t();
        com.google.android.gms.internal.measurement.g0.c(parcelT, wVar);
        parcelT.writeString(str);
        Parcel parcelW = w(parcelT, 9);
        byte[] bArrCreateByteArray = parcelW.createByteArray();
        parcelW.recycle();
        return bArrCreateByteArray;
    }

    @Override // w4.i4
    public final k j(u7 u7Var) {
        Parcel parcelT = t();
        com.google.android.gms.internal.measurement.g0.c(parcelT, u7Var);
        Parcel parcelW = w(parcelT, 21);
        k kVar = (k) com.google.android.gms.internal.measurement.g0.a(parcelW, k.CREATOR);
        parcelW.recycle();
        return kVar;
    }

    @Override // w4.i4
    public final void k(u7 u7Var) {
        Parcel parcelT = t();
        com.google.android.gms.internal.measurement.g0.c(parcelT, u7Var);
        x(parcelT, 4);
    }

    @Override // w4.i4
    public final void l(long j5, String str, String str2, String str3) {
        Parcel parcelT = t();
        parcelT.writeLong(j5);
        parcelT.writeString(str);
        parcelT.writeString(str2);
        parcelT.writeString(str3);
        x(parcelT, 10);
    }

    @Override // w4.i4
    public final List m(String str, String str2, boolean z, u7 u7Var) {
        Parcel parcelT = t();
        parcelT.writeString(str);
        parcelT.writeString(str2);
        ClassLoader classLoader = com.google.android.gms.internal.measurement.g0.f2892a;
        parcelT.writeInt(z ? 1 : 0);
        com.google.android.gms.internal.measurement.g0.c(parcelT, u7Var);
        Parcel parcelW = w(parcelT, 14);
        ArrayList arrayListCreateTypedArrayList = parcelW.createTypedArrayList(d8.CREATOR);
        parcelW.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // w4.i4
    public final void n(d8 d8Var, u7 u7Var) {
        Parcel parcelT = t();
        com.google.android.gms.internal.measurement.g0.c(parcelT, d8Var);
        com.google.android.gms.internal.measurement.g0.c(parcelT, u7Var);
        x(parcelT, 2);
    }

    @Override // w4.i4
    public final List o(String str, String str2, String str3, boolean z) {
        Parcel parcelT = t();
        parcelT.writeString(str);
        parcelT.writeString(str2);
        parcelT.writeString(str3);
        ClassLoader classLoader = com.google.android.gms.internal.measurement.g0.f2892a;
        parcelT.writeInt(z ? 1 : 0);
        Parcel parcelW = w(parcelT, 15);
        ArrayList arrayListCreateTypedArrayList = parcelW.createTypedArrayList(d8.CREATOR);
        parcelW.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // w4.i4
    public final List p(String str, String str2, String str3) {
        Parcel parcelT = t();
        parcelT.writeString(str);
        parcelT.writeString(str2);
        parcelT.writeString(str3);
        Parcel parcelW = w(parcelT, 17);
        ArrayList arrayListCreateTypedArrayList = parcelW.createTypedArrayList(e.CREATOR);
        parcelW.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // w4.i4
    public final void q(w wVar, u7 u7Var) {
        Parcel parcelT = t();
        com.google.android.gms.internal.measurement.g0.c(parcelT, wVar);
        com.google.android.gms.internal.measurement.g0.c(parcelT, u7Var);
        x(parcelT, 1);
    }

    @Override // w4.i4
    public final void r(u7 u7Var) {
        Parcel parcelT = t();
        com.google.android.gms.internal.measurement.g0.c(parcelT, u7Var);
        x(parcelT, 18);
    }

    @Override // w4.i4
    public final void s(u7 u7Var) {
        Parcel parcelT = t();
        com.google.android.gms.internal.measurement.g0.c(parcelT, u7Var);
        x(parcelT, 6);
    }

    @Override // w4.i4
    /* JADX INFO: renamed from: b */
    public final void mo58b(Bundle bundle, u7 u7Var) {
        Parcel parcelT = t();
        com.google.android.gms.internal.measurement.g0.c(parcelT, bundle);
        com.google.android.gms.internal.measurement.g0.c(parcelT, u7Var);
        x(parcelT, 19);
    }
}
