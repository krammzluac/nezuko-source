package t;

import c0.j1;
import java.util.ArrayList;
import s7.y;
import v7.b0;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class g extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8694s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ l f8695t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ j1 f8696u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar, j1 j1Var, c7.e eVar) {
        super(2, eVar);
        this.f8695t = lVar;
        this.f8696u = j1Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new g(this.f8695t, this.f8696u, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f8694s;
        if (i9 == 0) {
            c6.w(obj);
            ArrayList arrayList = new ArrayList();
            b0 b0Var = ((m) this.f8695t).f8701a;
            f fVar = new f(arrayList, this.f8696u, 0);
            this.f8694s = 1;
            b0Var.getClass();
            if (b0.m(b0Var, fVar, this) == aVar) {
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
