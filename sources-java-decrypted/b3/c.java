package b3;

import java.nio.ByteBuffer;
import v1.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f2311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2313d;

    public c() {
        if (s.f9122s == null) {
            s.f9122s = new s();
        }
    }

    public final int a(int i9) {
        if (i9 < this.f2313d) {
            return this.f2311b.getShort(this.f2312c + i9);
        }
        return 0;
    }
}
