package w4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9910a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = 0;
        long jA0 = 0;
        Bundle bundleR = null;
        String strT = null;
        Bundle bundleR2 = null;
        switch (this.f9910a) {
            case 0:
                int iR0 = s4.h.r0(parcel);
                while (parcel.dataPosition() < iR0) {
                    int i9 = parcel.readInt();
                    if (((char) i9) != 1) {
                        s4.h.o0(parcel, i9);
                    } else {
                        bundleR = s4.h.r(parcel, i9);
                    }
                }
                s4.h.w(parcel, iR0);
                return new k(bundleR);
            case 1:
                int iR1 = s4.h.r0(parcel);
                while (parcel.dataPosition() < iR1) {
                    int i10 = parcel.readInt();
                    if (((char) i10) != 2) {
                        s4.h.o0(parcel, i10);
                    } else {
                        bundleR2 = s4.h.r(parcel, i10);
                    }
                }
                s4.h.w(parcel, iR1);
                return new u(bundleR2);
            case 2:
                int iR2 = s4.h.r0(parcel);
                long jA1 = 0;
                String strT2 = null;
                u uVar = null;
                String strT3 = null;
                while (parcel.dataPosition() < iR2) {
                    int i11 = parcel.readInt();
                    char c9 = (char) i11;
                    if (c9 == 2) {
                        strT2 = s4.h.t(parcel, i11);
                    } else if (c9 == 3) {
                        uVar = (u) s4.h.s(parcel, i11, u.CREATOR);
                    } else if (c9 == 4) {
                        strT3 = s4.h.t(parcel, i11);
                    } else if (c9 != 5) {
                        s4.h.o0(parcel, i11);
                    } else {
                        jA1 = s4.h.a0(parcel, i11);
                    }
                }
                s4.h.w(parcel, iR2);
                return new w(strT2, uVar, strT3, jA1);
            case 3:
                int iR3 = s4.h.r0(parcel);
                while (parcel.dataPosition() < iR3) {
                    int i12 = parcel.readInt();
                    char c10 = (char) i12;
                    if (c10 == 1) {
                        strT = s4.h.t(parcel, i12);
                    } else if (c10 == 2) {
                        jA0 = s4.h.a0(parcel, i12);
                    } else if (c10 != 3) {
                        s4.h.o0(parcel, i12);
                    } else {
                        iZ = s4.h.Z(parcel, i12);
                    }
                }
                s4.h.w(parcel, iR3);
                return new q7(iZ, jA0, strT);
            case 4:
                int iR4 = s4.h.r0(parcel);
                long jA2 = 0;
                String strT4 = null;
                Long lValueOf = null;
                Float fValueOf = null;
                String strT5 = null;
                String strT6 = null;
                Double dValueOf = null;
                int iZ2 = 0;
                while (parcel.dataPosition() < iR4) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 1:
                            iZ2 = s4.h.Z(parcel, i13);
                            break;
                        case 2:
                            strT4 = s4.h.t(parcel, i13);
                            break;
                        case 3:
                            jA2 = s4.h.a0(parcel, i13);
                            break;
                        case 4:
                            int iB0 = s4.h.b0(parcel, i13);
                            if (iB0 != 0) {
                                s4.h.w0(parcel, iB0, 8);
                                lValueOf = Long.valueOf(parcel.readLong());
                            } else {
                                lValueOf = null;
                            }
                            break;
                        case 5:
                            int iB1 = s4.h.b0(parcel, i13);
                            if (iB1 != 0) {
                                s4.h.w0(parcel, iB1, 4);
                                fValueOf = Float.valueOf(parcel.readFloat());
                            } else {
                                fValueOf = null;
                            }
                            break;
                        case 6:
                            strT5 = s4.h.t(parcel, i13);
                            break;
                        case 7:
                            strT6 = s4.h.t(parcel, i13);
                            break;
                        case NezukoMenu.$stable /* 8 */:
                            int iB2 = s4.h.b0(parcel, i13);
                            if (iB2 != 0) {
                                s4.h.w0(parcel, iB2, 8);
                                dValueOf = Double.valueOf(parcel.readDouble());
                            } else {
                                dValueOf = null;
                            }
                            break;
                        default:
                            s4.h.o0(parcel, i13);
                            break;
                    }
                }
                s4.h.w(parcel, iR4);
                return new d8(iZ2, strT4, jA2, lValueOf, fValueOf, strT5, strT6, dValueOf);
            case 5:
                int iR5 = s4.h.r0(parcel);
                long jA3 = -2147483648L;
                long jA4 = 0;
                long jA5 = 0;
                long jA6 = 0;
                long jA7 = 0;
                long jA8 = 0;
                long jA9 = 0;
                long jA10 = 0;
                String strT7 = null;
                String strT8 = null;
                String strT9 = null;
                String strT10 = null;
                String strT11 = null;
                String strT12 = null;
                String strT13 = null;
                Boolean boolValueOf = null;
                ArrayList<String> arrayList = null;
                String strT14 = null;
                String strT15 = null;
                String strT16 = null;
                String strT17 = "";
                String strT18 = strT17;
                String strT19 = strT18;
                String strT20 = strT19;
                boolean zX = true;
                boolean zX2 = false;
                int iZ3 = 0;
                boolean zX3 = true;
                boolean zX4 = false;
                boolean zX5 = false;
                int iZ4 = 100;
                int iZ5 = 0;
                while (parcel.dataPosition() < iR5) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 2:
                            strT7 = s4.h.t(parcel, i14);
                            break;
                        case 3:
                            strT8 = s4.h.t(parcel, i14);
                            break;
                        case 4:
                            strT9 = s4.h.t(parcel, i14);
                            break;
                        case 5:
                            strT10 = s4.h.t(parcel, i14);
                            break;
                        case 6:
                            jA4 = s4.h.a0(parcel, i14);
                            break;
                        case 7:
                            jA5 = s4.h.a0(parcel, i14);
                            break;
                        case NezukoMenu.$stable /* 8 */:
                            strT11 = s4.h.t(parcel, i14);
                            break;
                        case '\t':
                            zX = s4.h.X(parcel, i14);
                            break;
                        case '\n':
                            zX2 = s4.h.X(parcel, i14);
                            break;
                        case 11:
                            jA3 = s4.h.a0(parcel, i14);
                            break;
                        case '\f':
                            strT12 = s4.h.t(parcel, i14);
                            break;
                        case '\r':
                            jA6 = s4.h.a0(parcel, i14);
                            break;
                        case 14:
                            jA7 = s4.h.a0(parcel, i14);
                            break;
                        case 15:
                            iZ3 = s4.h.Z(parcel, i14);
                            break;
                        case 16:
                            zX3 = s4.h.X(parcel, i14);
                            break;
                        case 17:
                        case 20:
                        case '!':
                        default:
                            s4.h.o0(parcel, i14);
                            break;
                        case 18:
                            zX4 = s4.h.X(parcel, i14);
                            break;
                        case 19:
                            strT13 = s4.h.t(parcel, i14);
                            break;
                        case 21:
                            int iB3 = s4.h.b0(parcel, i14);
                            if (iB3 != 0) {
                                s4.h.w0(parcel, iB3, 4);
                                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                            } else {
                                boolValueOf = null;
                            }
                            break;
                        case 22:
                            jA8 = s4.h.a0(parcel, i14);
                            break;
                        case 23:
                            int iB4 = s4.h.b0(parcel, i14);
                            int iDataPosition = parcel.dataPosition();
                            if (iB4 != 0) {
                                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                                parcel.setDataPosition(iDataPosition + iB4);
                                arrayList = arrayListCreateStringArrayList;
                            } else {
                                arrayList = null;
                            }
                            break;
                        case 24:
                            strT14 = s4.h.t(parcel, i14);
                            break;
                        case 25:
                            strT17 = s4.h.t(parcel, i14);
                            break;
                        case 26:
                            strT18 = s4.h.t(parcel, i14);
                            break;
                        case 27:
                            strT15 = s4.h.t(parcel, i14);
                            break;
                        case 28:
                            zX5 = s4.h.X(parcel, i14);
                            break;
                        case 29:
                            jA9 = s4.h.a0(parcel, i14);
                            break;
                        case 30:
                            iZ4 = s4.h.Z(parcel, i14);
                            break;
                        case 31:
                            strT19 = s4.h.t(parcel, i14);
                            break;
                        case ' ':
                            iZ5 = s4.h.Z(parcel, i14);
                            break;
                        case '\"':
                            jA10 = s4.h.a0(parcel, i14);
                            break;
                        case '#':
                            strT16 = s4.h.t(parcel, i14);
                            break;
                        case '$':
                            strT20 = s4.h.t(parcel, i14);
                            break;
                    }
                }
                s4.h.w(parcel, iR5);
                return new u7(strT7, strT8, strT9, strT10, jA4, jA5, strT11, zX, zX2, jA3, strT12, jA6, jA7, iZ3, zX3, zX4, strT13, boolValueOf, jA8, arrayList, strT14, strT17, strT18, strT15, zX5, jA9, iZ4, strT19, iZ5, jA10, strT16, strT20);
            case 6:
                g5.a aVar = new g5.a(parcel);
                aVar.f4656s = ((Integer) parcel.readValue(g5.a.class.getClassLoader())).intValue();
                return aVar;
            case 7:
                return new com.google.android.material.datepicker.c((com.google.android.material.datepicker.r) parcel.readParcelable(com.google.android.material.datepicker.r.class.getClassLoader()), (com.google.android.material.datepicker.r) parcel.readParcelable(com.google.android.material.datepicker.r.class.getClassLoader()), (com.google.android.material.datepicker.b) parcel.readParcelable(com.google.android.material.datepicker.b.class.getClassLoader()), (com.google.android.material.datepicker.r) parcel.readParcelable(com.google.android.material.datepicker.r.class.getClassLoader()), parcel.readInt());
            case NezukoMenu.$stable /* 8 */:
                return new com.google.android.material.datepicker.e(parcel.readLong());
            case 9:
                return com.google.android.material.datepicker.r.a(parcel.readInt(), parcel.readInt());
            default:
                return new com.google.android.material.timepicker.g(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        switch (this.f9910a) {
            case 0:
                return new k[i9];
            case 1:
                return new u[i9];
            case 2:
                return new w[i9];
            case 3:
                return new q7[i9];
            case 4:
                return new d8[i9];
            case 5:
                return new u7[i9];
            case 6:
                return new g5.a[i9];
            case 7:
                return new com.google.android.material.datepicker.c[i9];
            case NezukoMenu.$stable /* 8 */:
                return new com.google.android.material.datepicker.e[i9];
            case 9:
                return new com.google.android.material.datepicker.r[i9];
            default:
                return new com.google.android.material.timepicker.g[i9];
        }
    }
}
