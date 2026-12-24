package v;

import s7.y;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class m extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9076s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ p f9077t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ i7.a f9078u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, i7.a aVar, c7.e eVar) {
        super(2, eVar);
        this.f9077t = pVar;
        this.f9078u = aVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new m(this.f9077t, this.f9078u, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((m) create((y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f9076s;
        y6.l lVar = y6.l.f10897a;
        if (i9 == 0) {
            c6.w(obj);
            p pVar = this.f9077t;
            e eVar = pVar.f9060t;
            if (eVar == null) {
                eVar = pVar.f9059s;
            }
            e1.l lVarE = pVar.e();
            if (lVarE == null) {
                return lVar;
            }
            this.f9076s = 1;
            if (eVar.d(lVarE, this.f9078u, this) == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return lVar;
    }
}
