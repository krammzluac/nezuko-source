package a0;

import q.f1;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class k extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f64s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ p f65t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar, c7.e eVar) {
        super(2, eVar);
        this.f65t = pVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new k(this.f65t, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f64s;
        if (i9 == 0) {
            c6.w(obj);
            q.c cVar = this.f65t.f81h;
            Float f9 = new Float(1.0f);
            f1 f1VarZ = i8.d.Z(225, q.y.f7327a, 2);
            this.f64s = 1;
            if (q.c.b(cVar, f9, f1VarZ, this) == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6.w(obj);
        }
        return y6.l.f10897a;
    }
}
