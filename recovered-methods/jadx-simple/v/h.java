package v;

import r.x;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0.h f9071a;

    public h() {
        d0.h r8 = new d0.h();
        r8.f3807s = new i[16];
        r8.f3809u = 0;
        this.f9071a = r8;
    }

    public final Object a(r0.d r13, c7.e r14) {
        if ((r14 instanceof g) == false) goto L7;
        g r8 = (g) r14;
        int r9 = r8.f9070y;
        if ((r9 & Integer.MIN_VALUE) == 0) goto L7;
        r8.f9070y = r9 - Integer.MIN_VALUE;
    L8:
        Object r15 = r8.f9068w;
        d7.a r10 = d7.a.f4017s;
        int r11 = r8.f9070y;
        y6.l r12 = y6.l.f10897a;
        if (r11 == 0) goto L14;
        if (r11 != 1) goto L13;
        int r16 = r8.f9067v;
        int r17 = r8.f9066u;
        Object[] r18 = r8.f9065t;
        r0.d r19 = r8.f9064s;
        c6.w(r15);
        r0.d r110 = r19;
        d7.a r20 = r10;
    L27:
        r16 = r16 + 1;
        if (r16 >= r17) goto L29;
    L17:
        i r21 = (i) r18[r16];
        r8.f9064s = r110;
        r8.f9065t = r18;
        r8.f9066u = r17;
        r8.f9067v = r16;
        r8.f9070y = 1;
        e r22 = r21.f9060t;
        if (r22 != null) goto L20;
        r22 = r21.f9059s;
    L20:
        e1.l r23 = r21.e();
        if (r23 == null) goto L25;
        Object r24 = r22.d(r23, new x(r110, 2, r21), r8);
        if (r24 != r10) goto L25;
        if (r24 != r20) goto L27;
    L25:
        if (r12 != r20) goto L27;
        return r20;
    L29:
        return r12;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        c6.w(r15);
        d0.h r111 = this.f9071a;
        r17 = r111.f3809u;
        if (r17 <= 0) goto L29;
        r18 = r111.f3807s;
        r20 = r10;
        r110 = r13;
        r16 = 0;
    L7:
        r8 = new g(this, r14);
        goto L8
    }
}
