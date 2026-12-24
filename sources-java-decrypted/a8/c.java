package a8;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f384n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f394j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f395k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f396l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f397m;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        v4.d.m(timeUnit, "timeUnit");
        timeUnit.toSeconds(Integer.MAX_VALUE);
    }

    public c(boolean z, boolean z8, int i9, int i10, boolean z9, boolean z10, boolean z11, int i11, int i12, boolean z12, boolean z13, boolean z14, String str) {
        this.f385a = z;
        this.f386b = z8;
        this.f387c = i9;
        this.f388d = i10;
        this.f389e = z9;
        this.f390f = z10;
        this.f391g = z11;
        this.f392h = i11;
        this.f393i = i12;
        this.f394j = z12;
        this.f395k = z13;
        this.f396l = z14;
        this.f397m = str;
    }

    public final String toString() {
        String str = this.f397m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f385a) {
            sb.append("no-cache, ");
        }
        if (this.f386b) {
            sb.append("no-store, ");
        }
        int i9 = this.f387c;
        if (i9 != -1) {
            sb.append("max-age=");
            sb.append(i9);
            sb.append(", ");
        }
        int i10 = this.f388d;
        if (i10 != -1) {
            sb.append("s-maxage=");
            sb.append(i10);
            sb.append(", ");
        }
        if (this.f389e) {
            sb.append("private, ");
        }
        if (this.f390f) {
            sb.append("public, ");
        }
        if (this.f391g) {
            sb.append("must-revalidate, ");
        }
        int i11 = this.f392h;
        if (i11 != -1) {
            sb.append("max-stale=");
            sb.append(i11);
            sb.append(", ");
        }
        int i12 = this.f393i;
        if (i12 != -1) {
            sb.append("min-fresh=");
            sb.append(i12);
            sb.append(", ");
        }
        if (this.f394j) {
            sb.append("only-if-cached, ");
        }
        if (this.f395k) {
            sb.append("no-transform, ");
        }
        if (this.f396l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String string = sb.toString();
        v4.d.l(string, "StringBuilder().apply(builderAction).toString()");
        this.f397m = string;
        return string;
    }
}
