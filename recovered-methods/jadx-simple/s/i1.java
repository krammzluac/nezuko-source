package s;

import java.util.List;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8117t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f8118u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ y0 f8119v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ c0.s2 f8120w;

    public i1(y0 r8, c0.s2 r9, c7.e r10) {
        this.f8119v = r8;
        this.f8120w = r9;
        super(r10);
    }

    @Override // e7.a
    public final c7.e create(Object r8, c7.e r9) {
        i1 r10 = new i1(this.f8119v, this.f8120w, r9);
        r10.f8118u = r8;
        return r10;
    }

    @Override // i7.e
    public final Object invoke(Object r8, Object r9) {
        return ((i1) create((b1.c0) r8, (c7.e) r9)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0030 -> B:13:0x0035). Please report as a decompilation issue!!! */
    @Override // e7.a
    public final Object invokeSuspend(Object r13) {
        d7.a r8 = d7.a.f4017s;
        int r9 = this.f8117t;
        if (r9 == 0) goto L8;
        if (r9 != 1) goto L7;
        b1.c0 r10 = (b1.c0) this.f8118u;
        c6.w(r13);
        b1.c0 r11 = r10;
        d7.a r12 = r8;
        i1 r14 = this;
    L13:
        b1.i r15 = (b1.i) r13;
        List r16 = r15.f2199a;
        int r17 = r16.size();
        int r18 = 0;
        int r19 = 0;
    L14:
        if (r19 >= r17) goto L19;
        if ((!((b1.q) r16.get(r19)).b()) == false) goto L29;
        r19 = r19 + 1;
    L29:
        i1 r110 = r14;
        r8 = r12;
        b1.c0 r20 = r11;
    L9:
        r110.f8118u = r20;
        r110.f8117t = 1;
        Object r21 = q1.a(r20, r110);
        if (r21 != r8) goto L12;
        return r8;
    L12:
        d7.a r111 = r8;
        r14 = r110;
        r13 = r21;
        r11 = r20;
        r12 = r111;
        goto L13
    L19:
        long r22 = r11.f2159x.z;
        ((a) r14.f8119v).getClass();
        v4.d.m(r11, "$this$calculateMouseWheelScroll");
        r0.c r23 = new r0.c(r0.c.f7783b);
        List r112 = r15.f2199a;
        int r24 = r112.size();
        int r25 = 0;
    L20:
        long r26 = r23.f7787a;
        if (r25 >= r24) goto L23;
        r0.c r27 = new r0.c(r0.c.f(r26, ((b1.q) r112.get(r25)).f2222i));
        r25 = r25 + 1;
        r23 = r27;
        goto L20
    L23:
        long r28 = r0.c.g(-r11.r(64), r26);
        x1 r29 = (x1) r14.f8120w.getValue();
        if (r29.f8313d.b(r29.d(r29.e(r28))) == 0.0f) goto L29;
        int r30 = r112.size();
    L27:
        if (r18 >= r30) goto L29;
        ((b1.q) r112.get(r18)).a();
        r18 = r18 + 1;
        goto L27
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        c6.w(r13);
        r20 = (b1.c0) this.f8118u;
        r110 = this;
        goto L9
    }
}
