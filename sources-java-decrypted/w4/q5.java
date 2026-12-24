package w4;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class q5 extends com.google.android.gms.internal.measurement.h0 implements i4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y7 f10110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f10111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10112c;

    public q5(y7 y7Var) {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
        q4.a.v(y7Var);
        this.f10110a = y7Var;
        this.f10112c = null;
    }

    @Override // w4.i4
    public final List b(Bundle bundle, u7 u7Var) {
        y(u7Var);
        String str = u7Var.f10216s;
        q4.a.v(str);
        y7 y7Var = this.f10110a;
        try {
            return (List) y7Var.f().t(new v5(this, u7Var, bundle, 1)).get();
        } catch (InterruptedException | ExecutionException e9) {
            p4 p4VarE = y7Var.e();
            p4VarE.f10082f.b(p4.u(str), e9, "Failed to get trigger URIs. appId");
            return Collections.emptyList();
        }
    }

    @Override // w4.i4
    public final String d(u7 u7Var) {
        y(u7Var);
        y7 y7Var = this.f10110a;
        try {
            return (String) y7Var.f().t(new u5(y7Var, 2, u7Var)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e9) {
            p4 p4VarE = y7Var.e();
            p4VarE.f10082f.b(p4.u(u7Var.f10216s), e9, "Failed to get app instance id. appId");
            return null;
        }
    }

    @Override // w4.i4
    public final void e(e eVar, u7 u7Var) {
        q4.a.v(eVar);
        q4.a.v(eVar.f9773u);
        y(u7Var);
        e eVar2 = new e(eVar);
        eVar2.f9771s = u7Var.f10216s;
        u(new o2.a((Object) this, (Object) eVar2, (Object) u7Var, 7));
    }

    @Override // w4.i4
    public final List f(String str, String str2, u7 u7Var) {
        y(u7Var);
        String str3 = u7Var.f10216s;
        q4.a.v(str3);
        y7 y7Var = this.f10110a;
        try {
            return (List) y7Var.f().t(new t5(this, str3, str, str2, 1)).get();
        } catch (InterruptedException | ExecutionException e9) {
            y7Var.e().f10082f.c(e9, "Failed to get conditional user properties");
            return Collections.emptyList();
        }
    }

    @Override // w4.i4
    public final void g(u7 u7Var) throws Throwable {
        q4.a.r(u7Var.f10216s);
        q4.a.v(u7Var.N);
        r5 r5Var = new r5(this, u7Var, 3);
        y7 y7Var = this.f10110a;
        if (y7Var.f().z()) {
            r5Var.run();
        } else {
            y7Var.f().y(r5Var);
        }
    }

    @Override // w4.i4
    public final byte[] i(w wVar, String str) {
        q4.a.r(str);
        q4.a.v(wVar);
        v(str, true);
        y7 y7Var = this.f10110a;
        p4 p4VarE = y7Var.e();
        o5 o5Var = y7Var.f10392l;
        m4 m4Var = o5Var.f10053m;
        String str2 = wVar.f10253s;
        p4VarE.f10089m.c(m4Var.b(str2), "Log and bundle. event");
        ((p4.b) y7Var.g()).getClass();
        long jNanoTime = System.nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) y7Var.f().w(new v5(this, wVar, str, 0)).get();
            if (bArr == null) {
                y7Var.e().f10082f.c(p4.u(str), "Log and bundle returned null. appId");
                bArr = new byte[0];
            }
            ((p4.b) y7Var.g()).getClass();
            y7Var.e().f10089m.e("Log and bundle processed. event, size, time_ms", o5Var.f10053m.b(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException e9) {
            e = e9;
            p4 p4VarE2 = y7Var.e();
            p4VarE2.f10082f.e("Failed to log and bundle. appId, event, error", p4.u(str), o5Var.f10053m.b(str2), e);
            return null;
        } catch (ExecutionException e10) {
            e = e10;
            p4 p4VarE3 = y7Var.e();
            p4VarE3.f10082f.e("Failed to log and bundle. appId, event, error", p4.u(str), o5Var.f10053m.b(str2), e);
            return null;
        }
    }

    @Override // w4.i4
    public final k j(u7 u7Var) {
        y(u7Var);
        String str = u7Var.f10216s;
        q4.a.r(str);
        y7 y7Var = this.f10110a;
        try {
            return (k) y7Var.f().w(new u5(this, 0, u7Var)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e9) {
            p4 p4VarE = y7Var.e();
            p4VarE.f10082f.b(p4.u(str), e9, "Failed to get consent. appId");
            return new k(null);
        }
    }

    @Override // w4.i4
    public final void k(u7 u7Var) {
        y(u7Var);
        u(new r5(this, u7Var, 0));
    }

    @Override // w4.i4
    public final void l(long j5, String str, String str2, String str3) {
        u(new s5(this, str2, str3, str, j5, 0));
    }

    @Override // w4.i4
    public final List m(String str, String str2, boolean z, u7 u7Var) {
        y(u7Var);
        String str3 = u7Var.f10216s;
        q4.a.v(str3);
        y7 y7Var = this.f10110a;
        try {
            List<e8> list = (List) y7Var.f().t(new t5(this, str3, str, str2, 0)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (e8 e8Var : list) {
                if (z || !g8.u0(e8Var.f9816c)) {
                    arrayList.add(new d8(e8Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e9) {
            e = e9;
            p4 p4VarE = y7Var.e();
            p4VarE.f10082f.b(p4.u(str3), e, "Failed to query user properties. appId");
            return Collections.emptyList();
        } catch (ExecutionException e10) {
            e = e10;
            p4 p4VarE2 = y7Var.e();
            p4VarE2.f10082f.b(p4.u(str3), e, "Failed to query user properties. appId");
            return Collections.emptyList();
        }
    }

    @Override // w4.i4
    public final void n(d8 d8Var, u7 u7Var) {
        q4.a.v(d8Var);
        y(u7Var);
        u(new o2.a((Object) this, (Object) d8Var, (Object) u7Var, 10));
    }

    @Override // w4.i4
    public final List o(String str, String str2, String str3, boolean z) {
        v(str, true);
        y7 y7Var = this.f10110a;
        try {
            List<e8> list = (List) y7Var.f().t(new t5(this, str, str2, str3, 2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (e8 e8Var : list) {
                if (z || !g8.u0(e8Var.f9816c)) {
                    arrayList.add(new d8(e8Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e9) {
            e = e9;
            p4 p4VarE = y7Var.e();
            p4VarE.f10082f.b(p4.u(str), e, "Failed to get user properties as. appId");
            return Collections.emptyList();
        } catch (ExecutionException e10) {
            e = e10;
            p4 p4VarE2 = y7Var.e();
            p4VarE2.f10082f.b(p4.u(str), e, "Failed to get user properties as. appId");
            return Collections.emptyList();
        }
    }

    @Override // w4.i4
    public final List p(String str, String str2, String str3) {
        v(str, true);
        y7 y7Var = this.f10110a;
        try {
            return (List) y7Var.f().t(new t5(this, str, str2, str3, 3)).get();
        } catch (InterruptedException | ExecutionException e9) {
            y7Var.e().f10082f.c(e9, "Failed to get conditional user properties as");
            return Collections.emptyList();
        }
    }

    @Override // w4.i4
    public final void q(w wVar, u7 u7Var) {
        q4.a.v(wVar);
        y(u7Var);
        u(new o2.a((Object) this, (Object) wVar, (Object) u7Var, 9));
    }

    @Override // w4.i4
    public final void r(u7 u7Var) {
        q4.a.r(u7Var.f10216s);
        v(u7Var.f10216s, false);
        u(new r5(this, u7Var, 2));
    }

    @Override // w4.i4
    public final void s(u7 u7Var) {
        y(u7Var);
        u(new r5(this, u7Var, 1));
    }

    @Override // com.google.android.gms.internal.measurement.h0
    public final boolean t(int i9, Parcel parcel, Parcel parcel2) throws Throwable {
        boolean z;
        ArrayList arrayList;
        List listM;
        int i10 = 1;
        switch (i9) {
            case 1:
                w wVar = (w) com.google.android.gms.internal.measurement.g0.a(parcel, w.CREATOR);
                u7 u7Var = (u7) com.google.android.gms.internal.measurement.g0.a(parcel, u7.CREATOR);
                com.google.android.gms.internal.measurement.g0.d(parcel);
                q(wVar, u7Var);
                parcel2.writeNoException();
                return true;
            case 2:
                d8 d8Var = (d8) com.google.android.gms.internal.measurement.g0.a(parcel, d8.CREATOR);
                u7 u7Var2 = (u7) com.google.android.gms.internal.measurement.g0.a(parcel, u7.CREATOR);
                com.google.android.gms.internal.measurement.g0.d(parcel);
                n(d8Var, u7Var2);
                parcel2.writeNoException();
                return true;
            case 3:
            case NezukoMenu.$stable /* 8 */:
            case 22:
            case 23:
            default:
                return false;
            case 4:
                u7 u7Var3 = (u7) com.google.android.gms.internal.measurement.g0.a(parcel, u7.CREATOR);
                com.google.android.gms.internal.measurement.g0.d(parcel);
                k(u7Var3);
                parcel2.writeNoException();
                return true;
            case 5:
                w wVar2 = (w) com.google.android.gms.internal.measurement.g0.a(parcel, w.CREATOR);
                String string = parcel.readString();
                String string2 = parcel.readString();
                com.google.android.gms.internal.measurement.g0.d(parcel);
                x(wVar2, string, string2);
                parcel2.writeNoException();
                return true;
            case 6:
                u7 u7Var4 = (u7) com.google.android.gms.internal.measurement.g0.a(parcel, u7.CREATOR);
                com.google.android.gms.internal.measurement.g0.d(parcel);
                s(u7Var4);
                parcel2.writeNoException();
                return true;
            case 7:
                u7 u7Var5 = (u7) com.google.android.gms.internal.measurement.g0.a(parcel, u7.CREATOR);
                z = parcel.readInt() != 0;
                com.google.android.gms.internal.measurement.g0.d(parcel);
                y(u7Var5);
                String str = u7Var5.f10216s;
                q4.a.v(str);
                y7 y7Var = this.f10110a;
                try {
                    List<e8> list = (List) y7Var.f().t(new u5(this, i10, str)).get();
                    arrayList = new ArrayList(list.size());
                    for (e8 e8Var : list) {
                        if (z || !g8.u0(e8Var.f9816c)) {
                            arrayList.add(new d8(e8Var));
                        }
                        break;
                    }
                } catch (InterruptedException e9) {
                    e = e9;
                    y7Var.e().f10082f.b(p4.u(str), e, "Failed to get user properties. appId");
                    arrayList = null;
                } catch (ExecutionException e10) {
                    e = e10;
                    y7Var.e().f10082f.b(p4.u(str), e, "Failed to get user properties. appId");
                    arrayList = null;
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 9:
                w wVar3 = (w) com.google.android.gms.internal.measurement.g0.a(parcel, w.CREATOR);
                String string3 = parcel.readString();
                com.google.android.gms.internal.measurement.g0.d(parcel);
                byte[] bArrI = i(wVar3, string3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrI);
                return true;
            case 10:
                long j5 = parcel.readLong();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                com.google.android.gms.internal.measurement.g0.d(parcel);
                l(j5, string4, string5, string6);
                parcel2.writeNoException();
                return true;
            case 11:
                u7 u7Var6 = (u7) com.google.android.gms.internal.measurement.g0.a(parcel, u7.CREATOR);
                com.google.android.gms.internal.measurement.g0.d(parcel);
                String strD = d(u7Var6);
                parcel2.writeNoException();
                parcel2.writeString(strD);
                return true;
            case 12:
                e eVar = (e) com.google.android.gms.internal.measurement.g0.a(parcel, e.CREATOR);
                u7 u7Var7 = (u7) com.google.android.gms.internal.measurement.g0.a(parcel, u7.CREATOR);
                com.google.android.gms.internal.measurement.g0.d(parcel);
                e(eVar, u7Var7);
                parcel2.writeNoException();
                return true;
            case 13:
                e eVar2 = (e) com.google.android.gms.internal.measurement.g0.a(parcel, e.CREATOR);
                com.google.android.gms.internal.measurement.g0.d(parcel);
                w(eVar2);
                parcel2.writeNoException();
                return true;
            case 14:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                ClassLoader classLoader = com.google.android.gms.internal.measurement.g0.f2892a;
                z = parcel.readInt() != 0;
                u7 u7Var8 = (u7) com.google.android.gms.internal.measurement.g0.a(parcel, u7.CREATOR);
                com.google.android.gms.internal.measurement.g0.d(parcel);
                listM = m(string7, string8, z, u7Var8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listM);
                return true;
            case 15:
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                ClassLoader classLoader2 = com.google.android.gms.internal.measurement.g0.f2892a;
                z = parcel.readInt() != 0;
                com.google.android.gms.internal.measurement.g0.d(parcel);
                listM = o(string9, string10, string11, z);
                parcel2.writeNoException();
                parcel2.writeTypedList(listM);
                return true;
            case 16:
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                u7 u7Var9 = (u7) com.google.android.gms.internal.measurement.g0.a(parcel, u7.CREATOR);
                com.google.android.gms.internal.measurement.g0.d(parcel);
                listM = f(string12, string13, u7Var9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listM);
                return true;
            case 17:
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                com.google.android.gms.internal.measurement.g0.d(parcel);
                listM = p(string14, string15, string16);
                parcel2.writeNoException();
                parcel2.writeTypedList(listM);
                return true;
            case 18:
                u7 u7Var10 = (u7) com.google.android.gms.internal.measurement.g0.a(parcel, u7.CREATOR);
                com.google.android.gms.internal.measurement.g0.d(parcel);
                r(u7Var10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) com.google.android.gms.internal.measurement.g0.a(parcel, Bundle.CREATOR);
                u7 u7Var11 = (u7) com.google.android.gms.internal.measurement.g0.a(parcel, u7.CREATOR);
                com.google.android.gms.internal.measurement.g0.d(parcel);
                mo58b(bundle, u7Var11);
                parcel2.writeNoException();
                return true;
            case 20:
                u7 u7Var12 = (u7) com.google.android.gms.internal.measurement.g0.a(parcel, u7.CREATOR);
                com.google.android.gms.internal.measurement.g0.d(parcel);
                g(u7Var12);
                parcel2.writeNoException();
                return true;
            case 21:
                u7 u7Var13 = (u7) com.google.android.gms.internal.measurement.g0.a(parcel, u7.CREATOR);
                com.google.android.gms.internal.measurement.g0.d(parcel);
                k kVarJ = j(u7Var13);
                parcel2.writeNoException();
                if (kVarJ == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                kVarJ.writeToParcel(parcel2, 1);
                return true;
            case 24:
                u7 u7Var14 = (u7) com.google.android.gms.internal.measurement.g0.a(parcel, u7.CREATOR);
                Bundle bundle2 = (Bundle) com.google.android.gms.internal.measurement.g0.a(parcel, Bundle.CREATOR);
                com.google.android.gms.internal.measurement.g0.d(parcel);
                List listB = b(bundle2, u7Var14);
                parcel2.writeNoException();
                parcel2.writeTypedList(listB);
                return true;
        }
    }

    public final void u(Runnable runnable) {
        y7 y7Var = this.f10110a;
        if (y7Var.f().z()) {
            runnable.run();
        } else {
            y7Var.f().x(runnable);
        }
    }

    public final void v(String str, boolean z) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        y7 y7Var = this.f10110a;
        if (zIsEmpty) {
            y7Var.e().f10082f.d("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                if (this.f10111b == null) {
                    this.f10111b = Boolean.valueOf("com.google.android.gms".equals(this.f10112c) || s4.h.P(y7Var.f10392l.f10041a, Binder.getCallingUid()) || k4.g.a(y7Var.f10392l.f10041a).b(Binder.getCallingUid()));
                }
                if (this.f10111b.booleanValue()) {
                    return;
                }
            } catch (SecurityException e9) {
                y7Var.e().f10082f.c(p4.u(str), "Measurement Service called with invalid calling package. appId");
                throw e9;
            }
        }
        if (this.f10112c == null) {
            Context context = y7Var.f10392l.f10041a;
            int callingUid = Binder.getCallingUid();
            boolean z8 = k4.f.f6084a;
            if (s4.h.q0(callingUid, context, str)) {
                this.f10112c = str;
            }
        }
        if (str.equals(this.f10112c)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    public final void w(e eVar) {
        q4.a.v(eVar);
        q4.a.v(eVar.f9773u);
        q4.a.r(eVar.f9771s);
        v(eVar.f9771s, true);
        u(new j.j(this, 13, new e(eVar)));
    }

    public final void x(w wVar, String str, String str2) {
        q4.a.v(wVar);
        q4.a.r(str);
        v(str, true);
        u(new o2.a(this, wVar, str, 8));
    }

    public final void y(u7 u7Var) {
        q4.a.v(u7Var);
        String str = u7Var.f10216s;
        q4.a.r(str);
        v(str, false);
        this.f10110a.V().X(u7Var.f10217t, u7Var.I);
    }

    public final void z(w wVar, u7 u7Var) {
        y7 y7Var = this.f10110a;
        y7Var.W();
        y7Var.v(wVar, u7Var);
    }

    @Override // w4.i4
    /* JADX INFO: renamed from: b */
    public final void mo58b(Bundle bundle, u7 u7Var) {
        y(u7Var);
        String str = u7Var.f10216s;
        q4.a.v(str);
        u(new o2.a((Object) this, (Object) str, (Parcelable) bundle, 6));
    }
}
