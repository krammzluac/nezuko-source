package i;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.recyclerview.widget.p0;

/* JADX INFO: loaded from: classes.dex */
public final class k implements c0, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Context f5064s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public LayoutInflater f5065t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public o f5066u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ExpandedMenuView f5067v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public b0 f5068w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public j f5069x;

    public k(Context context) {
        this.f5064s = context;
        this.f5065t = LayoutInflater.from(context);
    }

    @Override // i.c0
    public final void a(o oVar, boolean z) {
        b0 b0Var = this.f5068w;
        if (b0Var != null) {
            b0Var.a(oVar, z);
        }
    }

    @Override // i.c0
    public final boolean c(q qVar) {
        return false;
    }

    @Override // i.c0
    public final boolean d() {
        return false;
    }

    @Override // i.c0
    public final void e(Context context, o oVar) {
        if (this.f5064s != null) {
            this.f5064s = context;
            if (this.f5065t == null) {
                this.f5065t = LayoutInflater.from(context);
            }
        }
        this.f5066u = oVar;
        j jVar = this.f5069x;
        if (jVar != null) {
            jVar.notifyDataSetChanged();
        }
    }

    @Override // i.c0
    public final void f(b0 b0Var) {
        this.f5068w = b0Var;
    }

    @Override // i.c0
    public final boolean g(q qVar) {
        return false;
    }

    @Override // i.c0
    public final void h() {
        j jVar = this.f5069x;
        if (jVar != null) {
            jVar.notifyDataSetChanged();
        }
    }

    @Override // i.c0
    public final boolean j(i0 i0Var) {
        if (!i0Var.hasVisibleItems()) {
            return false;
        }
        p pVar = new p();
        pVar.f5101s = i0Var;
        Context context = i0Var.f5077a;
        p0 p0Var = new p0(context);
        k kVar = new k(((d.i) p0Var.f1840t).f3665a);
        pVar.f5103u = kVar;
        kVar.f5068w = pVar;
        i0Var.b(kVar, context);
        k kVar2 = pVar.f5103u;
        if (kVar2.f5069x == null) {
            kVar2.f5069x = new j(kVar2);
        }
        j jVar = kVar2.f5069x;
        d.i iVar = (d.i) p0Var.f1840t;
        iVar.f3677m = jVar;
        iVar.f3678n = pVar;
        View view = i0Var.f5091o;
        if (view != null) {
            iVar.f3669e = view;
        } else {
            iVar.f3667c = i0Var.f5090n;
            p0Var.n(i0Var.f5089m);
        }
        ((d.i) p0Var.f1840t).f3676l = pVar;
        d.m mVarA = p0Var.a();
        pVar.f5102t = mVarA;
        mVarA.setOnDismissListener(pVar);
        WindowManager.LayoutParams attributes = pVar.f5102t.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        pVar.f5102t.show();
        b0 b0Var = this.f5068w;
        if (b0Var == null) {
            return true;
        }
        b0Var.d(i0Var);
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j5) {
        this.f5066u.q(this.f5069x.getItem(i9), this, 0);
    }
}
