package j;

import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;

/* JADX INFO: loaded from: classes.dex */
public final class a implements r2.j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5270a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ActionBarContextView f5272c;

    public a(ActionBarContextView actionBarContextView) {
        this.f5272c = actionBarContextView;
    }

    @Override // r2.j1
    public final void a() {
        if (this.f5270a) {
            return;
        }
        ActionBarContextView actionBarContextView = this.f5272c;
        actionBarContextView.f632x = null;
        super/*android.view.ViewGroup*/.setVisibility(this.f5271b);
    }

    @Override // r2.j1
    public final void b(View view) {
        this.f5270a = true;
    }

    @Override // r2.j1
    public final void c() {
        super/*android.view.ViewGroup*/.setVisibility(0);
        this.f5270a = false;
    }
}
