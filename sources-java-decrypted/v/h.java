package v;

import r.x;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0.h f9071a;

    public h() {
        d0.h hVar = new d0.h();
        hVar.f3807s = new i[16];
        hVar.f3809u = 0;
        this.f9071a = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0075 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        if (r13 >= r2) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        if (r7 != r6) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r0.d dVar, c7.e eVar) {
        g gVar;
        int i9;
        Object[] objArr;
        d7.a aVar;
        r0.d dVar2;
        int i10;
        if (eVar instanceof g) {
            gVar = (g) eVar;
            int i11 = gVar.f9070y;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                gVar.f9070y = i11 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, eVar);
            }
        } else {
            gVar = new g(this, eVar);
        }
        Object obj = gVar.f9068w;
        d7.a aVar2 = d7.a.f4017s;
        int i12 = gVar.f9070y;
        y6.l lVar = y6.l.f10897a;
        if (i12 == 0) {
            c6.w(obj);
            d0.h hVar = this.f9071a;
            i9 = hVar.f3809u;
            if (i9 > 0) {
                objArr = hVar.f3807s;
                aVar = aVar2;
                dVar2 = dVar;
                i10 = 0;
                i iVar = (i) objArr[i10];
                gVar.f9064s = dVar2;
                gVar.f9065t = objArr;
                gVar.f9066u = i9;
                gVar.f9067v = i10;
                gVar.f9070y = 1;
                e eVar2 = iVar.f9060t;
                if (eVar2 == null) {
                    eVar2 = iVar.f9059s;
                }
                e1.l lVarE = iVar.e();
                if (lVarE != null && (r7 = eVar2.d(lVarE, new x(dVar2, 2, iVar), gVar)) == aVar2) {
                    if (lVar == aVar) {
                        return aVar;
                    }
                } else if (lVar == aVar) {
                    return aVar;
                }
                i10++;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = gVar.f9067v;
            i9 = gVar.f9066u;
            objArr = gVar.f9065t;
            r0.d dVar3 = gVar.f9064s;
            c6.w(obj);
            dVar2 = dVar3;
            aVar = aVar2;
            i10++;
        }
        return lVar;
    }
}
