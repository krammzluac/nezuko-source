package v7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class q implements f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ i7.e f9374s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ j7.s f9375t;

    public q(i7.e eVar, j7.s sVar) {
        this.f9374s = eVar;
        this.f9375t = sVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // v7.f
    public final Object e(Object obj, c7.e eVar) {
        p pVar;
        q qVar;
        if (eVar instanceof p) {
            pVar = (p) eVar;
            int i9 = pVar.f9369u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                pVar.f9369u = i9 - Integer.MIN_VALUE;
            } else {
                pVar = new p(this, eVar);
            }
        } else {
            pVar = new p(this, eVar);
        }
        Object objInvoke = pVar.f9368t;
        d7.a aVar = d7.a.f4017s;
        int i10 = pVar.f9369u;
        if (i10 == 0) {
            c6.w(objInvoke);
            pVar.f9367s = this;
            pVar.f9371w = obj;
            pVar.f9369u = 1;
            objInvoke = this.f9374s.invoke(obj, pVar);
            if (objInvoke == aVar) {
                return aVar;
            }
            qVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = pVar.f9371w;
            qVar = pVar.f9367s;
            c6.w(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return y6.l.f10897a;
        }
        qVar.f9375t.f5715s = obj;
        throw new w7.a(qVar);
    }
}
