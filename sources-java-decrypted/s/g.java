package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class g extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j7.p f8076s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8077t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ float f8078u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ h f8079v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ d1 f8080w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(float f9, h hVar, d1 d1Var, c7.e eVar) {
        super(2, eVar);
        this.f8078u = f9;
        this.f8079v = hVar;
        this.f8080w = d1Var;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new g(this.f8078u, this.f8079v, this.f8080w, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        float f9;
        j7.p pVar;
        Object obj2 = d7.a.f4017s;
        int i9 = this.f8077t;
        if (i9 == 0) {
            c6.w(obj);
            f9 = this.f8078u;
            if (Math.abs(f9) > 1.0f) {
                j7.p pVar2 = new j7.p();
                pVar2.f5712s = f9;
                j7.p pVar3 = new j7.p();
                q.m mVar = new q.m(q.h1.f7191a, Float.valueOf(0.0f), new q.n(f9), Long.MIN_VALUE, Long.MIN_VALUE, false);
                h hVar = this.f8079v;
                q.v vVar = hVar.f8094a;
                q.a aVar = new q.a(pVar3, this.f8080w, pVar2, hVar, 1);
                this.f8076s = pVar2;
                this.f8077t = 1;
                Object objC = i8.d.c(mVar, new q.u(vVar, mVar.f7242s, mVar.f7243t.getValue(), mVar.f7244u), Long.MIN_VALUE, aVar, this);
                if (objC != obj2) {
                    objC = y6.l.f10897a;
                }
                if (objC == obj2) {
                    return obj2;
                }
                pVar = pVar2;
            }
            return new Float(f9);
        }
        if (i9 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        pVar = this.f8076s;
        c6.w(obj);
        f9 = pVar.f5712s;
        return new Float(f9);
    }
}
