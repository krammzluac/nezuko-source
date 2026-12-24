package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class z1 extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f8352t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8353u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public /* synthetic */ Object f8354v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ b1.q f8355w;

    public z1(b1.q r8, c7.e r9) {
        this.f8355w = r8;
        super(r9);
    }

    @Override // e7.a
    public final c7.e create(Object r8, c7.e r9) {
        z1 r10 = new z1(this.f8355w, r9);
        r10.f8354v = r8;
        return r10;
    }

    @Override // i7.e
    public final Object invoke(Object r8, Object r9) {
        return ((z1) create((b1.c0) r8, (c7.e) r9)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0045 -> B:13:0x004b). Please report as a decompilation issue!!! */
    @Override // e7.a
    public final Object invokeSuspend(Object r11) {
        d7.a r8 = d7.a.f4017s;
        int r9 = this.f8353u;
        if (r9 == 0) goto L8;
        if (r9 != 1) goto L7;
        long r10 = this.f8352t;
        b1.c0 r12 = (b1.c0) this.f8354v;
        c6.w(r11);
        long r13 = r10;
        b1.c0 r14 = r12;
        d7.a r15 = r8;
        z1 r16 = this;
    L13:
        b1.q r17 = (b1.q) r11;
        if (r17.f2215b < r13) goto L16;
        return r17;
    L16:
        z1 r18 = r16;
        r8 = r15;
        b1.c0 r19 = r14;
        long r20 = r13;
    L9:
        r18.f8354v = r19;
        r18.f8352t = r20;
        r18.f8353u = 1;
        Object r21 = w2.c(r19, r18, 3);
        if (r21 != r8) goto L12;
        return r8;
    L12:
        d7.a r22 = r8;
        r16 = r18;
        r11 = r21;
        r13 = r20;
        r14 = r19;
        r15 = r22;
        goto L13
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        c6.w(r11);
        b1.c0 r110 = (b1.c0) this.f8354v;
        long r23 = this.f8355w.f2215b;
        r110.f2159x.f2164t.c();
        r19 = r110;
        r20 = 40 + r23;
        r18 = this;
        goto L9
    }
}
