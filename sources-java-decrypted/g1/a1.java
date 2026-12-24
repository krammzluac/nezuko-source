package g1;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ c1 f4475s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ n f4476t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ z0 f4477u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ long f4478v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ s f4479w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ boolean f4480x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ boolean f4481y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c1 c1Var, n nVar, z0 z0Var, long j5, s sVar, boolean z, boolean z8) {
        super(0);
        this.f4475s = c1Var;
        this.f4476t = nVar;
        this.f4477u = z0Var;
        this.f4478v = j5;
        this.f4479w = sVar;
        this.f4480x = z;
        this.f4481y = z8;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // i7.a
    public final Object invoke() {
        int i9;
        c1 c1Var = this.f4475s;
        switch (((androidx.fragment.app.n0) this.f4477u).f1419s) {
            case 0:
                i9 = 16;
                break;
            default:
                i9 = 8;
                break;
        }
        n0.n nVarD = h.d(this.f4476t, i9);
        z0 z0Var = this.f4477u;
        long j5 = this.f4478v;
        s sVar = this.f4479w;
        boolean z = this.f4480x;
        boolean z8 = this.f4481y;
        if (nVarD == null) {
            c1Var.o0(z0Var, j5, sVar, z, z8);
        } else {
            c1Var.getClass();
            a1 a1Var = new a1(c1Var, nVarD, z0Var, j5, sVar, z, z8);
            sVar.getClass();
            sVar.d(nVarD, -1.0f, z8, a1Var);
        }
        return y6.l.f10897a;
    }
}
