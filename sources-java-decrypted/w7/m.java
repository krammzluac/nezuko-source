package w7;

import s7.g1;
import s7.x0;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class m implements v7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ j7.s f10477s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ s7.y f10478t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ o f10479u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ v7.f f10480v;

    public m(j7.s sVar, s7.y yVar, o oVar, v7.f fVar) {
        this.f10477s = sVar;
        this.f10478t = yVar;
        this.f10479u = oVar;
        this.f10480v = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // v7.f
    public final Object e(Object obj, c7.e eVar) {
        l lVar;
        m mVar;
        if (eVar instanceof l) {
            lVar = (l) eVar;
            int i9 = lVar.f10476w;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                lVar.f10476w = i9 - Integer.MIN_VALUE;
            } else {
                lVar = new l(this, eVar);
            }
        } else {
            lVar = new l(this, eVar);
        }
        Object obj2 = lVar.f10474u;
        d7.a aVar = d7.a.f4017s;
        int i10 = lVar.f10476w;
        if (i10 == 0) {
            c6.w(obj2);
            x0 x0Var = (x0) this.f10477s.f5715s;
            if (x0Var != null) {
                x0Var.a(new androidx.lifecycle.q());
                lVar.f10472s = this;
                lVar.f10473t = obj;
                lVar.getClass();
                lVar.f10476w = 1;
                if (((g1) x0Var).S(lVar) == aVar) {
                    return aVar;
                }
            }
            mVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = lVar.f10473t;
            mVar = lVar.f10472s;
            c6.w(obj2);
        }
        mVar.f10477s.f5715s = j7.v.o(mVar.f10478t, null, 4, new k(mVar.f10479u, mVar.f10480v, obj, null), 1);
        return y6.l.f10897a;
    }
}
