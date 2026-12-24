package v;

/* JADX INFO: loaded from: classes.dex */
public final class h implements v.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0.h f9071a;

    public h() {
            r2 = this;
            r2.<init>()
            d0.h r0 = new d0.h
            r1 = 16
            v.i[] r1 = new v.i[r1]
            r0.<init>()
            r0.f3807s = r1
            r1 = 0
            r0.f3809u = r1
            r2.f9071a = r0
            return
    }

    public final java.lang.Object a(r0.d r13, c7.e r14) {
            r12 = this;
            boolean r0 = r14 instanceof v.g
            if (r0 == 0) goto L13
            r0 = r14
            v.g r0 = (v.g) r0
            int r1 = r0.f9070y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9070y = r1
            goto L18
        L13:
            v.g r0 = new v.g
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.f9068w
            d7.a r1 = d7.a.f4017s
            int r2 = r0.f9070y
            y6.l r3 = y6.l.f10897a
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L33
            int r13 = r0.f9067v
            int r2 = r0.f9066u
            java.lang.Object[] r5 = r0.f9065t
            r0.d r6 = r0.f9064s
            w4.c6.w(r14)
            r14 = r6
            r6 = r1
            goto L76
        L33:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3b:
            w4.c6.w(r14)
            d0.h r14 = r12.f9071a
            int r2 = r14.f3809u
            if (r2 <= 0) goto L79
            java.lang.Object[] r14 = r14.f3807s
            r5 = 0
            r5 = r14
            r6 = r1
            r14 = r13
            r13 = 0
        L4b:
            r7 = r5[r13]
            v.i r7 = (v.i) r7
            r0.f9064s = r14
            r0.f9065t = r5
            r0.f9066u = r2
            r0.f9067v = r13
            r0.f9070y = r4
            v.e r8 = r7.f9060t
            if (r8 != 0) goto L5f
            v.e r8 = r7.f9059s
        L5f:
            e1.l r9 = r7.e()
            if (r9 != 0) goto L67
        L65:
            r7 = r3
            goto L73
        L67:
            r.x r10 = new r.x
            r11 = 2
            r10.<init>(r14, r11, r7)
            java.lang.Object r7 = r8.d(r9, r10, r0)
            if (r7 != r1) goto L65
        L73:
            if (r7 != r6) goto L76
            return r6
        L76:
            int r13 = r13 + r4
            if (r13 < r2) goto L4b
        L79:
            return r3
    }
}
