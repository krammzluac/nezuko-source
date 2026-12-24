package y3;

import android.view.View;
import android.view.ViewGroup;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f10762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f10763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f10764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f10765d;

    public g0(h hVar, ViewGroup viewGroup, View view, View view2) {
        this.f10765d = hVar;
        this.f10762a = viewGroup;
        this.f10763b = view;
        this.f10764c = view2;
    }

    @Override // y3.q
    public final void b(r rVar) {
        this.f10764c.setTag(R.id.save_overlay_view, null);
        this.f10762a.getOverlay().remove(this.f10763b);
        rVar.w(this);
    }

    @Override // y3.s, y3.q
    public final void c() {
        this.f10762a.getOverlay().remove(this.f10763b);
    }

    @Override // y3.s, y3.q
    public final void e() {
        View view = this.f10763b;
        if (view.getParent() == null) {
            this.f10762a.getOverlay().add(view);
        } else {
            this.f10765d.d();
        }
    }
}
