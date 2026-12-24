package a0;

import q.f1;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class n extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f70s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ p f71t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, c7.e eVar) {
        super(2, eVar);
        this.f71t = pVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new n(this.f71t, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((n) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f70s;
        if (i9 == 0) {
            c6.w(obj);
            q.c cVar = this.f71t.f80g;
            Float f9 = new Float(0.0f);
            f1 f1VarZ = i8.d.Z(150, q.y.f7328b, 2);
            this.f70s = 1;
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
