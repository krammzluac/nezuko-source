package s;

import java.util.concurrent.CancellationException;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class e extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8051s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f8052t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ f f8053u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, c7.e eVar) {
        super(2, eVar);
        this.f8053u = fVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        e eVar2 = new e(this.f8053u, eVar);
        eVar2.f8052t = obj;
        return eVar2;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8051s;
        f fVar = this.f8053u;
        try {
            try {
                if (i9 == 0) {
                    c6.w(obj);
                    s7.x0 x0VarC = s7.z.C(((s7.y) this.f8052t).l());
                    fVar.C = true;
                    r1 r1Var = fVar.f8058u;
                    d dVar = new d(fVar, x0VarC, null);
                    this.f8051s = 1;
                    if (r1Var.d(1, dVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6.w(obj);
                }
                fVar.f8060w.b();
                fVar.C = false;
                fVar.f8060w.a(null);
                fVar.A = false;
                return y6.l.f10897a;
            } catch (CancellationException e9) {
                throw e9;
            }
        } catch (Throwable th) {
            fVar.C = false;
            fVar.f8060w.a(null);
            fVar.A = false;
            throw th;
        }
    }
}
