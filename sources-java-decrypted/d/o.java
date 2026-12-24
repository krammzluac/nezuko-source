package d;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class o implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f3735a;

    public o(p pVar) {
        this.f3735a = pVar;
    }

    @Override // a.b
    public final void a(Context context) {
        p pVar = this.f3735a;
        r delegate = pVar.getDelegate();
        delegate.a();
        pVar.getSavedStateRegistry().a("androidx:appcompat");
        delegate.d();
    }
}
