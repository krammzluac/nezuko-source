package r;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7501t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f7502u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ e f7503v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, c7.e eVar2) {
        super(eVar2);
        this.f7503v = eVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        b bVar = new b(this.f7503v, eVar);
        bVar.f7502u = obj;
        return bVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((b1.c0) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0076  */
    /* JADX WARN: Code duplicated, block: B:21:0x0081  */
    /* JADX WARN: Code duplicated, block: B:26:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x005e -> B:17:0x0061). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x0076
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
