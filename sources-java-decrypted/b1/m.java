package b1;

/* JADX INFO: loaded from: classes.dex */
public final class m extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2205t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f2206u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f2207v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ o f2208w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(boolean z, o oVar, l lVar, c7.e eVar) {
        super(eVar);
        this.f2207v = z;
        this.f2208w = oVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        m mVar = new m(this.f2207v, this.f2208w, null, eVar);
        mVar.f2206u = obj;
        return mVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((m) create((c0) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0039 -> B:17:0x003e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x004a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            d7.a r0 = d7.a.f4017s
            int r1 = r11.f2205t
            r2 = 1
            if (r1 == 0) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r1 = r11.f2206u
            b1.c0 r1 = (b1.c0) r1
            w4.c6.w(r12)
            r3 = r1
            r1 = r0
            r0 = r11
            goto L3e
        L14:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1c:
            w4.c6.w(r12)
            java.lang.Object r12 = r11.f2206u
            b1.c0 r12 = (b1.c0) r12
            r1 = r12
            r12 = r11
        L25:
            boolean r3 = r12.f2207v
            if (r3 == 0) goto L2c
            b1.j r3 = b1.j.f2202t
            goto L2e
        L2c:
            b1.j r3 = b1.j.f2201s
        L2e:
            r12.f2206u = r1
            r12.f2205t = r2
            java.lang.Object r3 = r1.a(r3, r12)
            if (r3 != r0) goto L39
            return r0
        L39:
            r10 = r0
            r0 = r12
            r12 = r3
            r3 = r1
            r1 = r10
        L3e:
            b1.i r12 = (b1.i) r12
            int r4 = r12.f2200b
            r5 = 2
            boolean r4 = v4.d.E(r4, r5)
            r5 = 0
            if (r4 == 0) goto L5f
            java.util.List r4 = r12.f2199a
            java.lang.Object r4 = r4.get(r5)
            b1.q r4 = (b1.q) r4
            b1.d0 r6 = r3.f2159x
            long r6 = r6.z
            long r8 = r0.f.f7801b
            boolean r4 = s4.h.R(r4, r6, r8)
            if (r4 == 0) goto L5f
            r5 = 1
        L5f:
            int r12 = r12.f2200b
            r4 = 5
            boolean r12 = v4.d.E(r12, r4)
            if (r12 != 0) goto L7c
            if (r5 != 0) goto L7c
            b1.o r12 = r0.f2208w
            androidx.compose.ui.platform.u r12 = (androidx.compose.ui.platform.u) r12
            r12.getClass()
            r4 = 0
            java.lang.String r5 = "value"
            v4.d.m(r4, r5)
            androidx.compose.ui.platform.AndroidComposeView r12 = r12.f1118a
            r12.getClass()
        L7c:
            r12 = r0
            r0 = r1
            r1 = r3
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
