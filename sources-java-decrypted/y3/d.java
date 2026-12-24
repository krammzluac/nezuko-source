package y3;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class d extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10750a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f10751b;

    public d(ViewGroup viewGroup) {
        this.f10751b = viewGroup;
    }

    @Override // y3.s, y3.q
    public final void a() {
        i8.l.H(this.f10751b, false);
        this.f10750a = true;
    }

    @Override // y3.q
    public final void b(r rVar) {
        if (!this.f10750a) {
            i8.l.H(this.f10751b, false);
        }
        rVar.w(this);
    }

    @Override // y3.s, y3.q
    public final void c() {
        i8.l.H(this.f10751b, false);
    }

    @Override // y3.s, y3.q
    public final void e() {
        i8.l.H(this.f10751b, true);
    }
}
