package k1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f5874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f5875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w1.b f5879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w1.i f5880h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p1.d f5881i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f5882j;

    public w(c cVar, z zVar, List list, int i9, boolean z, int i10, w1.b bVar, w1.i iVar, p1.d dVar, long j5) {
        this.f5873a = cVar;
        this.f5874b = zVar;
        this.f5875c = list;
        this.f5876d = i9;
        this.f5877e = z;
        this.f5878f = i10;
        this.f5879g = bVar;
        this.f5880h = iVar;
        this.f5881i = dVar;
        this.f5882j = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return v4.d.c(this.f5873a, wVar.f5873a) && v4.d.c(this.f5874b, wVar.f5874b) && v4.d.c(this.f5875c, wVar.f5875c) && this.f5876d == wVar.f5876d && this.f5877e == wVar.f5877e && s4.h.y(this.f5878f, wVar.f5878f) && v4.d.c(this.f5879g, wVar.f5879g) && this.f5880h == wVar.f5880h && v4.d.c(this.f5881i, wVar.f5881i) && w1.a.b(this.f5882j, wVar.f5882j);
    }

    public final int hashCode() {
        int iHashCode = (this.f5881i.hashCode() + ((this.f5880h.hashCode() + ((this.f5879g.hashCode() + ((((((((this.f5875c.hashCode() + ((this.f5874b.hashCode() + (this.f5873a.hashCode() * 31)) * 31)) * 31) + this.f5876d) * 31) + (this.f5877e ? 1231 : 1237)) * 31) + this.f5878f) * 31)) * 31)) * 31)) * 31;
        long j5 = this.f5882j;
        return ((int) (j5 ^ (j5 >>> 32))) + iHashCode;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("TextLayoutInput(text=");
        sb.append((Object) this.f5873a);
        sb.append(", style=");
        sb.append(this.f5874b);
        sb.append(", placeholders=");
        sb.append(this.f5875c);
        sb.append(", maxLines=");
        sb.append(this.f5876d);
        sb.append(", softWrap=");
        sb.append(this.f5877e);
        sb.append(", overflow=");
        int i9 = this.f5878f;
        if (s4.h.y(i9, 1)) {
            str = "Clip";
        } else if (s4.h.y(i9, 2)) {
            str = "Ellipsis";
        } else {
            str = s4.h.y(i9, 3) ? "Visible" : "Invalid";
        }
        sb.append((Object) str);
        sb.append(", density=");
        sb.append(this.f5879g);
        sb.append(", layoutDirection=");
        sb.append(this.f5880h);
        sb.append(", fontFamilyResolver=");
        sb.append(this.f5881i);
        sb.append(", constraints=");
        sb.append((Object) w1.a.i(this.f5882j));
        sb.append(')');
        return sb.toString();
    }
}
