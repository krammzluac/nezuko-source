package s;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j7.s f8081s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public j7.s f8082t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8083u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public /* synthetic */ Object f8084v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ u7.g f8085w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ a1 f8086x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ c0.s2 f8087y;
    public final /* synthetic */ r0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(u7.g gVar, a1 a1Var, c0.s2 s2Var, r0 r0Var, c7.e eVar) {
        super(2, eVar);
        this.f8085w = gVar;
        this.f8086x = a1Var;
        this.f8087y = s2Var;
        this.z = r0Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        g0 g0Var = new g0(this.f8085w, this.f8086x, this.f8087y, this.z, eVar);
        g0Var.f8084v = obj;
        return g0Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g0) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0073  */
    /* JADX WARN: Code duplicated, block: B:25:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f5 A[Catch: CancellationException -> 0x0111, TryCatch #0 {CancellationException -> 0x0111, blocks: (B:40:0x00e7, B:42:0x00f5, B:48:0x0114, B:50:0x0118), top: B:62:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0109 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x0114 A[Catch: CancellationException -> 0x0111, TryCatch #0 {CancellationException -> 0x0111, blocks: (B:40:0x00e7, B:42:0x00f5, B:48:0x0114, B:50:0x0118), top: B:62:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0118 A[Catch: CancellationException -> 0x0111, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0111, blocks: (B:40:0x00e7, B:42:0x00f5, B:48:0x0114, B:50:0x0118), top: B:62:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0125 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0126  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v21, types: [s.a0] */
    /* JADX WARN: Type inference failed for: r13v23, types: [java.lang.Object, s7.y] */
    /* JADX WARN: Type inference failed for: r13v26, types: [s7.y] */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v3, types: [s.a0] */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, s7.y] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, s7.y] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v3, types: [s.a0] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, s7.y] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0145 -> B:21:0x006d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // e7.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s.g0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
