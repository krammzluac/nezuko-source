package v7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class u extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9388s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ g0 f9389t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ e f9390u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ v f9391v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f9392w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(g0 g0Var, e eVar, v vVar, Object obj, c7.e eVar2) {
        super(2, eVar2);
        this.f9389t = g0Var;
        this.f9390u = eVar;
        this.f9391v = vVar;
        this.f9392w = obj;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new u(this.f9389t, this.f9390u, this.f9391v, this.f9392w, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((u) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        Object obj2 = d7.a.f4017s;
        int i9 = this.f9388s;
        Object obj3 = y6.l.f10897a;
        e eVar = this.f9390u;
        v vVar = this.f9391v;
        if (i9 != 0) {
            if (i9 != 1) {
                if (i9 == 2) {
                    c6.w(obj);
                    this.f9388s = 3;
                    if (eVar.c(vVar, this) == obj2) {
                        return obj2;
                    }
                } else if (i9 != 3 && i9 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            c6.w(obj);
        } else {
            c6.w(obj);
            h0 h0Var = f0.f9319a;
            g0 g0Var = this.f9389t;
            if (g0Var == h0Var) {
                this.f9388s = 1;
                if (eVar.c(vVar, this) == obj2) {
                    return obj2;
                }
            } else if (g0Var == f0.f9320b) {
                w7.z zVarJ = ((w7.b) vVar).j();
                s sVar = new s(2, null);
                this.f9388s = 2;
                if (v4.d.F(zVarJ, sVar, this) == obj2) {
                    return obj2;
                }
                this.f9388s = 3;
                if (eVar.c(vVar, this) == obj2) {
                    return obj2;
                }
            } else {
                e eVarC = v4.d.C(g0Var.a(((w7.b) vVar).j()));
                t tVar = new t(eVar, vVar, this.f9392w, null);
                this.f9388s = 4;
                int i10 = o.f9359a;
                n nVar = new n(tVar, null);
                c7.k kVar = c7.k.f2744s;
                u7.a aVar = u7.a.f9016s;
                Object objC = new w7.o(nVar, eVarC, kVar, -2, aVar).d(kVar, 0, aVar).c(w7.s.f10489s, this);
                if (objC != obj2) {
                    objC = obj3;
                }
                if (objC != obj2) {
                    objC = obj3;
                }
                if (objC == obj2) {
                    return obj2;
                }
            }
        }
        return obj3;
    }
}
