package l0;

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
    public /* synthetic */ java.lang.Object f6200x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ l0.m f6201y;

    public l(l0.m r1, c7.e r2) {
            r0 = this;
            r0.f6201y = r1
            r0.<init>(r2)
            return
    }

    @Override // e7.a
    public final c7.e create(java.lang.Object r3, c7.e r4) {
            r2 = this;
            l0.l r0 = new l0.l
            l0.m r1 = r2.f6201y
            r0.<init>(r1, r4)
            r0.f6200x = r3
            return r0
    }

    @Override // i7.e
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            q7.h r1 = (q7.h) r1
            c7.e r2 = (c7.e) r2
            c7.e r1 = r0.create(r1, r2)
            l0.l r1 = (l0.l) r1
            y6.l r2 = y6.l.f10897a
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            r19 = this;
            r0 = r19
            d7.a r1 = d7.a.f4017s
            int r2 = r0.f6199w
            r3 = 64
            r5 = 1
            r7 = 3
            r8 = 2
            r10 = 0
            r12 = 1
            if (r2 == 0) goto L4c
            if (r2 == r12) goto L3c
            if (r2 == r8) goto L2f
            if (r2 != r7) goto L27
            int r2 = r0.f6197u
            java.lang.Object r8 = r0.f6200x
            q7.h r8 = (q7.h) r8
            w4.c6.w(r20)
            r7 = r1
            r9 = r2
            r13 = 0
            r14 = 3
            r2 = r0
            goto Le8
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2f:
            int r2 = r0.f6197u
            java.lang.Object r13 = r0.f6200x
            q7.h r13 = (q7.h) r13
            w4.c6.w(r20)
            r9 = r0
            r7 = r1
            goto Lb0
        L3c:
            int r2 = r0.f6198v
            int r13 = r0.f6197u
            int[] r14 = r0.f6196t
            java.lang.Object r15 = r0.f6200x
            q7.h r15 = (q7.h) r15
            w4.c6.w(r20)
            r9 = r0
            r7 = r1
            goto L79
        L4c:
            w4.c6.w(r20)
            java.lang.Object r2 = r0.f6200x
            q7.h r2 = (q7.h) r2
            l0.m r13 = r0.f6201y
            int[] r13 = r13.f6206v
            if (r13 == 0) goto L7e
            int r14 = r13.length
            r9 = r0
            r7 = r1
            r15 = r2
            r2 = r14
            r14 = r13
            r13 = 0
        L60:
            if (r13 >= r2) goto L7c
            r8 = r14[r13]
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r8)
            r9.f6200x = r15
            r9.f6196t = r14
            r9.f6197u = r13
            r9.f6198v = r2
            r9.f6199w = r12
            r15.b(r4, r9)
            if (r1 != r7) goto L79
            return r7
        L79:
            int r13 = r13 + r12
            r8 = 2
            goto L60
        L7c:
            r2 = r15
            goto L80
        L7e:
            r9 = r0
            r7 = r1
        L80:
            l0.m r4 = r9.f6201y
            long r13 = r4.f6204t
            int r4 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r4 == 0) goto Lb4
            r13 = r2
            r2 = 0
        L8a:
            if (r2 >= r3) goto Lb3
            l0.m r4 = r9.f6201y
            long r14 = r4.f6204t
            long r17 = r5 << r2
            long r14 = r14 & r17
            int r8 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r8 == 0) goto Lb0
            int r4 = r4.f6205u
            int r4 = r4 + r2
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r4)
            r9.f6200x = r13
            r4 = 0
            r9.f6196t = r4
            r9.f6197u = r2
            r4 = 2
            r9.f6199w = r4
            r13.b(r8, r9)
            if (r1 != r7) goto Lb1
            return r7
        Lb0:
            r4 = 2
        Lb1:
            int r2 = r2 + r12
            goto L8a
        Lb3:
            r2 = r13
        Lb4:
            l0.m r4 = r9.f6201y
            long r13 = r4.f6203s
            int r4 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r4 == 0) goto Lea
            r8 = r2
            r2 = r9
            r9 = 0
        Lbf:
            if (r9 >= r3) goto Lea
            l0.m r4 = r2.f6201y
            long r13 = r4.f6203s
            long r15 = r5 << r9
            long r13 = r13 & r15
            int r15 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r15 == 0) goto Le6
            int r13 = r9 + 64
            int r4 = r4.f6205u
            int r13 = r13 + r4
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r13)
            r2.f6200x = r8
            r13 = 0
            r2.f6196t = r13
            r2.f6197u = r9
            r14 = 3
            r2.f6199w = r14
            r8.b(r4, r2)
            if (r1 != r7) goto Le8
            return r7
        Le6:
            r13 = 0
            r14 = 3
        Le8:
            int r9 = r9 + r12
            goto Lbf
        Lea:
            y6.l r1 = y6.l.f10897a
            return r1
    }
}
