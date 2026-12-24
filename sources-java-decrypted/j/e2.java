package j;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class e2 implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5346s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f5347t;

    public /* synthetic */ e2(int i9, Object obj) {
        this.f5346s = i9;
        this.f5347t = obj;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i9, long j5) {
        x1 x1Var;
        int i10 = this.f5346s;
        Object obj = this.f5347t;
        switch (i10) {
            case 0:
                if (i9 != -1 && (x1Var = ((k2) obj).f5382u) != null) {
                    x1Var.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((SearchView) obj).q(i9);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
