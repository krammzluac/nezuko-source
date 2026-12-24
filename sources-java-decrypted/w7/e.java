package w7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class e extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10454s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f10455t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ v7.f f10456u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ g f10457v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(c7.e eVar, v7.f fVar, g gVar) {
        super(2, eVar);
        this.f10456u = fVar;
        this.f10457v = gVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        e eVar2 = new e(eVar, this.f10456u, this.f10457v);
        eVar2.f10455t = obj;
        return eVar2;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f10454s;
        y6.l lVar = y6.l.f10897a;
        if (i9 == 0) {
            c6.w(obj);
            s7.y yVar = (s7.y) this.f10455t;
            g gVar = this.f10457v;
            int i10 = gVar.f10462t;
            if (i10 == -3) {
                i10 = -2;
            }
            i7.e fVar = new f(gVar, null);
            u7.n nVar = new u7.n(v4.d.W(yVar, gVar.f10461s), s7.z.b(i10, gVar.f10463u, 4));
            nVar.f0(3, nVar, fVar);
            this.f10454s = 1;
            Object objI = j7.v.i(this.f10456u, nVar, true, this);
            if (objI != aVar) {
                objI = lVar;
            }
            if (objI == aVar) {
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
