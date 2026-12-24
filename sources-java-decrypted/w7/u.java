package w7;

/* JADX INFO: loaded from: classes.dex */
public final class u extends e7.c implements v7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final v7.f f10491s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c7.j f10492t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f10493u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public c7.j f10494v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public c7.e f10495w;

    public u(v7.f fVar, c7.j jVar) {
        super(r.f10488s, c7.k.f2744s);
        this.f10491s = fVar;
        this.f10492t = jVar;
        this.f10493u = ((Number) jVar.y(0, t.f10490s)).intValue();
    }

    public final Object d(c7.e eVar, Object obj) {
        c7.j context = eVar.getContext();
        s7.z.y(context);
        c7.j jVar = this.f10494v;
        if (jVar != context) {
            if (jVar instanceof p) {
                throw new IllegalStateException(v4.d.s0("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((p) jVar).f10486s + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.y(0, new s.t(8, this))).intValue() != this.f10493u) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f10492t + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f10494v = context;
        }
        this.f10495w = eVar;
        i7.f fVar = w.f10496a;
        v7.f fVar2 = this.f10491s;
        v4.d.k(fVar2, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Object objInvoke = fVar.invoke(fVar2, obj, this);
        if (!v4.d.c(objInvoke, d7.a.f4017s)) {
            this.f10495w = null;
        }
        return objInvoke;
    }

    @Override // v7.f
    public final Object e(Object obj, c7.e eVar) {
        try {
            Object objD = d(eVar, obj);
            return objD == d7.a.f4017s ? objD : y6.l.f10897a;
        } catch (Throwable th) {
            this.f10494v = new p(eVar.getContext(), th);
            throw th;
        }
    }

    @Override // e7.a, e7.d
    public final e7.d getCallerFrame() {
        c7.e eVar = this.f10495w;
        if (eVar instanceof e7.d) {
            return (e7.d) eVar;
        }
        return null;
    }

    @Override // e7.c, c7.e
    public final c7.j getContext() {
        c7.j jVar = this.f10494v;
        return jVar == null ? c7.k.f2744s : jVar;
    }

    @Override // e7.a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        Throwable thA = y6.g.a(obj);
        if (thA != null) {
            this.f10494v = new p(getContext(), thA);
        }
        c7.e eVar = this.f10495w;
        if (eVar != null) {
            eVar.resumeWith(obj);
        }
        return d7.a.f4017s;
    }

    @Override // e7.c, e7.a
    public final void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
