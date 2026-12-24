package l0;

import c0.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g4.b f6210a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f6211b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static m f6212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f6213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r2.f f6214e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ArrayList f6215f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ArrayList f6216g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicReference f6217h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i f6218i = null;

    static {
        f6210a = new g4.b(3);
        f6211b = new Object();
        m r8 = m.f6202w;
        f6212c = r8;
        f6213d = 1;
        f6214e = new r2.f();
        f6215f = new ArrayList();
        f6216g = new ArrayList();
        int r9 = f6213d;
        f6213d = r9 + 1;
        b r10 = new b(r9, r8);
        f6212c = f6212c.h(r10.f6185b);
        AtomicReference r11 = new AtomicReference(r10);
        f6217h = r11;
        Object r12 = r11.get();
        v4.d.l(r12, "currentGlobalSnapshot.get()");
        f6218i = (i) r12;
    }

    public static final void a() {
        f(n.f6207t);
    }

    public static final i7.c b(i7.c r8, i7.c r9) {
        if (r8 == null) goto L7;
        if (r9 == null) goto L7;
        if (v4.d.c(r8, r9) == true) goto L7;
        return new a(r8, r9, 3);
    L7:
        if (r8 == null) goto L9;
        return r8;
    L9:
        return r9;
    }

    public static final HashMap c(c r10, c r11, m r12) {
        Set r8 = r11.u();
        int r13 = r10.d();
        if (r8 == null) goto L38;
        m r9 = r11.e().h(r11.d()).g(r11.f6158h);
        Iterator r14 = r8.iterator();
        HashMap r15 = null;
    L7:
        if (r14.hasNext() == false) goto L26;
        e0 r16 = (e0) r14.next();
        f0 r17 = r16.b();
        f0 r18 = q(r17, r13, r12);
        if (r18 == null) goto L7;
        f0 r19 = q(r17, r13, r9);
        if (r19 == null) goto L7;
        if (v4.d.c(r18, r19) == true) goto L7;
        f0 r20 = q(r17, r11.d(), r11.e());
        if (r20 == null) goto L23;
        f0 r21 = r16.f(r19, r18, r20);
        if (r21 == null) goto L39;
        if (r15 != null) goto L22;
        r15 = new HashMap();
    L22:
        r15.put(r18, r21);
        r15 = r15;
        goto L7
    L39:
        return null;
    L23:
        p();
        throw null;
    L26:
        return r15;
    L38:
        return null;
    }

    public static final void d(i r8) {
        if (f6212c.f(r8.d()) == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Snapshot is not open".toString());
    }

    public static final m e(int r8, int r9, m r10) {
        v4.d.m(r10, "<this>");
    L3:
        if (r8 >= r9) goto L5;
        r10 = r10.h(r8);
        r8 = r8 + 1;
        goto L3
    L5:
        return r10;
    }

    public static final Object f(i7.c r8) {
        i r9 = f6218i;
        v4.d.k(r9, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        b r10 = (b) r9;
        Object r11 = f6211b;
        monitor-enter(r11);
        Object r12 = f6217h.get();     // Catch: Throwable -> L30
        v4.d.l(r12, "currentGlobalSnapshot.get()");     // Catch: Throwable -> L30
        Object r13 = t((i) r12, r8);     // Catch: Throwable -> L30
        monitor-exit(r11);
        Set r14 = ((b) r12).f6157g;
        if (r14 == null) goto L17;
        monitor-enter(r11);
        ArrayList r15 = z6.o.T0(f6215f);     // Catch: Throwable -> L14
        monitor-exit(r11);
        int r16 = r15.size();
        int r17 = 0;
    L12:
        if (r17 >= r16) goto L17;
        ((i7.e) r15.get(r17)).invoke(r14, r12);
        r17 = r17 + 1;
    L14:
        th = move-exception;
        throw th;
    L17:
        Object r18 = f6211b;
        monitor-enter(r18);
        if (r14 != null) goto L37;
    L28:
        monitor-exit(r18);
        return r13;
    L37:
        Iterator r19 = r14.iterator();     // Catch: Throwable -> L25
    L22:
        if (r19.hasNext() == false) goto L28;
        o((e0) r19.next());     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    L30:
        th = move-exception;
        throw th;
    }

    public static final i g(i r8, i7.c r9, boolean r10) {
        boolean r11 = r8 instanceof c;
        if (r11 == true) goto L8;
        if (r8 == null) goto L8;
        return new j0(r8, r9, r10);
    L8:
        if (r11 == false) goto L11;
        c r12 = (c) r8;
    L13:
        return new i0(r12, r9, null, false, r10);
    L11:
        r12 = null;
        goto L13
    }

    public static final f0 h(f0 r8) {
        v4.d.m(r8, "r");
        i r9 = i();
        f0 r10 = q(r8, r9.d(), r9.e());
        if (r10 != null) goto L15;
        Object r11 = f6211b;
        monitor-enter(r11);
        i r12 = i();     // Catch: Throwable -> L12
        f0 r13 = q(r8, r12.d(), r12.e());     // Catch: Throwable -> L12
        monitor-exit(r11);
        if (r13 != null) goto L18;
        p();
        throw null;
    L18:
        return r13;
    L12:
        th = move-exception;
        throw th;
    L15:
        return r10;
    }

    public static final i i() {
        i r8 = (i) f6210a.s();
        if (r8 != null) goto L6;
        Object r9 = f6217h.get();
        v4.d.l(r9, "currentGlobalSnapshot.get()");
        return (i) r9;
    L6:
        return r8;
    }

    public static final i7.c j(i7.c r8, i7.c r9, boolean r10) {
        if (r10 == true) goto L5;
        r9 = null;
    L5:
        if (r8 == null) goto L10;
        if (r9 == null) goto L10;
        if (v4.d.c(r8, r9) == true) goto L10;
        return new a(r8, r9, 2);
    L10:
        if (r8 == null) goto L12;
        return r8;
    L12:
        return r9;
    }

    public static final f0 k(f0 r12, e0 r13) {
        v4.d.m(r12, "<this>");
        v4.d.m(r13, "state");
        f0 r8 = r13.b();
        int r9 = f6213d;
        r2.f r10 = f6214e;
        if (r10.f7841u <= 0) goto L5;
        r9 = ((int[]) r10.f7840t)[0];
    L5:
        int r11 = r9 - 1;
        f0 r14 = null;
        f0 r15 = null;
    L6:
        if (r8 == null) goto L34;
        int r16 = r8.f6172a;
        if (r16 == 0) goto L9;
        if (r16 == 0) goto L32;
        if (r16 > r11) goto L32;
        int r17 = r16 + 0;
        if (r17 < 0) goto L18;
        if (r17 >= 64) goto L18;
        if (((1 << r17) & 0) == 0) goto L24;
    L17:
        boolean r18 = true;
    L25:
        if (r18 == true) goto L32;
        if (r15 != null) goto L29;
        r15 = r8;
        goto L32
    L29:
        if (r8.f6172a < r15.f6172a) goto L9;
        r14 = r15;
    L24:
        r18 = false;
    L18:
        if (r17 < 64) goto L24;
        if (r17 >= 128) goto L24;
        if (((1 << (r17 - 64)) & 0) == 0) goto L24;
    L32:
        r8 = r8.f6173b;
    L9:
        r14 = r8;
    L34:
        if (r14 == null) goto L36;
        r14.f6172a = Integer.MAX_VALUE;
        return r14;
    L36:
        f0 r19 = r12.b();
        r19.f6172a = Integer.MAX_VALUE;
        r19.f6173b = r13.b();
        r13.d(r19);
        return r19;
    }

    public static final f0 l(f0 r8, e0 r9, i r10) {
        v4.d.m(r8, "<this>");
        v4.d.m(r9, "state");
        Object r11 = f6211b;
        monitor-enter(r11);
        f0 r12 = k(r8, r9);     // Catch: Throwable -> L7
        r12.a(r8);     // Catch: Throwable -> L7
        r12.f6172a = r10.d();     // Catch: Throwable -> L7
        monitor-exit(r11);
        return r12;
    L7:
        th = move-exception;
        throw th;
    }

    public static final void m(i r8, e0 r9) {
        v4.d.m(r9, "state");
        i7.c r10 = r8.h();
        if (r10 == null) goto L6;
        r10.invoke(r9);
        return;
    }

    public static final f0 n(m2 r8, e0 r9, i r10, m2 r11) {
        v4.d.m(r8, "<this>");
        v4.d.m(r9, "state");
        if (r10.g() == false) goto L5;
        r10.m(r9);
    L5:
        int r12 = r10.d();
        if (r11.f6172a != r12) goto L8;
        return r11;
    L8:
        Object r13 = f6211b;
        monitor-enter(r13);
        f0 r14 = k(r8, r9);     // Catch: Throwable -> L14
        monitor-exit(r13);
        r14.f6172a = r12;
        r10.m(r9);
        return r14;
    L14:
        th = move-exception;
        throw th;
    }

    public static final boolean o(e0 r8) {
        f0 r9 = r8.b();
        int r10 = f6213d;
        r2.f r11 = f6214e;
        if (r11.f7841u <= 0) goto L5;
        r10 = ((int[]) r11.f7840t)[0];
    L5:
        int r12 = r10 - 1;
        f0 r13 = null;
        int r14 = 0;
    L6:
        if (r9 == null) goto L19;
        int r15 = r9.f6172a;
        if (r15 == 0) goto L18;
        if (r15 > r12) goto L17;
        if (r13 != null) goto L13;
        r13 = r9;
        goto L18
    L13:
        if (r15 >= r13.f6172a) goto L15;
        f0 r16 = r13;
        r13 = r9;
    L16:
        r13.f6172a = 0;
        r13.a(r16);
        r13 = r16;
        goto L18
    L15:
        r16 = r9;
        goto L16
    L17:
        r14 = r14 + 1;
    L18:
        r9 = r9.f6173b;
        goto L6
    L19:
        if (r14 >= 1) goto L27;
        return true;
    L27:
        return false;
    }

    public static final void p() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
    }

    public static final f0 q(f0 r8, int r9, m r10) {
        f0 r11 = null;
    L3:
        if (r8 == null) goto L15;
        int r12 = r8.f6172a;
        if (r12 == 0) goto L14;
        if (r12 > r9) goto L14;
        if (r10.f(r12) == true) goto L14;
        if (r11 != null) goto L12;
    L13:
        r11 = r8;
        goto L14
    L12:
        if (r11.f6172a < r8.f6172a) goto L13;
    L14:
        r8 = r8.f6173b;
        goto L3
    L15:
        if (r11 == null) goto L17;
        return r11;
    L17:
        return null;
    }

    public static final f0 r(f0 r8, e0 r9) {
        v4.d.m(r8, "<this>");
        v4.d.m(r9, "state");
        i r10 = i();
        i7.c r11 = r10.f();
        if (r11 == null) goto L5;
        r11.invoke(r9);
    L5:
        f0 r12 = q(r8, r10.d(), r10.e());
        if (r12 != null) goto L18;
        Object r13 = f6211b;
        monitor-enter(r13);
        i r14 = i();     // Catch: Throwable -> L15
        f0 r15 = r9.b();     // Catch: Throwable -> L15
        v4.d.k(r15, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$7");     // Catch: Throwable -> L15
        f0 r16 = q(r15, r14.d(), r14.e());     // Catch: Throwable -> L15
        if (r16 == null) goto L13;
        monitor-exit(r13);
        return r16;
    L13:
        p();     // Catch: Throwable -> L15
        throw null;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L18:
        return r12;
    }

    public static final void s(int r8) {
        r2.f r9 = f6214e;
        int r10 = ((int[]) r9.f7844x)[r8];
        r9.h(r10, r9.f7841u - 1);
        r9.f7841u--;
        int[] r11 = (int[]) r9.f7840t;
        int r12 = r11[r10];
        int r13 = r10;
    L3:
        if (r13 <= 0) goto L7;
        int r14 = ((r13 + 1) >> 1) - 1;
        if (r11[r14] <= r12) goto L7;
        r9.h(r14, r13);
        r13 = r14;
    L7:
        int[] r15 = (int[]) r9.f7840t;
        int r16 = r9.f7841u >> 1;
    L8:
        if (r10 >= r16) goto L19;
        int r17 = (r10 + 1) << 1;
        int r18 = r17 - 1;
        if (r17 >= r9.f7841u) goto L17;
        int r19 = r15[r17];
        if (r19 >= r15[r18]) goto L17;
        if (r19 >= r15[r10]) goto L19;
        r9.h(r17, r10);
        r10 = r17;
    L17:
        if (r15[r18] >= r15[r10]) goto L19;
        r9.h(r18, r10);
        r10 = r18;
    L19:
        ((int[]) r9.f7844x)[r8] = r9.f7842v;
        r9.f7842v = r8;
    }

    public static final Object t(i r8, i7.c r9) {
        Object r10 = r9.invoke(f6212c.d(r8.d()));
        Object r11 = f6211b;
        monitor-enter(r11);
        int r12 = f6213d;     // Catch: Throwable -> L7
        f6213d = r12 + 1;     // Catch: Throwable -> L7
        m r13 = f6212c.d(r8.d());     // Catch: Throwable -> L7
        f6212c = r13;     // Catch: Throwable -> L7
        f6217h.set(new b(r12, r13));     // Catch: Throwable -> L7
        r8.c();     // Catch: Throwable -> L7
        f6212c = f6212c.h(r12);     // Catch: Throwable -> L7
        monitor-exit(r11);
        return r10;
    L7:
        th = move-exception;
        throw th;
    }

    public static final f0 u(f0 r8, e0 r9, i r10) {
        v4.d.m(r9, "state");
        if (r10.g() == false) goto L5;
        r10.m(r9);
    L5:
        f0 r11 = q(r8, r10.d(), r10.e());
        if (r11 != null) goto L8;
        p();
        throw null;
    L8:
        if (r11.f6172a != r10.d()) goto L10;
        return r11;
    L10:
        f0 r12 = l(r11, r9, r10);
        r10.m(r9);
        return r12;
    }
}
