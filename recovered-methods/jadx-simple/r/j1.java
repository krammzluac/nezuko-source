package r;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class j1 extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7620t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f7621u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ c7.j f7622v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ s7.y f7623w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ t.m f7624x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ c0.j1 f7625y;

    public j1(c7.j r8, s7.y r9, t.m r10, c0.j1 r11, c7.e r12) {
        this.f7622v = r8;
        this.f7623w = r9;
        this.f7624x = r10;
        this.f7625y = r11;
        super(r12);
    }

    @Override // e7.a
    public final c7.e create(Object r8, c7.e r9) {
        j1 r10 = new j1(this.f7622v, this.f7623w, this.f7624x, this.f7625y, r9);
        r10.f7621u = r8;
        return r10;
    }

    @Override // i7.e
    public final Object invoke(Object r8, Object r9) {
        return ((j1) create((b1.c0) r8, (c7.e) r9)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003a -> B:15:0x003f). Please report as a decompilation issue!!! */
    @Override // e7.a
    public final Object invokeSuspend(Object r13) {
        d7.a r8 = d7.a.f4017s;
        int r9 = this.f7620t;
        if (r9 == 0) goto L8;
        if (r9 != 1) goto L7;
        b1.c0 r10 = (b1.c0) this.f7621u;
        c6.w(r13);
        b1.c0 r11 = r10;
        d7.a r12 = r8;
        j1 r14 = this;
    L15:
        int r15 = ((b1.i) r13).f2200b;
        boolean r16 = v4.d.E(r15, 4);
        s7.y r17 = r14.f7623w;
        c0.j1 r18 = r14.f7625y;
        t.m r19 = r14.f7624x;
        if (r16 == false) goto L20;
        i7.e r110 = new h1(r19, r18, null);
    L18:
        j7.v.o(r17, null, 0, r110, 3);
    L22:
        j1 r111 = r14;
        r8 = r12;
        b1.c0 r20 = r11;
    L10:
        if (s7.z.F(r111.f7622v) == false) goto L24;
        r111.f7621u = r20;
        r111.f7620t = 1;
        Object r21 = r20.a(b1.j.f2202t, r111);
        if (r21 != r8) goto L14;
        return r8;
    L14:
        d7.a r112 = r8;
        r14 = r111;
        r13 = r21;
        r11 = r20;
        r12 = r112;
        goto L15
    L24:
        return y6.l.f10897a;
    L20:
        if (v4.d.E(r15, 5) == false) goto L22;
        r110 = new i1(r19, r18, null);
        goto L18
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        c6.w(r13);
        r20 = (b1.c0) this.f7621u;
        r111 = this;
        goto L10
    }
}
