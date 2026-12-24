package s;

import java.util.concurrent.CancellationException;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends e7.h implements i7.e {
    public final /* synthetic */ c0.s2 A;
    public final /* synthetic */ c0.s2 B;
    public final /* synthetic */ r0 C;
    public final /* synthetic */ u7.g D;
    public final /* synthetic */ boolean E;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c1.c f8096t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public u7.g f8097u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public s7.y f8098v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f8099w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f8100x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public /* synthetic */ Object f8101y;
    public final /* synthetic */ s7.y z;

    public h0(s7.y r8, c0.s2 r9, c0.s2 r10, r0 r11, u7.g r12, boolean r13, c7.e r14) {
        this.z = r8;
        this.A = r9;
        this.B = r10;
        this.C = r11;
        this.D = r12;
        this.E = r13;
        super(r14);
    }

    @Override // e7.a
    public final c7.e create(Object r10, c7.e r11) {
        h0 r8 = new h0(this.z, this.A, this.B, this.C, this.D, this.E, r11);
        r8.f8101y = r10;
        return r8;
    }

    @Override // i7.e
    public final Object invoke(Object r8, Object r9) {
        return ((h0) create((b1.c0) r8, (c7.e) r9)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00b8 -> B:80:0x00c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x012d -> B:48:0x00fa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0139 -> B:66:0x0131). Please report as a decompilation issue!!! */
    @Override // e7.a
    public final Object invokeSuspend(Object r21) {
        d7.a r8 = d7.a.f4017s;
        int r9 = this.f8100x;
        m r10 = m.f8168c;
        int r11 = 2;
        if (r9 == 0) goto L16;
        if (r9 == 1) goto L15;
        if (r9 != 2) goto L14;
        boolean r12 = this.f8099w;
        s7.y r13 = this.f8098v;
        u7.g r14 = this.f8097u;
        c1.c r15 = this.f8096t;
        b1.c0 r16 = (b1.c0) this.f8101y;
        c6.w(r21);     // Catch: Throwable -> L9 CancellationException -> L11
        h0 r17 = this;
        u7.g r18 = r14;
        Object r19 = r21;
    L80:
        if (((Boolean) r19).booleanValue() == false) goto L46;
        long r20 = a6.b.d(r15.f2688a.b(), r15.f2689b.b());
        if (r12 == false) goto L44;
        float r22 = -1.0f;
    L45:
        Object r23 = new p(a6.b.d(w1.l.b(r20) * r22, w1.l.c(r20) * r22));
    L47:
        r18.k(r23);
    L48:
        b1.c0 r24 = r16;
        h0 r110 = r17;
    L66:
        r11 = 2;
    L18:
        if (j7.v.k(r110.z) == false) goto L72;
        c1.c r111 = new c1.c();
        c0.s2 r25 = r110.A;
        c0.s2 r26 = r110.B;
        r0 r112 = r110.C;
        r110.f8101y = r24;
        r110.f8096t = r111;
        r110.f8097u = null;
        r110.f8098v = null;
        r110.f8100x = 1;
        Object r27 = j7.h.e(r24, r25, r26, r111, r112, r110);
        if (r27 != r8) goto L22;
        return r8;
    L22:
        d7.a r113 = r8;
        r17 = r110;
        b1.c0 r28 = r24;
        c1.c r29 = r111;
    L23:
        y6.e r30 = (y6.e) r27;
        if (r30 == null) goto L70;
        u7.g r114 = r17.D;
        boolean r115 = r17.E;
        r0 r116 = r17.C;
        s7.y r31 = r17.z;
    L61:
        CancellationException e9 = e;
        r13 = r31;
        u7.g r117 = r114;
        h0 r118 = r17;
        d7.a r32 = r113;
    L56:
        r16 = r28;
        r8 = r32;
        r14 = r117;
        r17 = r118;
    L64:
        if (j7.v.k(r13) == false) goto L67;
        r14.k(r10);
        goto L48
    L67:
        throw e9;     // Catch: Throwable -> L9
    L57:
        th = th;
        r117 = r114;
    L54:
        r14 = r117;
    L68:
        r14.k(r10);
        throw th;
    L78:
        b1.q r33 = (b1.q) r30.f10885s;     // Catch: Throwable -> L57 CancellationException -> L59
        long r34 = ((r0.c) r30.f10886t).f7787a;     // Catch: Throwable -> L57 CancellationException -> L61
        r17.f8101y = r28;     // Catch: Throwable -> L57 CancellationException -> L59
        r17.f8096t = r29;     // Catch: Throwable -> L57 CancellationException -> L61
        r17.f8097u = r114;     // Catch: Throwable -> L57 CancellationException -> L61
        r17.f8098v = r31;     // Catch: Throwable -> L57 CancellationException -> L61
        r17.f8099w = r115;     // Catch: Throwable -> L57 CancellationException -> L59
        r17.f8100x = r11;     // Catch: Throwable -> L57 CancellationException -> L59
        r13 = r31;
        r117 = r114;
        r118 = r17;
        r32 = r113;
        r19 = j7.h.f(r28, r33, r34, r29, r114, r115, r116, r118);     // Catch: Throwable -> L53 CancellationException -> L55
        if (r19 != r32) goto L38;
        return r32;
    L38:
        r15 = r29;
        r16 = r28;
        r8 = r32;
        r12 = r115;
        r18 = r117;
        r17 = r118;
        goto L80
    L55:
        e9 = e;
    L53:
        th = th;
        goto L54
    L59:
        e9 = e;
        r13 = r31;
        r16 = r28;
        r8 = r113;
        r14 = r114;
        goto L64
    L70:
        r24 = r28;
        r8 = r113;
        r110 = r17;
        goto L66
    L72:
        return y6.l.f10897a;
    L44:
        r22 = 1.0f;
        goto L45
    L46:
        r23 = r10;
        goto L47
    L51:
        e9 = e;
        r14 = r18;
    L49:
        th = th;
        r14 = r18;
    L9:
        th = th;
    L11:
        e9 = e;
        r17 = this;
        goto L64
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        r29 = this.f8096t;
        b1.c0 r35 = (b1.c0) this.f8101y;
        c6.w(r21);
        r17 = this;
        r113 = r8;
        r28 = r35;
        r27 = r21;
        goto L23
    L16:
        c6.w(r21);
        r24 = (b1.c0) this.f8101y;
        r110 = this;
        goto L18
    }
}
