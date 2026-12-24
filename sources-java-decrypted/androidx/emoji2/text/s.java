package androidx.emoji2.text;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1247a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f1248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x f1249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x f1250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1253g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f1254h;

    public s(x xVar, boolean z, int[] iArr) {
        this.f1248b = xVar;
        this.f1249c = xVar;
        this.f1253g = z;
        this.f1254h = iArr;
    }

    public final void a() {
        this.f1247a = 1;
        this.f1249c = this.f1248b;
        this.f1252f = 0;
    }

    public final boolean b() {
        int[] iArr;
        b3.a aVarC = this.f1249c.f1270b.c();
        int iA = aVarC.a(6);
        if ((iA == 0 || aVarC.f2311b.get(iA + aVarC.f2310a) == 0) && this.f1251e != 65039) {
            return this.f1253g && ((iArr = this.f1254h) == null || Arrays.binarySearch(iArr, this.f1249c.f1270b.a(0)) < 0);
        }
        return true;
    }
}
