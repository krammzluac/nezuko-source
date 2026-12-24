package h;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import i.f0;

/* JADX INFO: loaded from: classes.dex */
public final class i extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4738b;

    public i(Context context, c cVar) {
        this.f4737a = context;
        this.f4738b = cVar;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f4738b.a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f4738b.c();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new f0(this.f4737a, this.f4738b.d());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f4738b.e();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f4738b.f();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f4738b.f4719s;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f4738b.g();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f4738b.f4720t;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f4738b.h();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f4738b.i();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f4738b.j(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i9) {
        this.f4738b.k(i9);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f4738b.f4719s = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i9) {
        this.f4738b.n(i9);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z) {
        this.f4738b.p(z);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f4738b.l(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f4738b.o(charSequence);
    }
}
