package q;

import c0.s2;

/* JADX INFO: loaded from: classes.dex */
public final class f extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u7.b f7167s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7168t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f7169u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ u7.g f7170v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ c f7171w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ s2 f7172x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ s2 f7173y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(u7.g gVar, c cVar, s2 s2Var, s2 s2Var2, c7.e eVar) {
        super(2, eVar);
        this.f7170v = gVar;
        this.f7171w = cVar;
        this.f7172x = s2Var;
        this.f7173y = s2Var2;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        f fVar = new f(this.f7170v, this.f7171w, this.f7172x, this.f7173y, eVar);
        fVar.f7169u = obj;
        return fVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    /* JADX WARN: Code duplicated, block: B:17:0x0058  */
    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003d -> B:12:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:14:0x0048
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            d7.a r1 = d7.a.f4017s
            int r2 = r0.f7168t
            r3 = 1
            if (r2 == 0) goto L20
            if (r2 != r3) goto L18
            u7.b r2 = r0.f7167s
            java.lang.Object r4 = r0.f7169u
            s7.y r4 = (s7.y) r4
            w4.c6.w(r18)
            r6 = r18
            r5 = r0
            goto L40
        L18:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L20:
            w4.c6.w(r18)
            java.lang.Object r2 = r0.f7169u
            s7.y r2 = (s7.y) r2
            u7.g r4 = r0.f7170v
            u7.b r4 = r4.iterator()
            r5 = r0
            r16 = r4
            r4 = r2
            r2 = r16
        L33:
            r5.f7169u = r4
            r5.f7167s = r2
            r5.f7168t = r3
            java.lang.Object r6 = r2.b(r5)
            if (r6 != r1) goto L40
            return r1
        L40:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L71
            java.lang.Object r6 = r2.c()
            u7.g r7 = r5.f7170v
            java.lang.Object r7 = r7.i()
            boolean r8 = r7 instanceof u7.i
            r9 = 0
            if (r8 != 0) goto L58
            goto L59
        L58:
            r7 = r9
        L59:
            if (r7 != 0) goto L5d
            r11 = r6
            goto L5e
        L5d:
            r11 = r7
        L5e:
            q.e r6 = new q.e
            q.c r12 = r5.f7171w
            c0.s2 r13 = r5.f7172x
            c0.s2 r14 = r5.f7173y
            r15 = 0
            r10 = r6
            r10.<init>(r11, r12, r13, r14, r15)
            r7 = 3
            r8 = 0
            j7.v.o(r4, r9, r8, r6, r7)
            goto L33
        L71:
            y6.l r1 = y6.l.f10897a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
