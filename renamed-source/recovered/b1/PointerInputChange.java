// [reconstructed] Original obfuscated name: b1.q
// [reconstructed] Recovered name: recovered.b1.PointerInputChange (confidence: Tinggi)
// [reconstructed] Evidence: toString `PointerInputChange(id=, uptimeMillis=, position=, pressed=, pressure=, ... type= Touch/Mouse/Stylus/Eraser)`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.b1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PointerInputChange {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f2218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f2219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f2222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Float f2223j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f2224k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f2225l;

    public PointerInputChange(long j5, long j9, long j10, boolean z, float f9, long j11, long j12, boolean z8, int i9, List list, long j13) {
        this(j5, j9, j10, z, f9, j11, j12, z8, false, i9, j13);
        this.f2224k = list;
    }

    public final void a() {
        b bVar = this.f2225l;
        bVar.f2148b = true;
        bVar.f2147a = true;
    }

    public final boolean b() {
        b bVar = this.f2225l;
        return bVar.f2148b || bVar.f2147a;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append((Object) p.b(this.f2214a));
        sb.append(", uptimeMillis=");
        sb.append(this.f2215b);
        sb.append(", position=");
        sb.append((Object) r0.c.h(this.f2216c));
        sb.append(", pressed=");
        sb.append(this.f2217d);
        sb.append(", pressure=");
        Float f9 = this.f2223j;
        sb.append(f9 != null ? f9.floatValue() : 0.0f);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f2218e);
        sb.append(", previousPosition=");
        sb.append((Object) r0.c.h(this.f2219f));
        sb.append(", previousPressed=");
        sb.append(this.f2220g);
        sb.append(", isConsumed=");
        sb.append(b());
        sb.append(", type=");
        int i9 = this.f2221h;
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
        sb.append(", historical=");
        Object obj = this.f2224k;
        if (obj == null) {
            obj = z6.q.f11103s;
        }
        sb.append(obj);
        sb.append(",scrollDelta=");
        sb.append((Object) r0.c.h(this.f2222i));
        sb.append(')');
        return sb.toString();
    }

    public PointerInputChange(long j5, long j9, long j10, boolean z, float f9, long j11, long j12, boolean z8, boolean z9, int i9, long j13) {
        this.f2214a = j5;
        this.f2215b = j9;
        this.f2216c = j10;
        this.f2217d = z;
        this.f2218e = j11;
        this.f2219f = j12;
        this.f2220g = z8;
        this.f2221h = i9;
        this.f2222i = j13;
        b bVar = new b();
        bVar.f2147a = z9;
        bVar.f2148b = z9;
        this.f2225l = bVar;
        this.f2223j = Float.valueOf(f9);
    }
}
