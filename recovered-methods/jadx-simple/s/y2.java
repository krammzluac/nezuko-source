package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class y2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q.n f8336e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q.m1 f8337f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f8338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q.n f8339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8341d;

    static {
        f8336e = new q.n(0.0f);
        q.q r8 = null;
        q.m0 r9 = i8.d.Y(0.0f, null, 7);
        q.g1 r10 = q.h1.f7191a;
        v4.d.m(r10, "converter");
        Object r11 = r9.f7250c;
        if (r11 == null) goto L6;
        r8 = (q.q) r10.f7187a.invoke(r11);
    L6:
        f8337f = new q.m1(r9.f7248a, r9.f7249b, r8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [c0.h1] */
    /* JADX WARN: Type inference failed for: r15v2, types: [c0.h1] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [s.y2] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [c7.e, s.x2] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [s.y2] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [c7.e, s.x2] */
    /* JADX WARN: Type inference failed for: r4v4, types: [c7.e, s.x2] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b3 -> B:56:0x00b6). Please report as a decompilation issue!!! */
    public final Object a(p.v r18, r.j0 r19, c7.e r20) {
        if ((r20 instanceof x2) == false) goto L7;
        x2 r8 = (x2) r20;
        int r9 = r8.f8323y;
        if ((r9 & Integer.MIN_VALUE) == 0) goto L7;
        r8.f8323y = r9 - Integer.MIN_VALUE;
        ?? r10 = r8;
    L8:
        Object r11 = r10.f8321w;
        d7.a r12 = d7.a.f4017s;
        int r13 = r10.f8323y;
        q.n r14 = f8336e;
        if (r13 == 0) goto L24;
        if (r13 == 1) goto L19;
        if (r13 != 2) goto L18;
        i7.a r15 = (i7.a) r10.f8318t;
        y2 r16 = r10.f8317s;
        c6.w(r11);     // Catch: Throwable -> L15
        r10 = r16;
    L47:
        r15.invoke();     // Catch: Throwable -> L15
        ?? r17 = r10;
    L48:
        r17.f8338a = Long.MIN_VALUE;
        r17.f8339b = r14;
        r17.f8340c = false;
        return y6.l.f10897a;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        float r21 = r10.f8320v;
        i7.a r110 = r10.f8319u;
        i7.c r111 = (i7.c) r10.f8318t;
        y2 r112 = r10.f8317s;
        c6.w(r11);     // Catch: Throwable -> L22
        i7.c r22 = r111;
        float r113 = r21;
        ?? r23 = r10;
        i7.a r24 = r110;
        d7.a r114 = r12;
        y2 r25 = r112;
    L56:
        r24.invoke();     // Catch: Throwable -> L50
        ?? r26 = r23;
        ?? r27 = r23;
        if (r113 == 0.0f) goto L33;
    L31:
        r27 = r26;
        if (Math.abs(r25.f8341d) < 0.01f) goto L33;
        r.n r115 = new r.n(r25, r113, r22);     // Catch: Throwable -> L50
        r26.f8317s = r25;     // Catch: Throwable -> L50
        r26.f8318t = r22;     // Catch: Throwable -> L50
        r26.f8319u = r24;     // Catch: Throwable -> L50
        r26.f8320v = r113;     // Catch: Throwable -> L50
        r26.f8323y = 1;     // Catch: Throwable -> L50
        Object r116 = c0.e0.v(r26.getContext()).G(r115, r26);     // Catch: Throwable -> L50
        r23 = r26;
        if (r116 != r114) goto L56;
        return r114;
    L33:
        y2 r117 = r25;
        r15 = r24;
        y2 r28 = r117;
        if (Math.abs(r28.f8341d) != 0.0f) goto L44;
        r17 = r28;
        goto L48
    L44:
        r.p r29 = new r.p(r28, 6, r22);     // Catch: Throwable -> L15
        r27.f8317s = r28;     // Catch: Throwable -> L15
        r27.f8318t = r15;     // Catch: Throwable -> L15
        r27.f8319u = null;     // Catch: Throwable -> L15
        r27.f8323y = 2;     // Catch: Throwable -> L15
        r10 = r28;
        if (c0.e0.v(r27.getContext()).G(r29, r27) != r114) goto L47;
        return r114;
    L50:
        th = th;
        r10 = r25;
    L52:
        r10.f8338a = Long.MIN_VALUE;
        r10.f8339b = r14;
        r10.f8340c = false;
        throw th;
    L22:
        th = th;
        r10 = r112;
        goto L52
    L24:
        c6.w(r11);
        if ((!this.f8340c) == false) goto L55;
        n0.p r30 = (n0.p) r10.getContext().f(n0.a.A);
        if (r30 == null) goto L29;
        float r31 = r30.t();
    L30:
        this.f8340c = true;
        r113 = r31;
        r26 = r10;
        r114 = r12;
        r22 = r18;
        r24 = r19;
        r25 = this;
        goto L31
    L29:
        r31 = 1.0f;
        goto L30
    L55:
        throw new IllegalStateException("Check failed.".toString());
    L15:
        th = th;
    L7:
        r10 = new x2(this, r20);
        goto L8
    }
}
