package androidx.core.graphics.drawable;

import a4.a;
import a4.b;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        Parcelable parcelable;
        IconCompat iconCompat = new IconCompat();
        int i9 = iconCompat.f1191a;
        if (aVar.e(1)) {
            i9 = ((b) aVar).f303e.readInt();
        }
        iconCompat.f1191a = i9;
        byte[] bArr = iconCompat.f1193c;
        if (aVar.e(2)) {
            Parcel parcel = ((b) aVar).f303e;
            int i10 = parcel.readInt();
            if (i10 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i10];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f1193c = bArr;
        iconCompat.f1194d = aVar.f(iconCompat.f1194d, 3);
        int i11 = iconCompat.f1195e;
        if (aVar.e(4)) {
            i11 = ((b) aVar).f303e.readInt();
        }
        iconCompat.f1195e = i11;
        int i12 = iconCompat.f1196f;
        if (aVar.e(5)) {
            i12 = ((b) aVar).f303e.readInt();
        }
        iconCompat.f1196f = i12;
        iconCompat.f1197g = (ColorStateList) aVar.f(iconCompat.f1197g, 6);
        String string = iconCompat.f1199i;
        if (aVar.e(7)) {
            string = ((b) aVar).f303e.readString();
        }
        iconCompat.f1199i = string;
        String string2 = iconCompat.f1200j;
        if (aVar.e(8)) {
            string2 = ((b) aVar).f303e.readString();
        }
        iconCompat.f1200j = string2;
        iconCompat.f1198h = PorterDuff.Mode.valueOf(iconCompat.f1199i);
        switch (iconCompat.f1191a) {
            case -1:
                parcelable = iconCompat.f1194d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                break;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                parcelable = iconCompat.f1194d;
                if (parcelable == null) {
                    byte[] bArr3 = iconCompat.f1193c;
                    iconCompat.f1192b = bArr3;
                    iconCompat.f1191a = 3;
                    iconCompat.f1195e = 0;
                    iconCompat.f1196f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f1193c, Charset.forName("UTF-16"));
                iconCompat.f1192b = str;
                if (iconCompat.f1191a == 2 && iconCompat.f1200j == null) {
                    iconCompat.f1200j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f1192b = iconCompat.f1193c;
                return iconCompat;
        }
        iconCompat.f1192b = parcelable;
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f1199i = iconCompat.f1198h.name();
        switch (iconCompat.f1191a) {
            case -1:
            case 1:
            case 5:
                iconCompat.f1194d = (Parcelable) iconCompat.f1192b;
                break;
            case 2:
                iconCompat.f1193c = ((String) iconCompat.f1192b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f1193c = (byte[]) iconCompat.f1192b;
                break;
            case 4:
            case 6:
                iconCompat.f1193c = iconCompat.f1192b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i9 = iconCompat.f1191a;
        if (-1 != i9) {
            aVar.h(1);
            ((b) aVar).f303e.writeInt(i9);
        }
        byte[] bArr = iconCompat.f1193c;
        if (bArr != null) {
            aVar.h(2);
            int length = bArr.length;
            Parcel parcel = ((b) aVar).f303e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f1194d;
        if (parcelable != null) {
            aVar.h(3);
            ((b) aVar).f303e.writeParcelable(parcelable, 0);
        }
        int i10 = iconCompat.f1195e;
        if (i10 != 0) {
            aVar.h(4);
            ((b) aVar).f303e.writeInt(i10);
        }
        int i11 = iconCompat.f1196f;
        if (i11 != 0) {
            aVar.h(5);
            ((b) aVar).f303e.writeInt(i11);
        }
        ColorStateList colorStateList = iconCompat.f1197g;
        if (colorStateList != null) {
            aVar.h(6);
            ((b) aVar).f303e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.f1199i;
        if (str != null) {
            aVar.h(7);
            ((b) aVar).f303e.writeString(str);
        }
        String str2 = iconCompat.f1200j;
        if (str2 != null) {
            aVar.h(8);
            ((b) aVar).f303e.writeString(str2);
        }
    }
}
