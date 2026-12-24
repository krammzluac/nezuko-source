package b1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f2237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2239h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f2240i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f2241j;

    public u(long j5, long j9, long j10, long j11, boolean z, float f9, int i9, boolean z8, ArrayList arrayList, long j12) {
        this.f2232a = j5;
        this.f2233b = j9;
        this.f2234c = j10;
        this.f2235d = j11;
        this.f2236e = z;
        this.f2237f = f9;
        this.f2238g = i9;
        this.f2239h = z8;
        this.f2240i = arrayList;
        this.f2241j = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return p.a(this.f2232a, uVar.f2232a) && this.f2233b == uVar.f2233b && r0.c.a(this.f2234c, uVar.f2234c) && r0.c.a(this.f2235d, uVar.f2235d) && this.f2236e == uVar.f2236e && Float.compare(this.f2237f, uVar.f2237f) == 0 && i8.d.x(this.f2238g, uVar.f2238g) && this.f2239h == uVar.f2239h && v4.d.c(this.f2240i, uVar.f2240i) && r0.c.a(this.f2241j, uVar.f2241j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [int] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    public final int hashCode() {
        long j5 = this.f2232a;
        long j9 = this.f2233b;
        int i9 = ((((int) (j5 ^ (j5 >>> 32))) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        int i10 = r0.c.f7786e;
        long j10 = this.f2234c;
        long j11 = this.f2235d;
        int i11 = (((int) (j11 ^ (j11 >>> 32))) + ((((int) (j10 ^ (j10 >>> 32))) + i9) * 31)) * 31;
        boolean z = this.f2236e;
        ?? r8 = z;
        if (z) {
            r8 = 1;
        }
        int i12 = (a2.a.i(this.f2237f, (i11 + r8) * 31, 31) + this.f2238g) * 31;
        boolean z8 = this.f2239h;
        int iHashCode = (this.f2240i.hashCode() + ((i12 + (z8 ? 1 : z8)) * 31)) * 31;
        long j12 = this.f2241j;
        return ((int) (j12 ^ (j12 >>> 32))) + iHashCode;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputEventData(id=");
        sb.append((Object) p.b(this.f2232a));
        sb.append(", uptime=");
        sb.append(this.f2233b);
        sb.append(", positionOnScreen=");
        sb.append((Object) r0.c.h(this.f2234c));
        sb.append(", position=");
        sb.append((Object) r0.c.h(this.f2235d));
        sb.append(", down=");
        sb.append(this.f2236e);
        sb.append(", pressure=");
        sb.append(this.f2237f);
        sb.append(", type=");
        int i9 = this.f2238g;
        if (i9 == 1) {
            str = "Touch";
        } else if (i9 == 2) {
            str = "Mouse";
        } else if (i9 != 3) {
            str = i9 != 4 ? "Unknown" : "Eraser";
        } else {
            str = "Stylus";
        }
        sb.append((Object) str);
        sb.append(", issuesEnterExit=");
        sb.append(this.f2239h);
        sb.append(", historical=");
        sb.append(this.f2240i);
        sb.append(", scrollDelta=");
        sb.append((Object) r0.c.h(this.f2241j));
        sb.append(')');
        return sb.toString();
    }
}
