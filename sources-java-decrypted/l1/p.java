package l1;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f6278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextPaint f6281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextDirectionHeuristic f6283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Layout.Alignment f6284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextUtils.TruncateAt f6286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f6287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f6288k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f6289l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f6290m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f6291n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f6292o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f6293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f6294q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f6295r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f6296s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f6297t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int[] f6298u;

    public p(CharSequence charSequence, int i9, int i10, s1.d dVar, int i11, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i12, TextUtils.TruncateAt truncateAt, int i13, float f9, float f10, int i14, boolean z, boolean z8, int i15, int i16, int i17, int i18, int[] iArr, int[] iArr2) {
        v4.d.m(charSequence, "text");
        v4.d.m(dVar, "paint");
        v4.d.m(textDirectionHeuristic, "textDir");
        v4.d.m(alignment, "alignment");
        this.f6278a = charSequence;
        this.f6279b = i9;
        this.f6280c = i10;
        this.f6281d = dVar;
        this.f6282e = i11;
        this.f6283f = textDirectionHeuristic;
        this.f6284g = alignment;
        this.f6285h = i12;
        this.f6286i = truncateAt;
        this.f6287j = i13;
        this.f6288k = f9;
        this.f6289l = f10;
        this.f6290m = i14;
        this.f6291n = z;
        this.f6292o = z8;
        this.f6293p = i15;
        this.f6294q = i16;
        this.f6295r = i17;
        this.f6296s = i18;
        this.f6297t = iArr;
        this.f6298u = iArr2;
        if (i9 < 0 || i9 > i10) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int length = charSequence.length();
        if (i10 < 0 || i10 > length) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i13 < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (f9 < 0.0f) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }
}
