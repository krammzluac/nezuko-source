package y3;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class w extends r {
    public int R;
    public ArrayList P = new ArrayList();
    public boolean Q = true;
    public boolean S = false;
    public int T = 0;

    @Override // y3.r
    public final void A(long j5) {
        ArrayList arrayList;
        this.f10800u = j5;
        if (j5 < 0 || (arrayList = this.P) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((r) this.P.get(i9)).A(j5);
        }
    }

    @Override // y3.r
    public final void B(i8.l lVar) {
        this.K = lVar;
        this.T |= 8;
        int size = this.P.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((r) this.P.get(i9)).B(lVar);
        }
    }

    @Override // y3.r
    public final void C(TimeInterpolator timeInterpolator) {
        this.T |= 1;
        ArrayList arrayList = this.P;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                ((r) this.P.get(i9)).C(timeInterpolator);
            }
        }
        this.f10801v = timeInterpolator;
    }

    @Override // y3.r
    public final void D(v1.s sVar) {
        super.D(sVar);
        this.T |= 4;
        if (this.P != null) {
            for (int i9 = 0; i9 < this.P.size(); i9++) {
                ((r) this.P.get(i9)).D(sVar);
            }
        }
    }

    @Override // y3.r
    public final void E() {
        this.T |= 2;
        int size = this.P.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((r) this.P.get(i9)).E();
        }
    }

    @Override // y3.r
    public final void F(long j5) {
        this.f10799t = j5;
    }

    @Override // y3.r
    public final String H(String str) {
        String strH = super.H(str);
        for (int i9 = 0; i9 < this.P.size(); i9++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strH);
            sb.append("\n");
            sb.append(((r) this.P.get(i9)).H(str + "  "));
            strH = sb.toString();
        }
        return strH;
    }

    public final void I(r rVar) {
        this.P.add(rVar);
        rVar.A = this;
        long j5 = this.f10800u;
        if (j5 >= 0) {
            rVar.A(j5);
        }
        if ((this.T & 1) != 0) {
            rVar.C(this.f10801v);
        }
        if ((this.T & 2) != 0) {
            rVar.E();
        }
        if ((this.T & 4) != 0) {
            rVar.D(this.L);
        }
        if ((this.T & 8) != 0) {
            rVar.B(this.K);
        }
    }

    @Override // y3.r
    public final void a(q qVar) {
        super.a(qVar);
    }

    @Override // y3.r
    public final void b(View view) {
        for (int i9 = 0; i9 < this.P.size(); i9++) {
            ((r) this.P.get(i9)).b(view);
        }
        this.f10803x.add(view);
    }

    @Override // y3.r
    public final void d() {
        super.d();
        int size = this.P.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((r) this.P.get(i9)).d();
        }
    }

    @Override // y3.r
    public final void e(y yVar) {
        if (t(yVar.f10815b)) {
            for (r rVar : this.P) {
                if (rVar.t(yVar.f10815b)) {
                    rVar.e(yVar);
                    yVar.f10816c.add(rVar);
                }
            }
        }
    }

    @Override // y3.r
    public final void g(y yVar) {
        int size = this.P.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((r) this.P.get(i9)).g(yVar);
        }
    }

    @Override // y3.r
    public final void h(y yVar) {
        if (t(yVar.f10815b)) {
            for (r rVar : this.P) {
                if (rVar.t(yVar.f10815b)) {
                    rVar.h(yVar);
                    yVar.f10816c.add(rVar);
                }
            }
        }
    }

    @Override // y3.r
    /* JADX INFO: renamed from: k */
    public final r clone() {
        w wVar = (w) super.clone();
        wVar.P = new ArrayList();
        int size = this.P.size();
        for (int i9 = 0; i9 < size; i9++) {
            r rVarClone = ((r) this.P.get(i9)).clone();
            wVar.P.add(rVarClone);
            rVarClone.A = wVar;
        }
        return wVar;
    }

    @Override // y3.r
    public final void m(ViewGroup viewGroup, h.h hVar, h.h hVar2, ArrayList arrayList, ArrayList arrayList2) {
        long j5 = this.f10799t;
        int size = this.P.size();
        for (int i9 = 0; i9 < size; i9++) {
            r rVar = (r) this.P.get(i9);
            if (j5 > 0 && (this.Q || i9 == 0)) {
                long j9 = rVar.f10799t;
                if (j9 > 0) {
                    rVar.F(j9 + j5);
                } else {
                    rVar.F(j5);
                }
            }
            rVar.m(viewGroup, hVar, hVar2, arrayList, arrayList2);
        }
    }

    @Override // y3.r
    public final void v(View view) {
        super.v(view);
        int size = this.P.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((r) this.P.get(i9)).v(view);
        }
    }

    @Override // y3.r
    public final void w(q qVar) {
        super.w(qVar);
    }

    @Override // y3.r
    public final void x(View view) {
        for (int i9 = 0; i9 < this.P.size(); i9++) {
            ((r) this.P.get(i9)).x(view);
        }
        this.f10803x.remove(view);
    }

    @Override // y3.r
    public final void y(ViewGroup viewGroup) {
        super.y(viewGroup);
        int size = this.P.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((r) this.P.get(i9)).y(viewGroup);
        }
    }

    @Override // y3.r
    public final void z() {
        if (this.P.isEmpty()) {
            G();
            n();
            return;
        }
        v vVar = new v();
        vVar.f10810a = this;
        Iterator it = this.P.iterator();
        while (it.hasNext()) {
            ((r) it.next()).a(vVar);
        }
        this.R = this.P.size();
        if (this.Q) {
            Iterator it2 = this.P.iterator();
            while (it2.hasNext()) {
                ((r) it2.next()).z();
            }
            return;
        }
        for (int i9 = 1; i9 < this.P.size(); i9++) {
            ((r) this.P.get(i9 - 1)).a(new g(this, 2, (r) this.P.get(i9)));
        }
        r rVar = (r) this.P.get(0);
        if (rVar != null) {
            rVar.z();
        }
    }
}
