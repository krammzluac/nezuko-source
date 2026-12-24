package h;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class g extends c implements i.m {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Context f4727u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ActionBarContextView f4728v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public b f4729w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public WeakReference f4730x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f4731y;
    public i.o z;

    @Override // h.c
    public final void a() {
        if (this.f4731y) {
            return;
        }
        this.f4731y = true;
        this.f4729w.c(this);
    }

    @Override // i.m
    public final void b(i.o oVar) {
        h();
        j.m mVar = this.f4728v.f630v;
        if (mVar != null) {
            mVar.l();
        }
    }

    @Override // h.c
    public final View c() {
        WeakReference weakReference = this.f4730x;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // h.c
    public final i.o d() {
        return this.z;
    }

    @Override // h.c
    public final MenuInflater e() {
        return new l(this.f4728v.getContext());
    }

    @Override // h.c
    public final CharSequence f() {
        return this.f4728v.getSubtitle();
    }

    @Override // h.c
    public final CharSequence g() {
        return this.f4728v.getTitle();
    }

    @Override // h.c
    public final void h() {
        this.f4729w.b(this, this.z);
    }

    @Override // h.c
    public final boolean i() {
        return this.f4728v.K;
    }

    @Override // h.c
    public final void j(View view) {
        this.f4728v.setCustomView(view);
        this.f4730x = view != null ? new WeakReference(view) : null;
    }

    @Override // h.c
    public final void k(int i9) {
        l(this.f4727u.getString(i9));
    }

    @Override // h.c
    public final void l(CharSequence charSequence) {
        this.f4728v.setSubtitle(charSequence);
    }

    @Override // i.m
    public final boolean m(i.o oVar, MenuItem menuItem) {
        return this.f4729w.a(this, menuItem);
    }

    @Override // h.c
    public final void n(int i9) {
        o(this.f4727u.getString(i9));
    }

    @Override // h.c
    public final void o(CharSequence charSequence) {
        this.f4728v.setTitle(charSequence);
    }

    @Override // h.c
    public final void p(boolean z) {
        this.f4720t = z;
        this.f4728v.setTitleOptional(z);
    }
}
