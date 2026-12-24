package v5;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f9166b;

    public /* synthetic */ c(p pVar, int i9) {
        this.f9165a = i9;
        this.f9166b = pVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i9 = this.f9165a;
        p pVar = this.f9166b;
        switch (i9) {
            case 0:
                e eVar = (e) pVar;
                eVar.t(eVar.u());
                break;
            default:
                l lVar = (l) pVar;
                lVar.f9189l = z;
                lVar.q();
                if (!z) {
                    lVar.t(false);
                    lVar.f9190m = false;
                }
                break;
        }
    }
}
