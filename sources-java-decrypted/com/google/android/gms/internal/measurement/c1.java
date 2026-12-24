package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;

/* JADX INFO: loaded from: classes.dex */
public final class c1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iR0 = s4.h.r0(parcel);
        long jA0 = 0;
        long jA1 = 0;
        String strT = null;
        String strT2 = null;
        String strT3 = null;
        Bundle bundleR = null;
        String strT4 = null;
        boolean zX = false;
        while (parcel.dataPosition() < iR0) {
            int i9 = parcel.readInt();
            switch ((char) i9) {
                case 1:
                    jA0 = s4.h.a0(parcel, i9);
                    break;
                case 2:
                    jA1 = s4.h.a0(parcel, i9);
                    break;
                case 3:
                    zX = s4.h.X(parcel, i9);
                    break;
                case 4:
                    strT = s4.h.t(parcel, i9);
                    break;
                case 5:
                    strT2 = s4.h.t(parcel, i9);
                    break;
                case 6:
                    strT3 = s4.h.t(parcel, i9);
                    break;
                case 7:
                    bundleR = s4.h.r(parcel, i9);
                    break;
                case NezukoMenu.$stable /* 8 */:
                    strT4 = s4.h.t(parcel, i9);
                    break;
                default:
                    s4.h.o0(parcel, i9);
                    break;
            }
        }
        s4.h.w(parcel, iR0);
        return new d1(jA0, jA1, zX, strT, strT2, strT3, bundleR, strT4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i9) {
        return new d1[i9];
    }
}
