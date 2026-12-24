package v;

import java.util.concurrent.CancellationException;
import s7.y;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class l extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f9072s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ p f9073t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ e1.l f9074u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ i7.a f9075v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, e1.l lVar, i7.a aVar, c7.e eVar) {
        super(2, eVar);
        this.f9073t = pVar;
        this.f9074u = lVar;
        this.f9075v = aVar;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new l(this.f9073t, this.f9074u, this.f9075v, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d6  */
    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        Object objP;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f9072s;
        y6.l lVar = y6.l.f10897a;
        if (i9 == 0) {
            c6.w(obj);
            p pVar = this.f9073t;
            j jVar = pVar.f9088v;
            if (jVar == null) {
                v4.d.q0("responder");
                throw null;
            }
            k kVar = new k(pVar, this.f9074u, this.f9075v);
            this.f9072s = 1;
            s.f fVar = (s.f) jVar;
            r0.d dVar = (r0.d) kVar.invoke();
            if (dVar == null || r0.c.a(fVar.i(dVar, fVar.B), r0.c.f7783b)) {
                objP = lVar;
            } else {
                s7.h hVar = new s7.h(1, v4.d.N(this));
                hVar.q();
                s.c cVar = new s.c(kVar, hVar);
                s.b bVar = fVar.f8060w;
                bVar.getClass();
                r0.d dVar2 = (r0.d) kVar.invoke();
                if (dVar2 == null) {
                    hVar.resumeWith(lVar);
                } else {
                    hVar.n(new r.p(bVar, 4, cVar));
                    d0.h hVar2 = bVar.f8016a;
                    int i10 = new o7.e(0, hVar2.f3809u - 1, 1).f6870t;
                    if (i10 < 0) {
                        hVar2.a(0, cVar);
                        break;
                    }
                    while (true) {
                        r0.d dVar3 = (r0.d) ((s.c) hVar2.f3807s[i10]).f8029a.invoke();
                        if (dVar3 != null) {
                            r0.d dVarD = dVar2.d(dVar3);
                            if (!v4.d.c(dVarD, dVar2)) {
                                if (!v4.d.c(dVarD, dVar3)) {
                                    CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                    int i11 = hVar2.f3809u - 1;
                                    if (i11 <= i10) {
                                        while (true) {
                                            ((s.c) hVar2.f3807s[i10]).f8030b.w(cancellationException);
                                            if (i11 == i10) {
                                                break;
                                            }
                                            i11++;
                                        }
                                    }
                                }
                            } else {
                                hVar2.a(i10 + 1, cVar);
                                break;
                            }
                        }
                        if (i10 == 0) {
                            hVar2.a(0, cVar);
                            break;
                        }
                        i10--;
                    }
                    if (!fVar.C) {
                        fVar.f();
                    }
                }
                objP = hVar.p();
                if (objP != aVar) {
                    objP = lVar;
                }
            }
            if (objP == aVar) {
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
