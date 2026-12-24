package j;

import android.database.DataSetObserver;

/* JADX INFO: loaded from: classes.dex */
public final class h2 extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5366b;

    public /* synthetic */ h2(int i9, Object obj) {
        this.f5365a = i9;
        this.f5366b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        int i9 = this.f5365a;
        Object obj = this.f5366b;
        switch (i9) {
            case 0:
                k2 k2Var = (k2) obj;
                if (k2Var.R.isShowing()) {
                    k2Var.k();
                }
                break;
            default:
                w2.a aVar = (w2.a) obj;
                aVar.f9623s = true;
                aVar.notifyDataSetChanged();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        int i9 = this.f5365a;
        Object obj = this.f5366b;
        switch (i9) {
            case 0:
                ((k2) obj).dismiss();
                break;
            default:
                w2.a aVar = (w2.a) obj;
                aVar.f9623s = false;
                aVar.notifyDataSetInvalidated();
                break;
        }
    }
}
