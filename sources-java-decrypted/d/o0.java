package d;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends h.c implements i.m {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Context f3736u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final i.o f3737v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public h.b f3738w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public WeakReference f3739x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ p0 f3740y;

    public o0(p0 p0Var, Context context, v vVar) {
        this.f3740y = p0Var;
        this.f3736u = context;
        this.f3738w = vVar;
        i.o oVar = new i.o(context);
        oVar.f5088l = 1;
        this.f3737v = oVar;
        oVar.f5081e = this;
    }

    @Override // h.c
    public final void a() {
        p0 p0Var = this.f3740y;
        if (p0Var.f3750i != this) {
            return;
        }
        if (p0Var.f3757p) {
            p0Var.f3751j = this;
            p0Var.f3752k = this.f3738w;
        } else {
            this.f3738w.c(this);
        }
        this.f3738w = null;
        p0Var.p(false);
        ActionBarContextView actionBarContextView = p0Var.f3747f;
        if (actionBarContextView.C == null) {
            actionBarContextView.e();
        }
        p0Var.f3744c.setHideOnContentScrollEnabled(p0Var.f3762u);
        p0Var.f3750i = null;
    }

    @Override // i.m
    public final void b(i.o oVar) {
        if (this.f3738w == null) {
            return;
        }
        h();
        j.m mVar = this.f3740y.f3747f.f630v;
        if (mVar != null) {
            mVar.l();
        }
    }

    @Override // h.c
    public final View c() {
        WeakReference weakReference = this.f3739x;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // h.c
    public final i.o d() {
        return this.f3737v;
    }

    @Override // h.c
    public final MenuInflater e() {
        return new h.l(this.f3736u);
    }

    @Override // h.c
    public final CharSequence f() {
        return this.f3740y.f3747f.getSubtitle();
    }

    @Override // h.c
    public final CharSequence g() {
        return this.f3740y.f3747f.getTitle();
    }

    @Override // h.c
    public final void h() {
        if (this.f3740y.f3750i != this) {
            return;
        }
        i.o oVar = this.f3737v;
        oVar.w();
        try {
            this.f3738w.b(this, oVar);
        } finally {
            oVar.v();
        }
    }

    @Override // h.c
    public final boolean i() {
        return this.f3740y.f3747f.K;
    }

    @Override // h.c
    public final void j(View view) {
        this.f3740y.f3747f.setCustomView(view);
        this.f3739x = new WeakReference(view);
    }

    @Override // h.c
    public final void k(int i9) {
        l(this.f3740y.f3742a.getResources().getString(i9));
    }

    @Override // h.c
    public final void l(CharSequence charSequence) {
        this.f3740y.f3747f.setSubtitle(charSequence);
    }

    @Override // i.m
    public final boolean m(i.o oVar, MenuItem menuItem) {
        h.b bVar = this.f3738w;
        if (bVar != null) {
            return bVar.a(this, menuItem);
        }
        return false;
    }

    @Override // h.c
    public final void n(int i9) {
        o(this.f3740y.f3742a.getResources().getString(i9));
    }

    @Override // h.c
    public final void o(CharSequence charSequence) {
        this.f3740y.f3747f.setTitle(charSequence);
    }

    @Override // h.c
    public final void p(boolean z) {
        this.f4720t = z;
        this.f3740y.f3747f.setTitleOptional(z);
    }
}
