package a1;

import c0.e0;
import c0.m1;
import c0.v2;
import n0.o;
import r.j0;
import s7.y;
import w1.l;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class g implements f1.d, f1.g, a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final d f132s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final a f133t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final m1 f134u;

    public g(d dVar, a aVar) {
        v4.d.m(aVar, "connection");
        this.f132s = dVar;
        this.f133t = aVar;
        dVar.f118a = new j0(10, this);
        this.f134u = e0.z(null, v2.f2645a);
    }

    @Override // n0.o
    public final /* synthetic */ o c(o oVar) {
        return a2.a.b(this, oVar);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // a1.a
    public final Object d(long j5, c7.e eVar) {
        f fVar;
        long j9;
        g gVar;
        long j10;
        if (eVar instanceof f) {
            fVar = (f) eVar;
            int i9 = fVar.f131w;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                fVar.f131w = i9 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, eVar);
            }
        } else {
            fVar = new f(this, eVar);
        }
        Object objD = fVar.f129u;
        d7.a aVar = d7.a.f4017s;
        int i10 = fVar.f131w;
        if (i10 != 0) {
            if (i10 == 1) {
                j5 = fVar.f128t;
                gVar = fVar.f127s;
                c6.w(objD);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = fVar.f128t;
                c6.w(objD);
            }
            return new l(l.e(j10, ((l) objD).f9622a));
        }
        c6.w(objD);
        g gVarK = k();
        if (gVarK != null) {
            fVar.f127s = this;
            fVar.f128t = j5;
            fVar.f131w = 1;
            objD = gVarK.d(j5, fVar);
            if (objD == aVar) {
                return aVar;
            }
            gVar = this;
        } else {
            j9 = l.f9620b;
            gVar = this;
        }
        long j11 = j5;
        j10 = j9;
        a aVar2 = gVar.f133t;
        long jD = l.d(j11, j10);
        fVar.f127s = null;
        fVar.f128t = j10;
        fVar.f131w = 2;
        objD = aVar2.d(jD, fVar);
        if (objD == aVar) {
            return aVar;
        }
        return new l(l.e(j10, ((l) objD).f9622a));
        j9 = ((l) objD).f9622a;
        long j12 = j5;
        j10 = j9;
        a aVar3 = gVar.f133t;
        long jD2 = l.d(j12, j10);
        fVar.f127s = null;
        fVar.f128t = j10;
        fVar.f131w = 2;
        objD = aVar3.d(jD2, fVar);
        if (objD == aVar) {
            return aVar;
        }
        return new l(l.e(j10, ((l) objD).f9622a));
    }

    @Override // a1.a
    public final long e(long j5, int i9) {
        long jE;
        g gVarK = k();
        if (gVarK != null) {
            jE = gVarK.e(j5, i9);
        } else {
            int i10 = r0.c.f7786e;
            jE = r0.c.f7783b;
        }
        return r0.c.f(jE, this.f133t.e(r0.c.e(j5, jE), i9));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // a1.a
    public final Object f(long j5, long j9, c7.e eVar) {
        e eVar2;
        long j10;
        long j11;
        g gVar;
        long j12;
        long j13;
        long j14;
        if (eVar instanceof e) {
            eVar2 = (e) eVar;
            int i9 = eVar2.f126x;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                eVar2.f126x = i9 - Integer.MIN_VALUE;
            } else {
                eVar2 = new e(this, eVar);
            }
        } else {
            eVar2 = new e(this, eVar);
        }
        Object objF = eVar2.f124v;
        d7.a aVar = d7.a.f4017s;
        int i10 = eVar2.f126x;
        if (i10 != 0) {
            if (i10 == 1) {
                long j15 = eVar2.f123u;
                long j16 = eVar2.f122t;
                gVar = eVar2.f121s;
                c6.w(objF);
                j11 = j15;
                j10 = j16;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j14 = eVar2.f122t;
                c6.w(objF);
            }
            j13 = ((l) objF).f9622a;
            j12 = j14;
            return new l(l.e(j12, j13));
        }
        c6.w(objF);
        a aVar2 = this.f133t;
        eVar2.f121s = this;
        j10 = j5;
        eVar2.f122t = j10;
        j11 = j9;
        eVar2.f123u = j11;
        eVar2.f126x = 1;
        objF = aVar2.f(j5, j9, eVar2);
        if (objF == aVar) {
            return aVar;
        }
        gVar = this;
        long j17 = ((l) objF).f9622a;
        g gVarK = gVar.k();
        if (gVarK != null) {
            long jE = l.e(j10, j17);
            long jD = l.d(j11, j17);
            eVar2.f121s = null;
            eVar2.f122t = j17;
            eVar2.f126x = 2;
            objF = gVarK.f(jE, jD, eVar2);
            if (objF == aVar) {
                return aVar;
            }
            j14 = j17;
            j13 = ((l) objF).f9622a;
            j12 = j14;
        } else {
            j12 = j17;
            j13 = l.f9620b;
        }
        return new l(l.e(j12, j13));
    }

    @Override // a1.a
    public final long g(int i9, long j5, long j9) {
        long jG;
        long jG2 = this.f133t.g(i9, j5, j9);
        g gVarK = k();
        if (gVarK != null) {
            jG = gVarK.g(i9, r0.c.f(j5, jG2), r0.c.e(j9, jG2));
        } else {
            int i10 = r0.c.f7786e;
            jG = r0.c.f7783b;
        }
        return r0.c.f(jG2, jG);
    }

    @Override // f1.g
    public final f1.i getKey() {
        return i.f136a;
    }

    @Override // f1.g
    public final Object getValue() {
        return this;
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    public final y i() {
        y yVarI;
        g gVarK = k();
        if ((gVarK == null || (yVarI = gVarK.i()) == null) && (yVarI = this.f132s.f119b) == null) {
            throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        return yVarI;
    }

    @Override // f1.d
    public final void j(f1.h hVar) {
        v4.d.m(hVar, "scope");
        this.f134u.a((g) hVar.g(i.f136a));
        this.f132s.f120c = k();
    }

    public final g k() {
        return (g) this.f134u.getValue();
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }
}
