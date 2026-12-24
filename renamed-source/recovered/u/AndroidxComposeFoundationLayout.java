// [reconstructed] Original obfuscated name: u.h
// [reconstructed] Recovered name: recovered.u.AndroidxComposeFoundationLayout (confidence: Tinggi)
// [reconstructed] Evidence: field Start/Center/End; method arrange `a..e(int,int[],int[],boolean)`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidxComposeFoundationLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f8865a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8866b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f8867c;

    static {
        new b(0);
        new b(3);
        f8867c = new b(2);
        new b(1);
    }

    public static void a(int i9, int[] iArr, int[] iArr2, boolean z) {
        recovered.v4.DiDalamnyaXLong.m(iArr, "size");
        recovered.v4.DiDalamnyaXLong.m(iArr2, "outPosition");
        int i10 = 0;
        int i11 = 0;
        for (int i12 : iArr) {
            i11 += i12;
        }
        float f9 = (i9 - i11) / 2;
        if (!z) {
            int length = iArr.length;
            int i13 = 0;
            while (i10 < length) {
                int i14 = iArr[i10];
                iArr2[i13] = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.X(f9);
                f9 += i14;
                i10++;
                i13++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i15 = iArr[length2];
            iArr2[length2] = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.X(f9);
            f9 += i15;
        }
    }

    public static void b(int[] iArr, int[] iArr2, boolean z) {
        recovered.v4.DiDalamnyaXLong.m(iArr, "size");
        recovered.v4.DiDalamnyaXLong.m(iArr2, "outPosition");
        int i9 = 0;
        if (!z) {
            int length = iArr.length;
            int i10 = 0;
            int i11 = 0;
            while (i9 < length) {
                int i12 = iArr[i9];
                iArr2[i10] = i11;
                i11 += i12;
                i9++;
                i10++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i13 = iArr[length2];
            iArr2[length2] = i9;
            i9 += i13;
        }
    }

    public static void c(int i9, int[] iArr, int[] iArr2, boolean z) {
        recovered.v4.DiDalamnyaXLong.m(iArr, "size");
        recovered.v4.DiDalamnyaXLong.m(iArr2, "outPosition");
        int i10 = 0;
        int i11 = 0;
        for (int i12 : iArr) {
            i11 += i12;
        }
        float length = (iArr.length == 0) ^ true ? (i9 - i11) / iArr.length : 0.0f;
        float f9 = length / 2;
        if (z) {
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i13 = iArr[length2];
                iArr2[length2] = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.X(f9);
                f9 += i13 + length;
            }
            return;
        }
        int length3 = iArr.length;
        int i14 = 0;
        while (i10 < length3) {
            int i15 = iArr[i10];
            iArr2[i14] = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.X(f9);
            f9 += i15 + length;
            i10++;
            i14++;
        }
    }

    public static void d(int i9, int[] iArr, int[] iArr2, boolean z) {
        recovered.v4.DiDalamnyaXLong.m(iArr, "size");
        recovered.v4.DiDalamnyaXLong.m(iArr2, "outPosition");
        int i10 = 0;
        int i11 = 0;
        for (int i12 : iArr) {
            i11 += i12;
        }
        float f9 = 0.0f;
        float length = iArr.length > 1 ? (i9 - i11) / (iArr.length - 1) : 0.0f;
        if (z) {
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i13 = iArr[length2];
                iArr2[length2] = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.X(f9);
                f9 += i13 + length;
            }
            return;
        }
        int length3 = iArr.length;
        int i14 = 0;
        while (i10 < length3) {
            int i15 = iArr[i10];
            iArr2[i14] = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.X(f9);
            f9 += i15 + length;
            i10++;
            i14++;
        }
    }

    public static void e(int i9, int[] iArr, int[] iArr2, boolean z) {
        recovered.v4.DiDalamnyaXLong.m(iArr, "size");
        recovered.v4.DiDalamnyaXLong.m(iArr2, "outPosition");
        int i10 = 0;
        int i11 = 0;
        for (int i12 : iArr) {
            i11 += i12;
        }
        float length = (i9 - i11) / (iArr.length + 1);
        if (z) {
            float f9 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i13 = iArr[length2];
                iArr2[length2] = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.X(f9);
                f9 += i13 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f10 = length;
        int i14 = 0;
        while (i10 < length3) {
            int i15 = iArr[i10];
            iArr2[i14] = recovererecovered.d.AndroidxAppcompatAppAlertDialog8.Emoji2ComposeAnimationMaterial.X(f10);
            f10 += i15 + length;
            i10++;
            i14++;
        }
    }
}
