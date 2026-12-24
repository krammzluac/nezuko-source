package k2;

import android.graphics.Insets;
import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f5897e = new c(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5901d;

    public c(int i9, int i10, int i11, int i12) {
        this.f5898a = i9;
        this.f5899b = i10;
        this.f5900c = i11;
        this.f5901d = i12;
    }

    public static c a(c cVar, c cVar2) {
        return b(Math.max(cVar.f5898a, cVar2.f5898a), Math.max(cVar.f5899b, cVar2.f5899b), Math.max(cVar.f5900c, cVar2.f5900c), Math.max(cVar.f5901d, cVar2.f5901d));
    }

    public static c b(int i9, int i10, int i11, int i12) {
        return (i9 == 0 && i10 == 0 && i11 == 0 && i12 == 0) ? f5897e : new c(i9, i10, i11, i12);
    }

    public static c c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return b.a(this.f5898a, this.f5899b, this.f5900c, this.f5901d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f5901d == cVar.f5901d && this.f5898a == cVar.f5898a && this.f5900c == cVar.f5900c && this.f5899b == cVar.f5899b;
    }

    public final int hashCode() {
        return (((((this.f5898a * 31) + this.f5899b) * 31) + this.f5900c) * 31) + this.f5901d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.f5898a);
        sb.append(", top=");
        sb.append(this.f5899b);
        sb.append(", right=");
        sb.append(this.f5900c);
        sb.append(", bottom=");
        return y1.i(sb, this.f5901d, '}');
    }
}
