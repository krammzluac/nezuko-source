package c0;

import java.util.List;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class o1 implements h1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final h1 f2574s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e1 f2575t = new e1();

    public o1(h1 h1Var) {
        this.f2574s = h1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // c0.h1
    public final Object G(i7.c cVar, c7.e eVar) {
        n1 n1Var;
        Object objP;
        o1 o1Var;
        if (eVar instanceof n1) {
            n1Var = (n1) eVar;
            int i9 = n1Var.f2565w;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                n1Var.f2565w = i9 - Integer.MIN_VALUE;
            } else {
                n1Var = new n1(this, eVar);
            }
        } else {
            n1Var = new n1(this, eVar);
        }
        Object objG = n1Var.f2563u;
        d7.a aVar = d7.a.f4017s;
        int i10 = n1Var.f2565w;
        if (i10 != 0) {
            if (i10 == 1) {
                cVar = n1Var.f2562t;
                o1Var = n1Var.f2561s;
                c6.w(objG);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(objG);
            }
        }
        c6.w(objG);
        e1 e1Var = this.f2575t;
        n1Var.f2561s = this;
        n1Var.f2562t = cVar;
        n1Var.f2565w = 1;
        if (e1Var.b()) {
            objP = y6.l.f10897a;
        } else {
            s7.h hVar = new s7.h(1, v4.d.N(n1Var));
            hVar.q();
            synchronized (e1Var.f2468c) {
                ((List) e1Var.f2469d).add(hVar);
            }
            hVar.n(new r.p(e1Var, 11, hVar));
            objP = hVar.p();
            if (objP != aVar) {
                objP = y6.l.f10897a;
            }
        }
        if (objP == aVar) {
            return aVar;
        }
        o1Var = this;
        h1 h1Var = o1Var.f2574s;
        n1Var.f2561s = null;
        n1Var.f2562t = null;
        n1Var.f2565w = 2;
        objG = h1Var.G(cVar, n1Var);
        return objG == aVar ? aVar : objG;
    }

    @Override // c7.j
    public final c7.j H(c7.j jVar) {
        v4.d.m(jVar, "context");
        return c6.u(this, jVar);
    }

    public final void c() {
        e1 e1Var = this.f2575t;
        synchronized (e1Var.f2468c) {
            e1Var.f2467b = false;
        }
    }

    @Override // c7.j
    public final c7.h f(c7.i iVar) {
        v4.d.m(iVar, "key");
        return i8.d.y(this, iVar);
    }

    @Override // c7.h
    public final c7.i getKey() {
        return l.f2534t;
    }

    @Override // c7.j
    public final c7.j q(c7.i iVar) {
        v4.d.m(iVar, "key");
        return i8.d.N(this, iVar);
    }

    @Override // c7.j
    public final Object y(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }
}
