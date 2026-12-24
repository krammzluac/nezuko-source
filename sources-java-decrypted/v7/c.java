package v7;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9303s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f9304t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f9305u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Object f9306v;

    public c(d dVar, j7.s sVar, f fVar) {
        this.f9304t = dVar;
        this.f9305u = sVar;
        this.f9306v = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    @Override // v7.f
    public final Object e(Object obj, c7.e eVar) {
        b bVar;
        y6.l lVar = y6.l.f10897a;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f9303s;
        Object obj2 = this.f9305u;
        Object obj3 = this.f9306v;
        Object obj4 = this.f9304t;
        switch (i9) {
            case 0:
                if (eVar instanceof b) {
                    bVar = (b) eVar;
                    int i10 = bVar.f9299u;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        bVar.f9299u = i10 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, eVar);
                    }
                } else {
                    bVar = new b(this, eVar);
                }
                Object obj5 = bVar.f9297s;
                int i11 = bVar.f9299u;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6.w(obj5);
                    return lVar;
                }
                c6.w(obj5);
                d dVar = (d) obj4;
                Object objInvoke = dVar.f9311t.invoke(obj);
                j7.s sVar = (j7.s) obj2;
                Object obj6 = sVar.f5715s;
                if (obj6 != w7.c.f10453b && ((Boolean) dVar.f9312u.invoke(obj6, objInvoke)).booleanValue()) {
                    return lVar;
                }
                sVar.f5715s = objInvoke;
                bVar.f9299u = 1;
                return ((f) obj3).e(obj, bVar) == aVar ? aVar : lVar;
            default:
                Object objX0 = v4.d.x0((c7.j) obj4, obj, obj2, (i7.e) obj3, eVar);
                return objX0 == aVar ? objX0 : lVar;
        }
    }

    public c(f fVar, c7.j jVar) {
        this.f9304t = jVar;
        this.f9305u = x7.a.d(jVar);
        this.f9306v = new w7.a0(fVar, null);
    }
}
