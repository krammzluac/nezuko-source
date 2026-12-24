package s;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends e7.h implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8117t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ Object f8118u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ y0 f8119v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ c0.s2 f8120w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(y0 y0Var, c0.s2 s2Var, c7.e eVar) {
        super(eVar);
        this.f8119v = y0Var;
        this.f8120w = s2Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        i1 i1Var = new i1(this.f8119v, this.f8120w, eVar);
        i1Var.f8118u = obj;
        return i1Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((i1) create((b1.c0) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0075 A[LOOP:1: B:20:0x0071->B:22:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x008a A[EDGE_INSN: B:32:0x008a->B:23:0x008a BREAK  A[LOOP:1: B:20:0x0071->B:22:0x0075], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0030 -> B:13:0x0035). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x0071
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s.i1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
