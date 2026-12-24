package a1;

import r.j0;
import s7.y;
import w1.l;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i7.a f118a = new j0(9, this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y f119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f120c;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(long j5, long j9, c7.e eVar) {
        b bVar;
        long j10;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i9 = bVar.f114u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                bVar.f114u = i9 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, eVar);
            }
        } else {
            bVar = new b(this, eVar);
        }
        b bVar2 = bVar;
        Object objF = bVar2.f112s;
        d7.a aVar = d7.a.f4017s;
        int i10 = bVar2.f114u;
        if (i10 == 0) {
            c6.w(objF);
            a aVar2 = this.f120c;
            if (aVar2 != null) {
                bVar2.f114u = 1;
                objF = aVar2.f(j5, j9, bVar2);
                if (objF == aVar) {
                    return aVar;
                }
            } else {
                int i11 = l.f9621c;
                j10 = l.f9620b;
            }
            return new l(j10);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c6.w(objF);
        j10 = ((l) objF).f9622a;
        return new l(j10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j5, c7.e eVar) {
        c cVar;
        long j9;
        if (eVar instanceof c) {
            cVar = (c) eVar;
            int i9 = cVar.f117u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                cVar.f117u = i9 - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, eVar);
            }
        } else {
            cVar = new c(this, eVar);
        }
        Object objD = cVar.f115s;
        d7.a aVar = d7.a.f4017s;
        int i10 = cVar.f117u;
        if (i10 == 0) {
            c6.w(objD);
            a aVar2 = this.f120c;
            if (aVar2 != null) {
                cVar.f117u = 1;
                objD = aVar2.d(j5, cVar);
                if (objD == aVar) {
                    return aVar;
                }
            } else {
                int i11 = l.f9621c;
                j9 = l.f9620b;
            }
            return new l(j9);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c6.w(objD);
        j9 = ((l) objD).f9622a;
        return new l(j9);
    }
}
