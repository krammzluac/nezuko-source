package f1;

import androidx.compose.ui.platform.AndroidComposeView;
import g1.i0;
import g1.j1;
import java.util.HashSet;
import n0.n;
import r.j0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f4327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0.h f4328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0.h f4329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0.h f4330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0.h f4331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4332f;

    public e(j1 r8) {
        v4.d.m(r8, "owner");
        this.f4327a = r8;
        d0.h r9 = new d0.h();
        r9.f3807s = new g1.e[16];
        r9.f3809u = 0;
        this.f4328b = r9;
        d0.h r10 = new d0.h();
        r10.f3807s = new c[16];
        r10.f3809u = 0;
        this.f4329c = r10;
        d0.h r11 = new d0.h();
        r11.f3807s = new i0[16];
        r11.f3809u = 0;
        this.f4330d = r11;
        d0.h r12 = new d0.h();
        r12.f3807s = new c[16];
        r12.f3809u = 0;
        this.f4331e = r12;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0033 -> B:6:0x0018). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0036 -> B:6:0x0018). Please report as a decompilation issue!!! */
    public static void b(n r8, c r9, HashSet r10) {
        n r11 = r8.f6639s;
        if (r11.B == false) goto L30;
        d0.h r12 = new d0.h();
        r12.f3807s = new n[16];
        r12.f3809u = 0;
        n r13 = r11.f6643w;
        if (r13 != null) goto L7;
    L6:
        g1.h.b(r12, r11);
    L9:
        if (r12.k() == false) goto L28;
        r11 = (n) r12.m(r12.f3809u - 1);
        if ((r11.f6641u & 32) == 0) goto L6;
        n r14 = r11;
    L13:
        if (r14 == null) goto L6;
        if ((r14.f6640t & 32) == 0) goto L27;
        if ((r14 instanceof f) == false) goto L27;
        f r15 = (f) r14;
        if ((r15 instanceof g1.e) == false) goto L26;
        g1.e r16 = (g1.e) r15;
        if ((r16.C instanceof d) == false) goto L26;
        if (r16.F.contains(r9) == false) goto L26;
        r10.add(r15);
    L26:
        if ((!r15.e().H(r9)) == false) goto L9;
    L27:
        r14 = r14.f6643w;
        goto L13
    L28:
        return;
    L7:
        r12.b(r13);
        goto L9
    L30:
        throw new IllegalStateException("Check failed.".toString());
    }

    public final void a() {
        if (this.f4332f == true) goto L6;
        this.f4332f = true;
        j0 r8 = new j0(12, this);
        ((AndroidComposeView) this.f4327a).B(r8);
        return;
    }
}
