package r;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(c7.j jVar, s7.y yVar, t.m mVar, c0.j1 j1Var, c7.e eVar) {
        super(eVar);
        this.f7622v = jVar;
        this.f7623w = yVar;
        this.f7624x = mVar;
        this.f7625y = j1Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        j1 j1Var = new j1(this.f7622v, this.f7623w, this.f7624x, this.f7625y, eVar);
        j1Var.f7621u = obj;
        return j1Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((j1) create((b1.c0) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0039 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003a -> B:15:0x003f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            d7.a r0 = d7.a.f4017s
            int r1 = r12.f7620t
            r2 = 1
            if (r1 == 0) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r1 = r12.f7621u
            b1.c0 r1 = (b1.c0) r1
            w4.c6.w(r13)
            r3 = r1
            r1 = r0
            r0 = r12
            goto L3f
        L14:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1c:
            w4.c6.w(r13)
            java.lang.Object r13 = r12.f7621u
            b1.c0 r13 = (b1.c0) r13
            r1 = r13
            r13 = r12
        L25:
            c7.j r3 = r13.f7622v
            boolean r3 = s7.z.F(r3)
            if (r3 == 0) goto L6d
            r13.f7621u = r1
            r13.f7620t = r2
            b1.j r3 = b1.j.f2202t
            java.lang.Object r3 = r1.a(r3, r13)
            if (r3 != r0) goto L3a
            return r0
        L3a:
            r11 = r0
            r0 = r13
            r13 = r3
            r3 = r1
            r1 = r11
        L3f:
            b1.i r13 = (b1.i) r13
            int r13 = r13.f2200b
            r4 = 4
            boolean r4 = v4.d.E(r13, r4)
            r5 = 0
            r6 = 3
            r7 = 0
            s7.y r8 = r0.f7623w
            c0.j1 r9 = r0.f7625y
            t.m r10 = r0.f7624x
            if (r4 == 0) goto L5c
            r.h1 r13 = new r.h1
            r13.<init>(r10, r9, r7)
        L58:
            j7.v.o(r8, r7, r5, r13, r6)
            goto L69
        L5c:
            r4 = 5
            boolean r13 = v4.d.E(r13, r4)
            if (r13 == 0) goto L69
            r.i1 r13 = new r.i1
            r13.<init>(r10, r9, r7)
            goto L58
        L69:
            r13 = r0
            r0 = r1
            r1 = r3
            goto L25
        L6d:
            y6.l r13 = y6.l.f10897a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: r.j1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
