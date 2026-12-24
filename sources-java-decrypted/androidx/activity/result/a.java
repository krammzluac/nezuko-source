package androidx.activity.result;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.g0;
import androidx.fragment.app.m0;
import androidx.fragment.app.q0;
import androidx.recyclerview.widget.n1;
import androidx.recyclerview.widget.o1;
import androidx.recyclerview.widget.z;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.common.api.Scope;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import i8.l;
import j.t0;
import java.util.ArrayList;
import k4.o;
import k4.p;
import k4.q;
import m4.u;
import v2.m;
import w4.d8;
import w4.w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f571a;

    public static void a(m4.e eVar, Parcel parcel, int i9) {
        int iQ = l.Q(parcel, 20293);
        int i10 = eVar.f6410s;
        l.U(parcel, 1, 4);
        parcel.writeInt(i10);
        l.U(parcel, 2, 4);
        parcel.writeInt(eVar.f6411t);
        l.U(parcel, 3, 4);
        parcel.writeInt(eVar.f6412u);
        l.M(parcel, 4, eVar.f6413v);
        l.K(parcel, 5, eVar.f6414w);
        l.N(parcel, 6, eVar.f6415x, i9);
        l.J(parcel, 7, eVar.f6416y);
        l.L(parcel, 8, eVar.z, i9);
        l.N(parcel, 10, eVar.A, i9);
        l.N(parcel, 11, eVar.B, i9);
        l.U(parcel, 12, 4);
        parcel.writeInt(eVar.C ? 1 : 0);
        l.U(parcel, 13, 4);
        parcel.writeInt(eVar.D);
        boolean z = eVar.E;
        l.U(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        l.M(parcel, 15, eVar.F);
        l.T(parcel, iQ);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        String strT = null;
        String strT2 = null;
        String strT3 = null;
        String strT4 = null;
        PendingIntent pendingIntent = null;
        Bundle bundleR = null;
        int iZ = 0;
        boolean zX = false;
        boolean zX2 = false;
        int iZ2 = 0;
        int iZ3 = 0;
        switch (this.f571a) {
            case 0:
                return new b(parcel);
            case 1:
                v4.d.m(parcel, "inParcel");
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                v4.d.j(parcelable);
                return new k((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 2:
                t0 t0Var = new t0(parcel);
                t0Var.f5499s = parcel.readByte() != 0;
                return t0Var;
            case 3:
                m mVar = new m(parcel);
                mVar.f9148s = parcel.readInt();
                return mVar;
            case 4:
                return new androidx.fragment.app.b(parcel);
            case 5:
                return new androidx.fragment.app.c(parcel);
            case 6:
                g0 g0Var = new g0();
                g0Var.f1357s = parcel.readString();
                g0Var.f1358t = parcel.readInt();
                return g0Var;
            case 7:
                m0 m0Var = new m0();
                m0Var.f1414w = null;
                m0Var.f1415x = new ArrayList();
                m0Var.f1416y = new ArrayList();
                m0Var.f1410s = parcel.createStringArrayList();
                m0Var.f1411t = parcel.createStringArrayList();
                m0Var.f1412u = (androidx.fragment.app.b[]) parcel.createTypedArray(androidx.fragment.app.b.CREATOR);
                m0Var.f1413v = parcel.readInt();
                m0Var.f1414w = parcel.readString();
                m0Var.f1415x = parcel.createStringArrayList();
                m0Var.f1416y = parcel.createTypedArrayList(androidx.fragment.app.c.CREATOR);
                m0Var.z = parcel.createTypedArrayList(g0.CREATOR);
                return m0Var;
            case NezukoMenu.$stable /* 8 */:
                return new q0(parcel);
            case 9:
                v4.d.m(parcel, "inParcel");
                return new k3.l(parcel);
            case 10:
                z zVar = new z();
                zVar.f1968s = parcel.readInt();
                zVar.f1969t = parcel.readInt();
                zVar.f1970u = parcel.readInt() == 1;
                return zVar;
            case 11:
                n1 n1Var = new n1();
                n1Var.f1824s = parcel.readInt();
                n1Var.f1825t = parcel.readInt();
                n1Var.f1827v = parcel.readInt() == 1;
                int i9 = parcel.readInt();
                if (i9 > 0) {
                    int[] iArr = new int[i9];
                    n1Var.f1826u = iArr;
                    parcel.readIntArray(iArr);
                }
                return n1Var;
            case 12:
                o1 o1Var = new o1();
                o1Var.f1831s = parcel.readInt();
                o1Var.f1832t = parcel.readInt();
                int i10 = parcel.readInt();
                o1Var.f1833u = i10;
                if (i10 > 0) {
                    int[] iArr2 = new int[i10];
                    o1Var.f1834v = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i11 = parcel.readInt();
                o1Var.f1835w = i11;
                if (i11 > 0) {
                    int[] iArr3 = new int[i11];
                    o1Var.f1836x = iArr3;
                    parcel.readIntArray(iArr3);
                }
                o1Var.z = parcel.readInt() == 1;
                o1Var.A = parcel.readInt() == 1;
                o1Var.B = parcel.readInt() == 1;
                o1Var.f1837y = parcel.readArrayList(n1.class.getClassLoader());
                return o1Var;
            case 13:
                return new w3.k(parcel);
            case 14:
                return new ParcelImpl(parcel);
            case 15:
                return new b4.a(parcel);
            case 16:
                return new b4.j(parcel);
            case 17:
                return new b4.k(parcel);
            case 18:
                return new b4.l(parcel);
            case 19:
                int iR0 = s4.h.r0(parcel);
                while (parcel.dataPosition() < iR0) {
                    int i12 = parcel.readInt();
                    char c9 = (char) i12;
                    if (c9 == 1) {
                        iZ = s4.h.Z(parcel, i12);
                    } else if (c9 != 2) {
                        s4.h.o0(parcel, i12);
                    } else {
                        strT = s4.h.t(parcel, i12);
                    }
                }
                s4.h.w(parcel, iR0);
                return new Scope(iZ, strT);
            case 20:
                int iR1 = s4.h.r0(parcel);
                int iZ4 = 0;
                int iZ5 = 0;
                int iZ6 = 0;
                boolean zX3 = false;
                boolean zX4 = false;
                while (parcel.dataPosition() < iR1) {
                    int i13 = parcel.readInt();
                    char c10 = (char) i13;
                    if (c10 == 1) {
                        iZ4 = s4.h.Z(parcel, i13);
                    } else if (c10 == 2) {
                        zX3 = s4.h.X(parcel, i13);
                    } else if (c10 == 3) {
                        zX4 = s4.h.X(parcel, i13);
                    } else if (c10 == 4) {
                        iZ5 = s4.h.Z(parcel, i13);
                    } else if (c10 != 5) {
                        s4.h.o0(parcel, i13);
                    } else {
                        iZ6 = s4.h.Z(parcel, i13);
                    }
                }
                s4.h.w(parcel, iR1);
                return new m4.g(iZ4, iZ5, iZ6, zX3, zX4);
            case 21:
                int iR2 = s4.h.r0(parcel);
                k4.c[] cVarArr = null;
                m4.d dVar = null;
                int iZ7 = 0;
                while (parcel.dataPosition() < iR2) {
                    int i14 = parcel.readInt();
                    char c11 = (char) i14;
                    if (c11 == 1) {
                        bundleR = s4.h.r(parcel, i14);
                    } else if (c11 == 2) {
                        cVarArr = (k4.c[]) s4.h.u(parcel, i14, k4.c.CREATOR);
                    } else if (c11 == 3) {
                        iZ7 = s4.h.Z(parcel, i14);
                    } else if (c11 != 4) {
                        s4.h.o0(parcel, i14);
                    } else {
                        dVar = (m4.d) s4.h.s(parcel, i14, m4.d.CREATOR);
                    }
                }
                s4.h.w(parcel, iR2);
                u uVar = new u();
                uVar.f6443s = bundleR;
                uVar.f6444t = cVarArr;
                uVar.f6445u = iZ7;
                uVar.f6446v = dVar;
                return uVar;
            case 22:
                int iR3 = s4.h.r0(parcel);
                m4.g gVar = null;
                int[] iArr4 = null;
                int[] iArr5 = null;
                boolean zX5 = false;
                boolean zX6 = false;
                int iZ8 = 0;
                while (parcel.dataPosition() < iR3) {
                    int i15 = parcel.readInt();
                    switch ((char) i15) {
                        case 1:
                            gVar = (m4.g) s4.h.s(parcel, i15, m4.g.CREATOR);
                            break;
                        case 2:
                            zX5 = s4.h.X(parcel, i15);
                            break;
                        case 3:
                            zX6 = s4.h.X(parcel, i15);
                            break;
                        case 4:
                            int iB0 = s4.h.b0(parcel, i15);
                            int iDataPosition = parcel.dataPosition();
                            if (iB0 != 0) {
                                int[] iArrCreateIntArray = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition + iB0);
                                iArr4 = iArrCreateIntArray;
                            } else {
                                iArr4 = null;
                            }
                            break;
                        case 5:
                            iZ8 = s4.h.Z(parcel, i15);
                            break;
                        case 6:
                            int iB1 = s4.h.b0(parcel, i15);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iB1 != 0) {
                                int[] iArrCreateIntArray2 = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition2 + iB1);
                                iArr5 = iArrCreateIntArray2;
                            } else {
                                iArr5 = null;
                            }
                            break;
                        default:
                            s4.h.o0(parcel, i15);
                            break;
                    }
                }
                s4.h.w(parcel, iR3);
                return new m4.d(gVar, zX5, zX6, iArr4, iZ8, iArr5);
            case 23:
                int iR4 = s4.h.r0(parcel);
                Scope[] scopeArr = m4.e.G;
                Bundle bundle = new Bundle();
                k4.c[] cVarArr2 = m4.e.H;
                k4.c[] cVarArr3 = cVarArr2;
                String strT5 = null;
                IBinder iBinderY = null;
                Account account = null;
                String strT6 = null;
                int iZ9 = 0;
                int iZ10 = 0;
                int iZ11 = 0;
                boolean zX7 = false;
                int iZ12 = 0;
                boolean zX8 = false;
                while (parcel.dataPosition() < iR4) {
                    int i16 = parcel.readInt();
                    switch ((char) i16) {
                        case 1:
                            iZ9 = s4.h.Z(parcel, i16);
                            break;
                        case 2:
                            iZ10 = s4.h.Z(parcel, i16);
                            break;
                        case 3:
                            iZ11 = s4.h.Z(parcel, i16);
                            break;
                        case 4:
                            strT5 = s4.h.t(parcel, i16);
                            break;
                        case 5:
                            iBinderY = s4.h.Y(parcel, i16);
                            break;
                        case 6:
                            scopeArr = (Scope[]) s4.h.u(parcel, i16, Scope.CREATOR);
                            break;
                        case 7:
                            bundle = s4.h.r(parcel, i16);
                            break;
                        case NezukoMenu.$stable /* 8 */:
                            account = (Account) s4.h.s(parcel, i16, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            s4.h.o0(parcel, i16);
                            break;
                        case '\n':
                            cVarArr2 = (k4.c[]) s4.h.u(parcel, i16, k4.c.CREATOR);
                            break;
                        case 11:
                            cVarArr3 = (k4.c[]) s4.h.u(parcel, i16, k4.c.CREATOR);
                            break;
                        case '\f':
                            zX7 = s4.h.X(parcel, i16);
                            break;
                        case '\r':
                            iZ12 = s4.h.Z(parcel, i16);
                            break;
                        case 14:
                            zX8 = s4.h.X(parcel, i16);
                            break;
                        case 15:
                            strT6 = s4.h.t(parcel, i16);
                            break;
                    }
                }
                s4.h.w(parcel, iR4);
                return new m4.e(iZ9, iZ10, iZ11, strT5, iBinderY, scopeArr, bundle, account, cVarArr2, cVarArr3, zX7, iZ12, zX8, strT6);
            case 24:
                int iR5 = s4.h.r0(parcel);
                String strT7 = null;
                int iZ13 = 0;
                while (parcel.dataPosition() < iR5) {
                    int i17 = parcel.readInt();
                    char c12 = (char) i17;
                    if (c12 == 1) {
                        iZ3 = s4.h.Z(parcel, i17);
                    } else if (c12 == 2) {
                        iZ13 = s4.h.Z(parcel, i17);
                    } else if (c12 == 3) {
                        pendingIntent = (PendingIntent) s4.h.s(parcel, i17, PendingIntent.CREATOR);
                    } else if (c12 != 4) {
                        s4.h.o0(parcel, i17);
                    } else {
                        strT7 = s4.h.t(parcel, i17);
                    }
                }
                s4.h.w(parcel, iR5);
                return new k4.b(iZ3, iZ13, pendingIntent, strT7);
            case 25:
                int iR6 = s4.h.r0(parcel);
                long jA0 = -1;
                while (parcel.dataPosition() < iR6) {
                    int i18 = parcel.readInt();
                    char c13 = (char) i18;
                    if (c13 == 1) {
                        strT4 = s4.h.t(parcel, i18);
                    } else if (c13 == 2) {
                        iZ2 = s4.h.Z(parcel, i18);
                    } else if (c13 != 3) {
                        s4.h.o0(parcel, i18);
                    } else {
                        jA0 = s4.h.a0(parcel, i18);
                    }
                }
                s4.h.w(parcel, iR6);
                return new k4.c(iZ2, jA0, strT4);
            case 26:
                int iR7 = s4.h.r0(parcel);
                String strT8 = null;
                IBinder iBinderY2 = null;
                boolean zX9 = false;
                boolean zX10 = false;
                boolean zX11 = false;
                boolean zX12 = false;
                while (parcel.dataPosition() < iR7) {
                    int i19 = parcel.readInt();
                    switch ((char) i19) {
                        case 1:
                            strT8 = s4.h.t(parcel, i19);
                            break;
                        case 2:
                            zX9 = s4.h.X(parcel, i19);
                            break;
                        case 3:
                            zX10 = s4.h.X(parcel, i19);
                            break;
                        case 4:
                            iBinderY2 = s4.h.Y(parcel, i19);
                            break;
                        case 5:
                            zX11 = s4.h.X(parcel, i19);
                            break;
                        case 6:
                            zX12 = s4.h.X(parcel, i19);
                            break;
                        default:
                            s4.h.o0(parcel, i19);
                            break;
                    }
                }
                s4.h.w(parcel, iR7);
                return new o(strT8, zX9, zX10, iBinderY2, zX11, zX12);
            case 27:
                int iR8 = s4.h.r0(parcel);
                int iZ14 = 0;
                int iZ15 = 0;
                while (parcel.dataPosition() < iR8) {
                    int i20 = parcel.readInt();
                    char c14 = (char) i20;
                    if (c14 == 1) {
                        zX2 = s4.h.X(parcel, i20);
                    } else if (c14 == 2) {
                        strT3 = s4.h.t(parcel, i20);
                    } else if (c14 == 3) {
                        iZ14 = s4.h.Z(parcel, i20);
                    } else if (c14 != 4) {
                        s4.h.o0(parcel, i20);
                    } else {
                        iZ15 = s4.h.Z(parcel, i20);
                    }
                }
                s4.h.w(parcel, iR8);
                return new p(iZ14, iZ15, strT3, zX2);
            case 28:
                int iR9 = s4.h.r0(parcel);
                IBinder iBinderY3 = null;
                boolean zX13 = false;
                while (parcel.dataPosition() < iR9) {
                    int i21 = parcel.readInt();
                    char c15 = (char) i21;
                    if (c15 == 1) {
                        strT2 = s4.h.t(parcel, i21);
                    } else if (c15 == 2) {
                        iBinderY3 = s4.h.Y(parcel, i21);
                    } else if (c15 == 3) {
                        zX = s4.h.X(parcel, i21);
                    } else if (c15 != 4) {
                        s4.h.o0(parcel, i21);
                    } else {
                        zX13 = s4.h.X(parcel, i21);
                    }
                }
                s4.h.w(parcel, iR9);
                return new q(strT2, iBinderY3, zX, zX13);
            default:
                int iR10 = s4.h.r0(parcel);
                long jA1 = 0;
                long jA2 = 0;
                long jA3 = 0;
                String strT9 = null;
                String strT10 = null;
                d8 d8Var = null;
                String strT11 = null;
                w wVar = null;
                w wVar2 = null;
                w wVar3 = null;
                boolean zX14 = false;
                while (parcel.dataPosition() < iR10) {
                    int i22 = parcel.readInt();
                    switch ((char) i22) {
                        case 2:
                            strT9 = s4.h.t(parcel, i22);
                            break;
                        case 3:
                            strT10 = s4.h.t(parcel, i22);
                            break;
                        case 4:
                            d8Var = (d8) s4.h.s(parcel, i22, d8.CREATOR);
                            break;
                        case 5:
                            jA1 = s4.h.a0(parcel, i22);
                            break;
                        case 6:
                            zX14 = s4.h.X(parcel, i22);
                            break;
                        case 7:
                            strT11 = s4.h.t(parcel, i22);
                            break;
                        case NezukoMenu.$stable /* 8 */:
                            wVar = (w) s4.h.s(parcel, i22, w.CREATOR);
                            break;
                        case '\t':
                            jA2 = s4.h.a0(parcel, i22);
                            break;
                        case '\n':
                            wVar2 = (w) s4.h.s(parcel, i22, w.CREATOR);
                            break;
                        case 11:
                            jA3 = s4.h.a0(parcel, i22);
                            break;
                        case '\f':
                            wVar3 = (w) s4.h.s(parcel, i22, w.CREATOR);
                            break;
                        default:
                            s4.h.o0(parcel, i22);
                            break;
                    }
                }
                s4.h.w(parcel, iR10);
                return new w4.e(strT9, strT10, d8Var, jA1, zX14, strT11, wVar, jA2, wVar2, jA3, wVar3);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        switch (this.f571a) {
            case 0:
                return new b[i9];
            case 1:
                return new k[i9];
            case 2:
                return new t0[i9];
            case 3:
                return new m[i9];
            case 4:
                return new androidx.fragment.app.b[i9];
            case 5:
                return new androidx.fragment.app.c[i9];
            case 6:
                return new g0[i9];
            case 7:
                return new m0[i9];
            case NezukoMenu.$stable /* 8 */:
                return new q0[i9];
            case 9:
                return new k3.l[i9];
            case 10:
                return new z[i9];
            case 11:
                return new n1[i9];
            case 12:
                return new o1[i9];
            case 13:
                return new w3.k[i9];
            case 14:
                return new ParcelImpl[i9];
            case 15:
                return new b4.a[i9];
            case 16:
                return new b4.j[i9];
            case 17:
                return new b4.k[i9];
            case 18:
                return new b4.l[i9];
            case 19:
                return new Scope[i9];
            case 20:
                return new m4.g[i9];
            case 21:
                return new u[i9];
            case 22:
                return new m4.d[i9];
            case 23:
                return new m4.e[i9];
            case 24:
                return new k4.b[i9];
            case 25:
                return new k4.c[i9];
            case 26:
                return new o[i9];
            case 27:
                return new p[i9];
            case 28:
                return new q[i9];
            default:
                return new w4.e[i9];
        }
    }
}
