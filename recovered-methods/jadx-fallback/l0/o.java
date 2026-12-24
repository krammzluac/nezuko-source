package l0;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g4.b f6210a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Object f6211b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static l0.m f6212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f6213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r2.f f6214e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.ArrayList f6215f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.ArrayList f6216g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReference f6217h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final l0.i f6218i = null;

    static {
            g4.b r0 = new g4.b
            r1 = 3
            r0.<init>(r1)
            l0.o.f6210a = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            l0.o.f6211b = r0
            l0.m r0 = l0.m.f6202w
            l0.o.f6212c = r0
            r1 = 1
            l0.o.f6213d = r1
            r2.f r1 = new r2.f
            r1.<init>()
            l0.o.f6214e = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            l0.o.f6215f = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            l0.o.f6216g = r1
            l0.b r1 = new l0.b
            int r2 = l0.o.f6213d
            int r3 = r2 + 1
            l0.o.f6213d = r3
            r1.<init>(r2, r0)
            l0.m r0 = l0.o.f6212c
            int r2 = r1.f6185b
            l0.m r0 = r0.h(r2)
            l0.o.f6212c = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>(r1)
            l0.o.f6217h = r0
            java.lang.Object r0 = r0.get()
            java.lang.String r1 = "currentGlobalSnapshot.get()"
            v4.d.l(r0, r1)
            l0.i r0 = (l0.i) r0
            l0.o.f6218i = r0
            return
    }

    public static final void a() {
            l0.n r0 = l0.n.f6207t
            f(r0)
            return
    }

    public static final i7.c b(i7.c r2, i7.c r3) {
            if (r2 == 0) goto L12
            if (r3 == 0) goto L12
            boolean r0 = v4.d.c(r2, r3)
            if (r0 != 0) goto L12
            l0.a r0 = new l0.a
            r1 = 3
            r0.<init>(r2, r3, r1)
            r2 = r0
            goto L15
        L12:
            if (r2 != 0) goto L15
            r2 = r3
        L15:
            return r2
    }

    public static final java.util.HashMap c(l0.c r10, l0.c r11, l0.m r12) {
            java.util.Set r0 = r11.u()
            int r10 = r10.d()
            r1 = 0
            if (r0 != 0) goto Lc
            goto L6d
        Lc:
            l0.m r2 = r11.e()
            int r3 = r11.d()
            l0.m r2 = r2.h(r3)
            l0.m r3 = r11.f6158h
            l0.m r2 = r2.g(r3)
            java.util.Iterator r0 = r0.iterator()
            r3 = r1
        L23:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L6c
            java.lang.Object r4 = r0.next()
            l0.e0 r4 = (l0.e0) r4
            l0.f0 r5 = r4.b()
            l0.f0 r6 = q(r5, r10, r12)
            if (r6 != 0) goto L3a
            goto L23
        L3a:
            l0.f0 r7 = q(r5, r10, r2)
            if (r7 != 0) goto L41
            goto L23
        L41:
            boolean r8 = v4.d.c(r6, r7)
            if (r8 != 0) goto L23
            int r8 = r11.d()
            l0.m r9 = r11.e()
            l0.f0 r5 = q(r5, r8, r9)
            if (r5 == 0) goto L68
            l0.f0 r4 = r4.f(r7, r6, r5)
            if (r4 == 0) goto L6d
            if (r3 != 0) goto L62
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
        L62:
            r5 = r3
            r3.put(r6, r4)
            r3 = r5
            goto L23
        L68:
            p()
            throw r1
        L6c:
            r1 = r3
        L6d:
            return r1
    }

    public static final void d(l0.i r1) {
            l0.m r0 = l0.o.f6212c
            int r1 = r1.d()
            boolean r1 = r0.f(r1)
            if (r1 == 0) goto Ld
            return
        Ld:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Snapshot is not open"
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public static final l0.m e(int r1, int r2, l0.m r3) {
            java.lang.String r0 = "<this>"
            v4.d.m(r3, r0)
        L5:
            if (r1 >= r2) goto Le
            l0.m r3 = r3.h(r1)
            int r1 = r1 + 1
            goto L5
        Le:
            return r3
    }

    public static final java.lang.Object f(i7.c r6) {
            l0.i r0 = l0.o.f6218i
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot"
            v4.d.k(r0, r1)
            l0.b r0 = (l0.b) r0
            java.lang.Object r0 = l0.o.f6211b
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicReference r1 = l0.o.f6217h     // Catch: java.lang.Throwable -> L62
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L62
            java.lang.String r2 = "currentGlobalSnapshot.get()"
            v4.d.l(r1, r2)     // Catch: java.lang.Throwable -> L62
            r2 = r1
            l0.i r2 = (l0.i) r2     // Catch: java.lang.Throwable -> L62
            java.lang.Object r6 = t(r2, r6)     // Catch: java.lang.Throwable -> L62
            monitor-exit(r0)
            r2 = r1
            l0.b r2 = (l0.b) r2
            java.util.Set r2 = r2.f6157g
            if (r2 == 0) goto L44
            monitor-enter(r0)
            java.util.ArrayList r3 = l0.o.f6215f     // Catch: java.lang.Throwable -> L41
            java.util.ArrayList r3 = z6.o.T0(r3)     // Catch: java.lang.Throwable -> L41
            monitor-exit(r0)
            int r0 = r3.size()
            r4 = 0
        L33:
            if (r4 >= r0) goto L44
            java.lang.Object r5 = r3.get(r4)
            i7.e r5 = (i7.e) r5
            r5.invoke(r2, r1)
            int r4 = r4 + 1
            goto L33
        L41:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        L44:
            java.lang.Object r0 = l0.o.f6211b
            monitor-enter(r0)
            if (r2 == 0) goto L60
            java.util.Iterator r1 = r2.iterator()     // Catch: java.lang.Throwable -> L5d
        L4d:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L5d
            if (r2 == 0) goto L60
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L5d
            l0.e0 r2 = (l0.e0) r2     // Catch: java.lang.Throwable -> L5d
            o(r2)     // Catch: java.lang.Throwable -> L5d
            goto L4d
        L5d:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        L60:
            monitor-exit(r0)
            return r6
        L62:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
    }

    public static final l0.i g(l0.i r8, i7.c r9, boolean r10) {
            boolean r0 = r8 instanceof l0.c
            if (r0 != 0) goto Ld
            if (r8 != 0) goto L7
            goto Ld
        L7:
            l0.j0 r0 = new l0.j0
            r0.<init>(r8, r9, r10)
            goto L20
        Ld:
            l0.i0 r7 = new l0.i0
            if (r0 == 0) goto L15
            l0.c r8 = (l0.c) r8
        L13:
            r2 = r8
            goto L17
        L15:
            r8 = 0
            goto L13
        L17:
            r4 = 0
            r5 = 0
            r1 = r7
            r3 = r9
            r6 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r0 = r7
        L20:
            return r0
    }

    public static final l0.f0 h(l0.f0 r3) {
            java.lang.String r0 = "r"
            v4.d.m(r3, r0)
            l0.i r0 = i()
            int r1 = r0.d()
            l0.m r0 = r0.e()
            l0.f0 r0 = q(r3, r1, r0)
            if (r0 != 0) goto L37
            java.lang.Object r0 = l0.o.f6211b
            monitor-enter(r0)
            l0.i r1 = i()     // Catch: java.lang.Throwable -> L34
            int r2 = r1.d()     // Catch: java.lang.Throwable -> L34
            l0.m r1 = r1.e()     // Catch: java.lang.Throwable -> L34
            l0.f0 r3 = q(r3, r2, r1)     // Catch: java.lang.Throwable -> L34
            monitor-exit(r0)
            if (r3 == 0) goto L2f
            r0 = r3
            goto L37
        L2f:
            p()
            r3 = 0
            throw r3
        L34:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        L37:
            return r0
    }

    public static final l0.i i() {
            g4.b r0 = l0.o.f6210a
            java.lang.Object r0 = r0.s()
            l0.i r0 = (l0.i) r0
            if (r0 != 0) goto L17
            java.util.concurrent.atomic.AtomicReference r0 = l0.o.f6217h
            java.lang.Object r0 = r0.get()
            java.lang.String r1 = "currentGlobalSnapshot.get()"
            v4.d.l(r0, r1)
            l0.i r0 = (l0.i) r0
        L17:
            return r0
    }

    public static final i7.c j(i7.c r1, i7.c r2, boolean r3) {
            if (r3 == 0) goto L3
            goto L4
        L3:
            r2 = 0
        L4:
            if (r1 == 0) goto L16
            if (r2 == 0) goto L16
            boolean r3 = v4.d.c(r1, r2)
            if (r3 != 0) goto L16
            l0.a r3 = new l0.a
            r0 = 2
            r3.<init>(r1, r2, r0)
            r1 = r3
            goto L19
        L16:
            if (r1 != 0) goto L19
            r1 = r2
        L19:
            return r1
    }

    public static final l0.f0 k(l0.f0 r12, l0.e0 r13) {
            java.lang.String r0 = "<this>"
            v4.d.m(r12, r0)
            java.lang.String r0 = "state"
            v4.d.m(r13, r0)
            l0.f0 r0 = r13.b()
            int r1 = l0.o.f6213d
            r2.f r2 = l0.o.f6214e
            int r3 = r2.f7841u
            r4 = 0
            if (r3 <= 0) goto L1d
            java.lang.Object r1 = r2.f7840t
            int[] r1 = (int[]) r1
            r1 = r1[r4]
        L1d:
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
            r5 = r3
        L21:
            if (r0 == 0) goto L63
            int r6 = r0.f6172a
            if (r6 != 0) goto L29
        L27:
            r3 = r0
            goto L63
        L29:
            if (r6 == 0) goto L60
            if (r6 > r1) goto L60
            int r6 = r6 + 0
            r7 = 0
            r9 = 1
            r11 = 64
            if (r6 < 0) goto L41
            if (r6 >= r11) goto L41
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L50
        L3f:
            r6 = 1
            goto L51
        L41:
            if (r6 < r11) goto L50
            r11 = 128(0x80, float:1.8E-43)
            if (r6 >= r11) goto L50
            int r6 = r6 + (-64)
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L50
            goto L3f
        L50:
            r6 = 0
        L51:
            if (r6 != 0) goto L60
            if (r5 != 0) goto L57
            r5 = r0
            goto L60
        L57:
            int r1 = r0.f6172a
            int r2 = r5.f6172a
            if (r1 >= r2) goto L5e
            goto L27
        L5e:
            r3 = r5
            goto L63
        L60:
            l0.f0 r0 = r0.f6173b
            goto L21
        L63:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == 0) goto L6b
            r3.f6172a = r0
            goto L7a
        L6b:
            l0.f0 r3 = r12.b()
            r3.f6172a = r0
            l0.f0 r12 = r13.b()
            r3.f6173b = r12
            r13.d(r3)
        L7a:
            return r3
    }

    public static final l0.f0 l(l0.f0 r1, l0.e0 r2, l0.i r3) {
            java.lang.String r0 = "<this>"
            v4.d.m(r1, r0)
            java.lang.String r0 = "state"
            v4.d.m(r2, r0)
            java.lang.Object r0 = l0.o.f6211b
            monitor-enter(r0)
            l0.f0 r2 = k(r1, r2)     // Catch: java.lang.Throwable -> L1c
            r2.a(r1)     // Catch: java.lang.Throwable -> L1c
            int r1 = r3.d()     // Catch: java.lang.Throwable -> L1c
            r2.f6172a = r1     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r0)
            return r2
        L1c:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public static final void m(l0.i r1, l0.e0 r2) {
            java.lang.String r0 = "state"
            v4.d.m(r2, r0)
            i7.c r1 = r1.h()
            if (r1 == 0) goto Le
            r1.invoke(r2)
        Le:
            return
    }

    public static final l0.f0 n(c0.m2 r2, l0.e0 r3, l0.i r4, c0.m2 r5) {
            java.lang.String r0 = "<this>"
            v4.d.m(r2, r0)
            java.lang.String r0 = "state"
            v4.d.m(r3, r0)
            boolean r0 = r4.g()
            if (r0 == 0) goto L13
            r4.m(r3)
        L13:
            int r0 = r4.d()
            int r1 = r5.f6172a
            if (r1 != r0) goto L1c
            return r5
        L1c:
            java.lang.Object r5 = l0.o.f6211b
            monitor-enter(r5)
            l0.f0 r2 = k(r2, r3)     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r5)
            r2.f6172a = r0
            r4.m(r3)
            return r2
        L2a:
            r2 = move-exception
            monitor-exit(r5)
            throw r2
    }

    public static final boolean o(l0.e0 r7) {
            l0.f0 r7 = r7.b()
            int r0 = l0.o.f6213d
            r2.f r1 = l0.o.f6214e
            int r2 = r1.f7841u
            r3 = 0
            if (r2 <= 0) goto L13
            java.lang.Object r0 = r1.f7840t
            int[] r0 = (int[]) r0
            r0 = r0[r3]
        L13:
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r4 = 0
        L17:
            if (r7 == 0) goto L37
            int r5 = r7.f6172a
            if (r5 == 0) goto L34
            if (r5 > r0) goto L32
            if (r2 != 0) goto L23
            r2 = r7
            goto L34
        L23:
            int r6 = r2.f6172a
            if (r5 >= r6) goto L2a
            r5 = r2
            r2 = r7
            goto L2b
        L2a:
            r5 = r7
        L2b:
            r2.f6172a = r3
            r2.a(r5)
            r2 = r5
            goto L34
        L32:
            int r4 = r4 + 1
        L34:
            l0.f0 r7 = r7.f6173b
            goto L17
        L37:
            if (r4 >= r1) goto L3a
            r3 = 1
        L3a:
            return r3
    }

    public static final void p() {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static final l0.f0 q(l0.f0 r4, int r5, l0.m r6) {
            r0 = 0
            r1 = r0
        L2:
            if (r4 == 0) goto L1d
            int r2 = r4.f6172a
            if (r2 == 0) goto L1a
            if (r2 > r5) goto L1a
            boolean r2 = r6.f(r2)
            if (r2 != 0) goto L1a
            if (r1 != 0) goto L13
            goto L19
        L13:
            int r2 = r1.f6172a
            int r3 = r4.f6172a
            if (r2 >= r3) goto L1a
        L19:
            r1 = r4
        L1a:
            l0.f0 r4 = r4.f6173b
            goto L2
        L1d:
            if (r1 == 0) goto L20
            return r1
        L20:
            return r0
    }

    public static final l0.f0 r(l0.f0 r2, l0.e0 r3) {
            java.lang.String r0 = "<this>"
            v4.d.m(r2, r0)
            java.lang.String r0 = "state"
            v4.d.m(r3, r0)
            l0.i r0 = i()
            i7.c r1 = r0.f()
            if (r1 == 0) goto L17
            r1.invoke(r3)
        L17:
            int r1 = r0.d()
            l0.m r0 = r0.e()
            l0.f0 r2 = q(r2, r1, r0)
            if (r2 != 0) goto L4e
            java.lang.Object r2 = l0.o.f6211b
            monitor-enter(r2)
            l0.i r0 = i()     // Catch: java.lang.Throwable -> L4b
            l0.f0 r3 = r3.b()     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$7"
            v4.d.k(r3, r1)     // Catch: java.lang.Throwable -> L4b
            int r1 = r0.d()     // Catch: java.lang.Throwable -> L4b
            l0.m r0 = r0.e()     // Catch: java.lang.Throwable -> L4b
            l0.f0 r3 = q(r3, r1, r0)     // Catch: java.lang.Throwable -> L4b
            if (r3 == 0) goto L46
            monitor-exit(r2)
            r2 = r3
            goto L4e
        L46:
            p()     // Catch: java.lang.Throwable -> L4b
            r3 = 0
            throw r3     // Catch: java.lang.Throwable -> L4b
        L4b:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        L4e:
            return r2
    }

    public static final void s(int r8) {
            r2.f r0 = l0.o.f6214e
            java.lang.Cloneable r1 = r0.f7844x
            int[] r1 = (int[]) r1
            r1 = r1[r8]
            int r2 = r0.f7841u
            int r2 = r2 + (-1)
            r0.h(r1, r2)
            int r2 = r0.f7841u
            int r2 = r2 + (-1)
            r0.f7841u = r2
            java.lang.Object r2 = r0.f7840t
            int[] r2 = (int[]) r2
            r3 = r2[r1]
            r4 = r1
        L1c:
            if (r4 <= 0) goto L2d
            int r5 = r4 + 1
            int r5 = r5 >> 1
            int r5 = r5 + (-1)
            r6 = r2[r5]
            if (r6 <= r3) goto L2d
            r0.h(r5, r4)
            r4 = r5
            goto L1c
        L2d:
            java.lang.Object r2 = r0.f7840t
            int[] r2 = (int[]) r2
            int r3 = r0.f7841u
            int r3 = r3 >> 1
        L35:
            if (r1 >= r3) goto L5b
            int r4 = r1 + 1
            int r4 = r4 << 1
            int r5 = r4 + (-1)
            int r6 = r0.f7841u
            if (r4 >= r6) goto L50
            r6 = r2[r4]
            r7 = r2[r5]
            if (r6 >= r7) goto L50
            r5 = r2[r1]
            if (r6 >= r5) goto L5b
            r0.h(r4, r1)
            r1 = r4
            goto L35
        L50:
            r4 = r2[r5]
            r6 = r2[r1]
            if (r4 >= r6) goto L5b
            r0.h(r5, r1)
            r1 = r5
            goto L35
        L5b:
            java.lang.Cloneable r1 = r0.f7844x
            int[] r1 = (int[]) r1
            int r2 = r0.f7842v
            r1[r8] = r2
            r0.f7842v = r8
            return
    }

    public static final java.lang.Object t(l0.i r5, i7.c r6) {
            l0.m r0 = l0.o.f6212c
            int r1 = r5.d()
            l0.m r0 = r0.d(r1)
            java.lang.Object r6 = r6.invoke(r0)
            java.lang.Object r0 = l0.o.f6211b
            monitor-enter(r0)
            int r1 = l0.o.f6213d     // Catch: java.lang.Throwable -> L3a
            int r2 = r1 + 1
            l0.o.f6213d = r2     // Catch: java.lang.Throwable -> L3a
            l0.m r2 = l0.o.f6212c     // Catch: java.lang.Throwable -> L3a
            int r3 = r5.d()     // Catch: java.lang.Throwable -> L3a
            l0.m r2 = r2.d(r3)     // Catch: java.lang.Throwable -> L3a
            l0.o.f6212c = r2     // Catch: java.lang.Throwable -> L3a
            java.util.concurrent.atomic.AtomicReference r3 = l0.o.f6217h     // Catch: java.lang.Throwable -> L3a
            l0.b r4 = new l0.b     // Catch: java.lang.Throwable -> L3a
            r4.<init>(r1, r2)     // Catch: java.lang.Throwable -> L3a
            r3.set(r4)     // Catch: java.lang.Throwable -> L3a
            r5.c()     // Catch: java.lang.Throwable -> L3a
            l0.m r5 = l0.o.f6212c     // Catch: java.lang.Throwable -> L3a
            l0.m r5 = r5.h(r1)     // Catch: java.lang.Throwable -> L3a
            l0.o.f6212c = r5     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r0)
            return r6
        L3a:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
    }

    public static final l0.f0 u(l0.f0 r2, l0.e0 r3, l0.i r4) {
            java.lang.String r0 = "state"
            v4.d.m(r3, r0)
            boolean r0 = r4.g()
            if (r0 == 0) goto Le
            r4.m(r3)
        Le:
            int r0 = r4.d()
            l0.m r1 = r4.e()
            l0.f0 r2 = q(r2, r0, r1)
            if (r2 == 0) goto L2d
            int r0 = r2.f6172a
            int r1 = r4.d()
            if (r0 != r1) goto L25
            return r2
        L25:
            l0.f0 r2 = l(r2, r3, r4)
            r4.m(r3)
            return r2
        L2d:
            p()
            r2 = 0
            throw r2
    }
}
