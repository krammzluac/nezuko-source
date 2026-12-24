package r;

import java.util.ArrayList;
import java.util.List;
import s.w2;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7501t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f7502u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ e f7503v;

    public b(e r8, c7.e r9) {
        this.f7503v = r8;
        super(r9);
    }

    @Override // e7.a
    public final c7.e create(Object r8, c7.e r9) {
        b r10 = new b(this.f7503v, r9);
        r10.f7502u = r8;
        return r10;
    }

    @Override // i7.e
    public final Object invoke(Object r8, Object r9) {
        return ((b) create((b1.c0) r8, (c7.e) r9)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x005e -> B:17:0x0061). Please report as a decompilation issue!!! */
    @Override // e7.a
    public final Object invokeSuspend(Object r18) {
        d7.a r8 = d7.a.f4017s;
        int r9 = this.f7501t;
        if (r9 == 0) goto L10;
        if (r9 == 1) goto L9;
        if (r9 != 2) goto L8;
        b1.c0 r10 = (b1.c0) this.f7502u;
        c6.w(r18);
        Object r11 = r18;
        b r12 = this;
    L17:
        List r13 = ((b1.i) r11).f2199a;
        ArrayList r14 = new ArrayList(r13.size());
        int r15 = r13.size();
        int r16 = 0;
        int r17 = 0;
    L18:
        if (r17 >= r15) goto L23;
        Object r19 = r13.get(r17);
        if (((b1.q) r19).f2217d == false) goto L22;
        r14.add(r19);
    L22:
        r17 = r17 + 1;
        goto L18
    L23:
        int r20 = r14.size();
    L24:
        e r110 = r12.f7503v;
        if (r16 >= r20) goto L32;
        Object r111 = r14.get(r16);
        long r112 = ((b1.q) r111).f2214a;
        b1.p r113 = r110.f7551p;
        if ((r113 instanceof b1.p) == false) goto L31;
        if (r112 != r113.f2213a) goto L31;
    L33:
        b1.q r114 = (b1.q) r111;
        if (r114 != null) goto L36;
        r114 = (b1.q) z6.o.F0(r14);
    L36:
        if (r114 == null) goto L39;
        r110.f7551p = new b1.p(r114.f2214a);
        r110.f7537b = new r0.c(r114.f2216c);
    L39:
        if ((!r14.isEmpty()) == false) goto L40;
    L14:
        r12.f7502u = r10;
        r12.f7501t = 2;
        r11 = r10.a(b1.j.f2202t, r12);
        if (r11 != r8) goto L17;
        return r8;
    L40:
        r110.f7551p = null;
        return y6.l.f10897a;
    L31:
        r16 = r16 + 1;
        goto L24
    L32:
        r111 = null;
        goto L33
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        r10 = (b1.c0) this.f7502u;
        c6.w(r18);
        Object r21 = r18;
    L13:
        b1.q r22 = (b1.q) r21;
        b1.p r23 = new b1.p(r22.f2214a);
        e r24 = this.f7503v;
        r24.f7551p = r23;
        r24.f7537b = new r0.c(r22.f2216c);
        r12 = this;
        goto L14
    L10:
        c6.w(r18);
        r10 = (b1.c0) this.f7502u;
        this.f7502u = r10;
        this.f7501t = 1;
        r21 = w2.c(r10, this, 2);
        if (r21 != r8) goto L13;
        return r8;
    }
}
