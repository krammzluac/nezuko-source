package d;

import android.view.MenuItem;
import android.view.ViewGroup;
import java.util.WeakHashMap;
import r2.i1;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class v implements h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h.b f3774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f3775b;

    public v(c0 c0Var, h.b bVar) {
        this.f3775b = c0Var;
        this.f3774a = bVar;
    }

    @Override // h.b
    public final boolean a(h.c cVar, MenuItem menuItem) {
        return this.f3774a.a(cVar, menuItem);
    }

    @Override // h.b
    public final boolean b(h.c cVar, i.o oVar) {
        ViewGroup viewGroup = this.f3775b.L;
        WeakHashMap weakHashMap = y0.f7923a;
        r2.l0.c(viewGroup);
        return this.f3774a.b(cVar, oVar);
    }

    @Override // h.b
    public final void c(h.c cVar) {
        this.f3774a.c(cVar);
        c0 c0Var = this.f3775b;
        if (c0Var.H != null) {
            c0Var.f3631w.getDecorView().removeCallbacks(c0Var.I);
        }
        if (c0Var.G != null) {
            i1 i1Var = c0Var.J;
            if (i1Var != null) {
                i1Var.b();
            }
            i1 i1VarA = y0.a(c0Var.G);
            i1VarA.a(0.0f);
            c0Var.J = i1VarA;
            i1VarA.d(new u(2, this));
        }
        q qVar = c0Var.f3633y;
        if (qVar != null) {
            qVar.onSupportActionModeFinished(c0Var.F);
        }
        c0Var.F = null;
        ViewGroup viewGroup = c0Var.L;
        WeakHashMap weakHashMap = y0.f7923a;
        r2.l0.c(viewGroup);
    }

    @Override // h.b
    public final boolean d(h.c cVar, i.o oVar) {
        return this.f3774a.d(cVar, oVar);
    }
}
