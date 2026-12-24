package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class m7 implements b7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c7 f3030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f3032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3033d;

    public m7(c6 c6Var, String str, Object[] objArr) {
        this.f3030a = c6Var;
        this.f3031b = str;
        this.f3032c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f3033d = cCharAt;
            return;
        }
        int i9 = cCharAt & 8191;
        int i10 = 1;
        int i11 = 13;
        while (true) {
            int i12 = i10 + 1;
            char cCharAt2 = str.charAt(i10);
            if (cCharAt2 < 55296) {
                this.f3033d = i9 | (cCharAt2 << i11);
                return;
            } else {
                i9 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i10 = i12;
            }
        }
    }

    public final c7 a() {
        return this.f3030a;
    }

    public final int b() {
        int i9 = this.f3033d;
        if ((i9 & 1) != 0) {
            return 1;
        }
        return (i9 & 4) == 4 ? 3 : 2;
    }

    public final String c() {
        return this.f3031b;
    }

    public final Object[] d() {
        return this.f3032c;
    }
}
