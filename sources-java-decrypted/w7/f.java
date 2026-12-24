package w7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class f extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10458s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f10459t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ g f10460u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, c7.e eVar) {
        super(2, eVar);
        this.f10460u = gVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        f fVar = new f(this.f10460u, eVar);
        fVar.f10459t = obj;
        return fVar;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((u7.o) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f10458s;
        y6.l lVar = y6.l.f10897a;
        if (i9 == 0) {
            c6.w(obj);
            u7.o oVar = (u7.o) this.f10459t;
            this.f10458s = 1;
            i iVar = (i) this.f10460u;
            iVar.getClass();
            Object objG = iVar.g(new x(oVar), this);
            if (objG != aVar) {
                objG = lVar;
            }
            if (objG == aVar) {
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
