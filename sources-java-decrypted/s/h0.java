package s;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends e7.h implements i7.e {
    public final /* synthetic */ c0.s2 A;
    public final /* synthetic */ c0.s2 B;
    public final /* synthetic */ r0 C;
    public final /* synthetic */ u7.g D;
    public final /* synthetic */ boolean E;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c1.c f8096t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public u7.g f8097u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public s7.y f8098v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f8099w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f8100x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public /* synthetic */ Object f8101y;
    public final /* synthetic */ s7.y z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(s7.y yVar, c0.s2 s2Var, c0.s2 s2Var2, r0 r0Var, u7.g gVar, boolean z, c7.e eVar) {
        super(eVar);
        this.z = yVar;
        this.A = s2Var;
        this.B = s2Var2;
        this.C = r0Var;
        this.D = gVar;
        this.E = z;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        h0 h0Var = new h0(this.z, this.A, this.B, this.C, this.D, this.E, eVar);
        h0Var.f8101y = obj;
        return h0Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h0) create((b1.c0) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x0139  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00b8 -> B:80:0x00c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x012d -> B:48:0x00fa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0139 -> B:66:0x0131). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s.h0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
