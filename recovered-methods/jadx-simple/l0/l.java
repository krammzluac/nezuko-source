package l0;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class l extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int[] f6196t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6197u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6198v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f6199w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public /* synthetic */ Object f6200x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ m f6201y;

    public l(m r8, c7.e r9) {
        this.f6201y = r8;
        super(r9);
    }

    @Override // e7.a
    public final c7.e create(Object r8, c7.e r9) {
        l r10 = new l(this.f6201y, r9);
        r10.f6200x = r8;
        return r10;
    }

    @Override // i7.e
    public final Object invoke(Object r8, Object r9) {
        return ((l) create((q7.h) r8, (c7.e) r9)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0076 -> B:19:0x0079). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0096 -> B:31:0x00b0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00ad -> B:32:0x00b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00e3 -> B:44:0x00e8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00e6 -> B:44:0x00e8). Please report as a decompilation issue!!! */
    @Override // e7.a
    public final Object invokeSuspend(Object r20) {
        d7.a r8 = d7.a.f4017s;
        int r9 = this.f6199w;
        if (r9 == 0) goto L12;
        if (r9 == 1) goto L11;
        if (r9 == 2) goto L10;
        if (r9 != 3) goto L9;
        int r10 = this.f6197u;
        q7.h r11 = (q7.h) this.f6200x;
        c6.w(r20);
        d7.a r12 = r8;
        int r13 = r10;
        l r14 = this;
    L44:
        r13 = r13 + 1;
    L37:
        if (r13 >= 64) goto L46;
        m r15 = r14.f6201y;
        if ((r15.f6203s & (1 << r13)) == 0) goto L44;
        Integer r16 = new Integer((r13 + 64) + r15.f6205u);
        r14.f6200x = r11;
        r14.f6196t = null;
        r14.f6197u = r13;
        r14.f6199w = 3;
        r11.b(r16, r14);
        if (r8 != r12) goto L44;
        return r12;
    L46:
        return y6.l.f10897a;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        int r17 = this.f6197u;
        q7.h r18 = (q7.h) this.f6200x;
        c6.w(r20);
        l r19 = this;
        r12 = r8;
    L32:
        r17 = r17 + 1;
    L25:
        if (r17 >= 64) goto L33;
        m r21 = r19.f6201y;
        if ((r21.f6204t & (1 << r17)) == 0) goto L32;
        Integer r22 = new Integer(r21.f6205u + r17);
        r19.f6200x = r18;
        r19.f6196t = null;
        r19.f6197u = r17;
        r19.f6199w = 2;
        r18.b(r22, r19);
        if (r8 != r12) goto L32;
        return r12;
    L33:
        q7.h r23 = r18;
    L35:
        if (r19.f6201y.f6203s == 0) goto L46;
        r11 = r23;
        r14 = r19;
        r13 = 0;
        goto L37
    L11:
        int r24 = this.f6198v;
        int r110 = this.f6197u;
        int[] r111 = this.f6196t;
        q7.h r112 = (q7.h) this.f6200x;
        c6.w(r20);
        r19 = this;
        r12 = r8;
    L19:
        r110 = r110 + 1;
    L15:
        if (r110 >= r24) goto L20;
        Integer r25 = new Integer(r111[r110]);
        r19.f6200x = r112;
        r19.f6196t = r111;
        r19.f6197u = r110;
        r19.f6198v = r24;
        r19.f6199w = 1;
        r112.b(r25, r19);
        if (r8 != r12) goto L19;
        return r12;
    L20:
        r23 = r112;
    L23:
        if (r19.f6201y.f6204t == 0) goto L35;
        r18 = r23;
        r17 = 0;
        goto L25
    L12:
        c6.w(r20);
        r23 = (q7.h) this.f6200x;
        int[] r113 = this.f6201y.f6206v;
        if (r113 == null) goto L21;
        r19 = this;
        r12 = r8;
        r112 = r23;
        r24 = r113.length;
        r111 = r113;
        r110 = 0;
        goto L15
    L21:
        r19 = this;
        r12 = r8;
        goto L23
    }
}
