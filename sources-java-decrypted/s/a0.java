package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7.f f8007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i7.f f8008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0.j1 f8009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t.m f8010d;

    public a0(i7.f fVar, i7.f fVar2, c0.j1 j1Var, t.m mVar) {
        v4.d.m(fVar, "onDragStarted");
        v4.d.m(fVar2, "onDragStopped");
        v4.d.m(j1Var, "dragStartInteraction");
        this.f8007a = fVar;
        this.f8008b = fVar2;
        this.f8009c = j1Var;
        this.f8010d = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(s7.y yVar, c7.e eVar) {
        x xVar;
        a0 a0Var;
        w1.l lVar;
        if (eVar instanceof x) {
            xVar = (x) eVar;
            int i9 = xVar.f8305w;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                xVar.f8305w = i9 - Integer.MIN_VALUE;
            } else {
                xVar = new x(this, eVar);
            }
        } else {
            xVar = new x(this, eVar);
        }
        Object obj = xVar.f8303u;
        d7.a aVar = d7.a.f4017s;
        int i10 = xVar.f8305w;
        if (i10 != 0) {
            if (i10 == 1) {
                yVar = xVar.f8302t;
                a0Var = xVar.f8301s;
                c6.w(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(obj);
            }
            return y6.l.f10897a;
        }
        c6.w(obj);
        t.b bVar = (t.b) ((c0.n2) this.f8009c).getValue();
        if (bVar != null) {
            t.m mVar = this.f8010d;
            if (mVar != null) {
                t.a aVar2 = new t.a(bVar);
                xVar.f8301s = this;
                xVar.f8302t = yVar;
                xVar.f8305w = 1;
                if (mVar.a(aVar2, xVar) == aVar) {
                    return aVar;
                }
            }
            a0Var = this;
        } else {
            a0Var = this;
        }
        lVar = new w1.l(w1.l.f9620b);
        xVar.f8301s = null;
        xVar.f8302t = null;
        xVar.f8305w = 2;
        if (a0Var.f8008b.invoke(yVar, lVar, xVar) == aVar) {
            return aVar;
        }
        return y6.l.f10897a;
        ((c0.n2) a0Var.f8009c).a(null);
        lVar = new w1.l(w1.l.f9620b);
        xVar.f8301s = null;
        xVar.f8302t = null;
        xVar.f8305w = 2;
        if (a0Var.f8008b.invoke(yVar, lVar, xVar) == aVar) {
            return aVar;
        }
        return y6.l.f10897a;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(s7.y yVar, o oVar, c7.e eVar) {
        y yVar2;
        a0 a0Var;
        t.m mVar;
        t.b bVar;
        a0 a0Var2;
        s7.y yVar3;
        t.b bVar2;
        r0.c cVar;
        if (eVar instanceof y) {
            yVar2 = (y) eVar;
            int i9 = yVar2.f8330y;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                yVar2.f8330y = i9 - Integer.MIN_VALUE;
            } else {
                yVar2 = new y(this, eVar);
            }
        } else {
            yVar2 = new y(this, eVar);
        }
        Object obj = yVar2.f8328w;
        d7.a aVar = d7.a.f4017s;
        int i10 = yVar2.f8330y;
        if (i10 != 0) {
            if (i10 == 1) {
                oVar = yVar2.f8326u;
                yVar = yVar2.f8325t;
                a0Var = yVar2.f8324s;
                c6.w(obj);
            } else if (i10 == 2) {
                bVar2 = yVar2.f8327v;
                oVar = yVar2.f8326u;
                yVar3 = yVar2.f8325t;
                a0Var2 = yVar2.f8324s;
                c6.w(obj);
                bVar = bVar2;
                yVar = yVar3;
                a0Var = a0Var2;
                ((c0.n2) a0Var.f8009c).a(bVar);
                cVar = new r0.c(oVar.f8188c);
                yVar2.f8324s = null;
                yVar2.f8325t = null;
                yVar2.f8326u = null;
                yVar2.f8327v = null;
                yVar2.f8330y = 3;
                if (a0Var.f8007a.invoke(yVar, cVar, yVar2) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(obj);
            }
            return y6.l.f10897a;
        }
        c6.w(obj);
        t.b bVar3 = (t.b) ((c0.n2) this.f8009c).getValue();
        if (bVar3 != null && (mVar = this.f8010d) != null) {
            t.a aVar2 = new t.a(bVar3);
            yVar2.f8324s = this;
            yVar2.f8325t = yVar;
            yVar2.f8326u = oVar;
            yVar2.f8330y = 1;
            if (mVar.a(aVar2, yVar2) == aVar) {
                return aVar;
            }
        }
        a0Var = this;
        bVar = new t.b();
        t.m mVar2 = a0Var.f8010d;
        if (mVar2 != null) {
            yVar2.f8324s = a0Var;
            yVar2.f8325t = yVar;
            yVar2.f8326u = oVar;
            yVar2.f8327v = bVar;
            yVar2.f8330y = 2;
            if (mVar2.a(bVar, yVar2) == aVar) {
                return aVar;
            }
            a0Var2 = a0Var;
            yVar3 = yVar;
            bVar2 = bVar;
            bVar = bVar2;
            yVar = yVar3;
            a0Var = a0Var2;
        }
        ((c0.n2) a0Var.f8009c).a(bVar);
        cVar = new r0.c(oVar.f8188c);
        yVar2.f8324s = null;
        yVar2.f8325t = null;
        yVar2.f8326u = null;
        yVar2.f8327v = null;
        yVar2.f8330y = 3;
        if (a0Var.f8007a.invoke(yVar, cVar, yVar2) == aVar) {
            return aVar;
        }
        return y6.l.f10897a;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(s7.y yVar, p pVar, c7.e eVar) {
        z zVar;
        a0 a0Var;
        w1.l lVar;
        if (eVar instanceof z) {
            zVar = (z) eVar;
            int i9 = zVar.f8347x;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zVar.f8347x = i9 - Integer.MIN_VALUE;
            } else {
                zVar = new z(this, eVar);
            }
        } else {
            zVar = new z(this, eVar);
        }
        Object obj = zVar.f8345v;
        d7.a aVar = d7.a.f4017s;
        int i10 = zVar.f8347x;
        if (i10 != 0) {
            if (i10 == 1) {
                pVar = zVar.f8344u;
                yVar = zVar.f8343t;
                a0Var = zVar.f8342s;
                c6.w(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(obj);
            }
            return y6.l.f10897a;
        }
        c6.w(obj);
        t.b bVar = (t.b) ((c0.n2) this.f8009c).getValue();
        if (bVar != null) {
            t.m mVar = this.f8010d;
            if (mVar != null) {
                t.c cVar = new t.c(bVar);
                zVar.f8342s = this;
                zVar.f8343t = yVar;
                zVar.f8344u = pVar;
                zVar.f8347x = 1;
                if (mVar.a(cVar, zVar) == aVar) {
                    return aVar;
                }
            }
            a0Var = this;
        } else {
            a0Var = this;
        }
        lVar = new w1.l(pVar.f8200c);
        zVar.f8342s = null;
        zVar.f8343t = null;
        zVar.f8344u = null;
        zVar.f8347x = 2;
        if (a0Var.f8008b.invoke(yVar, lVar, zVar) == aVar) {
            return aVar;
        }
        return y6.l.f10897a;
        ((c0.n2) a0Var.f8009c).a(null);
        lVar = new w1.l(pVar.f8200c);
        zVar.f8342s = null;
        zVar.f8343t = null;
        zVar.f8344u = null;
        zVar.f8347x = 2;
        if (a0Var.f8008b.invoke(yVar, lVar, zVar) == aVar) {
            return aVar;
        }
        return y6.l.f10897a;
    }
}
