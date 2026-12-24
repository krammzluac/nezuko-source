package v7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class m implements f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ j7.o f9350s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ f f9351t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ i7.e f9352u;

    public m(j7.o oVar, f fVar, i7.e eVar) {
        this.f9350s = oVar;
        this.f9351t = fVar;
        this.f9352u = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0070  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // v7.f
    public final Object e(Object obj, c7.e eVar) {
        l lVar;
        m mVar;
        if (eVar instanceof l) {
            lVar = (l) eVar;
            int i9 = lVar.f9348w;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                lVar.f9348w = i9 - Integer.MIN_VALUE;
            } else {
                lVar = new l(this, eVar);
            }
        } else {
            lVar = new l(this, eVar);
        }
        Object objInvoke = lVar.f9346u;
        d7.a aVar = d7.a.f4017s;
        int i10 = lVar.f9348w;
        y6.l lVar2 = y6.l.f10897a;
        if (i10 == 0) {
            c6.w(objInvoke);
            if (this.f9350s.f5711s) {
                lVar.f9348w = 1;
                return this.f9351t.e(obj, lVar) == aVar ? aVar : lVar2;
            }
            lVar.f9344s = this;
            lVar.f9345t = obj;
            lVar.f9348w = 2;
            objInvoke = this.f9352u.invoke(obj, lVar);
            if (objInvoke == aVar) {
                return aVar;
            }
            mVar = this;
            if (!((Boolean) objInvoke).booleanValue()) {
                mVar.f9350s.f5711s = true;
                lVar.f9344s = null;
                lVar.f9345t = null;
                lVar.f9348w = 3;
                if (mVar.f9351t.e(obj, lVar) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i10 == 1) {
                c6.w(objInvoke);
            }
            if (i10 == 2) {
                obj = lVar.f9345t;
                mVar = lVar.f9344s;
                c6.w(objInvoke);
                if (!((Boolean) objInvoke).booleanValue()) {
                    mVar.f9350s.f5711s = true;
                    lVar.f9344s = null;
                    lVar.f9345t = null;
                    lVar.f9348w = 3;
                    if (mVar.f9351t.e(obj, lVar) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(objInvoke);
            }
        }
        return lVar2;
    }
}
