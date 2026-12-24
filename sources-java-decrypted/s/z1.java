package s;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(b1.q qVar, c7.e eVar) {
        super(eVar);
        this.f8355w = qVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        z1 z1Var = new z1(this.f8355w, eVar);
        z1Var.f8354v = obj;
        return z1Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((z1) create((b1.c0) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:15:0x0053 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0045 -> B:13:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            d7.a r0 = d7.a.f4017s
            int r1 = r10.f8353u
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            long r3 = r10.f8352t
            java.lang.Object r1 = r10.f8354v
            b1.c0 r1 = (b1.c0) r1
            w4.c6.w(r11)
            r4 = r3
            r3 = r1
            r1 = r0
            r0 = r10
            goto L4b
        L17:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1f:
            w4.c6.w(r11)
            java.lang.Object r11 = r10.f8354v
            b1.c0 r11 = (b1.c0) r11
            b1.q r1 = r10.f8355w
            long r3 = r1.f2215b
            b1.d0 r1 = r11.f2159x
            androidx.compose.ui.platform.h2 r1 = r1.f2164t
            r1.c()
            r5 = 40
            long r5 = r5 + r3
            r1 = r11
            r3 = r5
            r11 = r10
        L37:
            r11.f8354v = r1
            r11.f8352t = r3
            r11.f8353u = r2
            r5 = 3
            java.lang.Object r5 = s.w2.c(r1, r11, r5)
            if (r5 != r0) goto L45
            return r0
        L45:
            r9 = r0
            r0 = r11
            r11 = r5
            r4 = r3
            r3 = r1
            r1 = r9
        L4b:
            b1.q r11 = (b1.q) r11
            long r6 = r11.f2215b
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 < 0) goto L54
            return r11
        L54:
            r11 = r0
            r0 = r1
            r1 = r3
            r3 = r4
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: s.z1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
