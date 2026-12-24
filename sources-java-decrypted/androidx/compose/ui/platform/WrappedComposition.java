package androidx.compose.ui.platform;

import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
final class WrappedComposition implements c0.f0, androidx.lifecycle.t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AndroidComposeView f897s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c0.f0 f898t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f899u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.lifecycle.p f900v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public i7.e f901w = d1.f951a;

    public WrappedComposition(AndroidComposeView androidComposeView, c0.j0 j0Var) {
        this.f897s = androidComposeView;
        this.f898t = j0Var;
    }

    @Override // c0.f0
    public final void a() {
        if (!this.f899u) {
            this.f899u = true;
            this.f897s.getView().setTag(R.id.wrapped_composition_tag, null);
            androidx.lifecycle.p pVar = this.f900v;
            if (pVar != null) {
                pVar.b(this);
            }
        }
        this.f898t.a();
    }

    @Override // c0.f0
    public final void e(i7.e eVar) {
        v4.d.m(eVar, "content");
        this.f897s.setOnViewTreeOwnersAvailable(new e3(this, 0, eVar));
    }

    @Override // androidx.lifecycle.t
    public final void f(androidx.lifecycle.v vVar, androidx.lifecycle.n nVar) {
        if (nVar == androidx.lifecycle.n.ON_DESTROY) {
            a();
        } else {
            if (nVar != androidx.lifecycle.n.ON_CREATE || this.f899u) {
                return;
            }
            e(this.f901w);
        }
    }

    @Override // c0.f0
    public final boolean g() {
        return this.f898t.g();
    }

    @Override // c0.f0
    public final boolean k() {
        return this.f898t.k();
    }
}
