package v5;

import android.text.Editable;

/* JADX INFO: loaded from: classes.dex */
public final class m extends m5.j {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ o f9196s;

    public m(o oVar) {
        this.f9196s = oVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.f9196s.b().a();
    }

    @Override // m5.j, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        this.f9196s.b().b();
    }
}
