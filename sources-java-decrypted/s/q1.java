package s;

/* JADX INFO: loaded from: classes.dex */
public abstract class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g1 f8211a = new g1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f1.i f8212b = new f1.i(f1.f8069s);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e1 f8213c = new e1();

    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(b1.c0 r5, c7.e r6) {
        /*
            boolean r0 = r6 instanceof s.h1
            if (r0 == 0) goto L13
            r0 = r6
            s.h1 r0 = (s.h1) r0
            int r1 = r0.f8104u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8104u = r1
            goto L18
        L13:
            s.h1 r0 = new s.h1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f8103t
            d7.a r1 = d7.a.f4017s
            int r2 = r0.f8104u
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            b1.c0 r5 = r0.f8102s
            w4.c6.w(r6)
            goto L41
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            w4.c6.w(r6)
        L34:
            r0.f8102s = r5
            r0.f8104u = r3
            b1.j r6 = b1.j.f2202t
            java.lang.Object r6 = r5.a(r6, r0)
            if (r6 != r1) goto L41
            goto L4d
        L41:
            b1.i r6 = (b1.i) r6
            int r2 = r6.f2200b
            r4 = 6
            boolean r2 = v4.d.E(r2, r4)
            if (r2 == 0) goto L34
            r1 = r6
        L4d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: s.q1.a(b1.c0, c7.e):java.lang.Object");
    }
}
