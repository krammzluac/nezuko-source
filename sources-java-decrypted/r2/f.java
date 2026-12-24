package r2;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class f implements e, g {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7839s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f7840t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f7841u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f7842v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object f7843w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Cloneable f7844x;

    /* JADX WARN: Type inference failed for: r1v2, types: [int[], java.lang.Cloneable] */
    public f() {
        this.f7839s = 2;
        this.f7840t = new int[16];
        this.f7843w = new int[16];
        ?? r8 = new int[16];
        int i9 = 0;
        while (i9 < 16) {
            int i10 = i9 + 1;
            r8[i9] = i10;
            i9 = i10;
        }
        this.f7844x = r8;
    }

    @Override // r2.e
    public final h a() {
        return new h(new f(this));
    }

    @Override // r2.e
    public final void b(Bundle bundle) {
        this.f7844x = bundle;
    }

    @Override // r2.g
    public final ClipData c() {
        return (ClipData) this.f7840t;
    }

    @Override // r2.e
    public final void d(Uri uri) {
        this.f7843w = uri;
    }

    @Override // r2.e
    public final void e(int i9) {
        this.f7842v = i9;
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [int[], java.lang.Cloneable] */
    public final int f(int i9) {
        int i10 = this.f7841u + 1;
        int[] iArr = (int[]) this.f7840t;
        int length = iArr.length;
        if (i10 > length) {
            int i11 = length * 2;
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            z6.k.E(iArr, iArr2, 0, 14);
            z6.k.E((int[]) this.f7843w, iArr3, 0, 14);
            this.f7840t = iArr2;
            this.f7843w = iArr3;
        }
        int i12 = this.f7841u;
        this.f7841u = i12 + 1;
        int length2 = ((int[]) this.f7844x).length;
        if (this.f7842v >= length2) {
            int i13 = length2 * 2;
            ?? r8 = new int[i13];
            int i14 = 0;
            while (i14 < i13) {
                int i15 = i14 + 1;
                r8[i14] = i15;
                i14 = i15;
            }
            z6.k.E((int[]) this.f7844x, r8, 0, 14);
            this.f7844x = r8;
        }
        int i16 = this.f7842v;
        int[] iArr4 = (int[]) this.f7844x;
        this.f7842v = iArr4[i16];
        Object obj = this.f7840t;
        ((int[]) obj)[i12] = i9;
        ((int[]) this.f7843w)[i12] = i16;
        iArr4[i16] = i12;
        int[] iArr5 = (int[]) obj;
        int i17 = iArr5[i12];
        while (i12 > 0) {
            int i18 = ((i12 + 1) >> 1) - 1;
            if (iArr5[i18] <= i17) {
                break;
            }
            h(i18, i12);
            i12 = i18;
        }
        return i16;
    }

    @Override // r2.g
    public final int g() {
        return this.f7842v;
    }

    public final void h(int i9, int i10) {
        int[] iArr = (int[]) this.f7840t;
        int[] iArr2 = (int[]) this.f7843w;
        int[] iArr3 = (int[]) this.f7844x;
        int i11 = iArr[i9];
        iArr[i9] = iArr[i10];
        iArr[i10] = i11;
        int i12 = iArr2[i9];
        iArr2[i9] = iArr2[i10];
        iArr2[i10] = i12;
        iArr3[iArr2[i9]] = i9;
        iArr3[iArr2[i10]] = i10;
    }

    @Override // r2.g
    public final ContentInfo i() {
        return null;
    }

    @Override // r2.g
    public final int k() {
        return this.f7841u;
    }

    public final String toString() {
        String strValueOf;
        String str;
        switch (this.f7839s) {
            case 1:
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(((ClipData) this.f7840t).getDescription());
                sb.append(", source=");
                int i9 = this.f7841u;
                if (i9 == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (i9 == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (i9 == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (i9 == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (i9 != 4) {
                    strValueOf = i9 != 5 ? String.valueOf(i9) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb.append(strValueOf);
                sb.append(", flags=");
                int i10 = this.f7842v;
                sb.append((i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10));
                if (((Uri) this.f7843w) == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + ((Uri) this.f7843w).toString().length() + ")";
                }
                sb.append(str);
                return a2.a.q(sb, ((Bundle) this.f7844x) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public f(ClipData clipData, int i9) {
        this.f7839s = 0;
        this.f7840t = clipData;
        this.f7841u = i9;
    }

    public f(f fVar) {
        this.f7839s = 1;
        ClipData clipData = (ClipData) fVar.f7840t;
        clipData.getClass();
        this.f7840t = clipData;
        int i9 = fVar.f7841u;
        if (i9 < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", "source", 0, 5));
        }
        if (i9 > 5) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", "source", 0, 5));
        }
        this.f7841u = i9;
        int i10 = fVar.f7842v;
        if ((i10 & 1) == i10) {
            this.f7842v = i10;
            this.f7843w = (Uri) fVar.f7843w;
            this.f7844x = (Bundle) fVar.f7844x;
        } else {
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i10) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        }
    }
}
