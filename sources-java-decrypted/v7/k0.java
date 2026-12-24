package v7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends e7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9340s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ f f9341t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public /* synthetic */ int f9342u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ m0 f9343v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(m0 m0Var, c7.e eVar) {
        super(3, eVar);
        this.f9343v = m0Var;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        k0 k0Var = new k0(this.f9343v, (c7.e) obj3);
        k0Var.f9341t = (f) obj;
        k0Var.f9342u = iIntValue;
        return k0Var.invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[RETURN] */
    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        f fVar;
        e0 e0Var;
        long j5;
        e0 e0Var2;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f9340s;
        m0 m0Var = this.f9343v;
        if (i9 != 0) {
            if (i9 != 1) {
                if (i9 == 2) {
                    fVar = this.f9341t;
                    c6.w(obj);
                    if (m0Var.f9354b > 0) {
                        e0Var = e0.f9316t;
                        this.f9341t = fVar;
                        this.f9340s = 3;
                        if (fVar.e(e0Var, this) == aVar) {
                            return aVar;
                        }
                        j5 = m0Var.f9354b;
                        this.f9341t = fVar;
                        this.f9340s = 4;
                        if (s7.z.x(j5, this) == aVar) {
                            return aVar;
                        }
                    }
                } else if (i9 == 3) {
                    fVar = this.f9341t;
                    c6.w(obj);
                    j5 = m0Var.f9354b;
                    this.f9341t = fVar;
                    this.f9340s = 4;
                    if (s7.z.x(j5, this) == aVar) {
                        return aVar;
                    }
                } else if (i9 == 4) {
                    fVar = this.f9341t;
                    c6.w(obj);
                } else if (i9 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e0Var2 = e0.f9317u;
                this.f9341t = null;
                this.f9340s = 5;
                if (fVar.e(e0Var2, this) == aVar) {
                    return aVar;
                }
            }
            c6.w(obj);
        } else {
            c6.w(obj);
            fVar = this.f9341t;
            if (this.f9342u > 0) {
                e0 e0Var3 = e0.f9315s;
                this.f9340s = 1;
                if (fVar.e(e0Var3, this) == aVar) {
                    return aVar;
                }
            } else {
                long j9 = m0Var.f9353a;
                this.f9341t = fVar;
                this.f9340s = 2;
                if (s7.z.x(j9, this) == aVar) {
                    return aVar;
                }
                if (m0Var.f9354b > 0) {
                    e0Var = e0.f9316t;
                    this.f9341t = fVar;
                    this.f9340s = 3;
                    if (fVar.e(e0Var, this) == aVar) {
                        return aVar;
                    }
                    j5 = m0Var.f9354b;
                    this.f9341t = fVar;
                    this.f9340s = 4;
                    if (s7.z.x(j5, this) == aVar) {
                        return aVar;
                    }
                }
                e0Var2 = e0.f9317u;
                this.f9341t = null;
                this.f9340s = 5;
                if (fVar.e(e0Var2, this) == aVar) {
                    return aVar;
                }
            }
        }
        return y6.l.f10897a;
    }
}
