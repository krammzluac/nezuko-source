package v7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class g implements e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9321s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f9322t;

    public g() {
        e0 e0Var = e0.f9315s;
        this.f9321s = 0;
        this.f9322t = e0Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // v7.e
    public final Object c(f fVar, c7.e eVar) throws Throwable {
        a aVar;
        Throwable th;
        w7.u uVar;
        y6.l lVar = y6.l.f10897a;
        d7.a aVar2 = d7.a.f4017s;
        int i9 = this.f9321s;
        Object obj = this.f9322t;
        switch (i9) {
            case 0:
                Object objE = fVar.e(obj, eVar);
                return objE == aVar2 ? objE : lVar;
            default:
                if (eVar instanceof a) {
                    aVar = (a) eVar;
                    int i10 = aVar.f9289v;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        aVar.f9289v = i10 - Integer.MIN_VALUE;
                    } else {
                        aVar = new a(this, eVar);
                    }
                } else {
                    aVar = new a(this, eVar);
                }
                Object obj2 = aVar.f9287t;
                int i11 = aVar.f9289v;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    uVar = aVar.f9286s;
                    try {
                        c6.w(obj2);
                        uVar.releaseIntercepted();
                        return lVar;
                    } catch (Throwable th2) {
                        th = th2;
                        uVar.releaseIntercepted();
                        throw th;
                    }
                }
                c6.w(obj2);
                w7.u uVar2 = new w7.u(fVar, aVar.getContext());
                try {
                    aVar.f9286s = uVar2;
                    aVar.f9289v = 1;
                    Object objInvoke = ((i7.e) obj).invoke(uVar2, aVar);
                    if (objInvoke != aVar2) {
                        objInvoke = lVar;
                    }
                    if (objInvoke == aVar2) {
                        return aVar2;
                    }
                    uVar = uVar2;
                    uVar.releaseIntercepted();
                    return lVar;
                } catch (Throwable th3) {
                    th = th3;
                    uVar = uVar2;
                    uVar.releaseIntercepted();
                    throw th;
                }
        }
    }

    public g(i7.e eVar) {
        this.f9321s = 1;
        this.f9322t = eVar;
    }
}
