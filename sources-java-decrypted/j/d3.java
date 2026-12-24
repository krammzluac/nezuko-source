package j;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public final class d3 implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5322s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ View f5323t;

    public /* synthetic */ d3(View view, int i9) {
        this.f5322s = i9;
        this.f5323t = view;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j5) {
        Object item;
        int i10 = this.f5322s;
        View view2 = this.f5323t;
        switch (i10) {
            case 0:
                ((SearchView) view2).p(i9);
                break;
            default:
                if (i9 < 0) {
                    k2 k2Var = ((MaterialAutoCompleteTextView) view2).f3441w;
                    item = !k2Var.R.isShowing() ? null : k2Var.f5382u.getSelectedItem();
                } else {
                    item = ((MaterialAutoCompleteTextView) view2).getAdapter().getItem(i9);
                }
                MaterialAutoCompleteTextView materialAutoCompleteTextView = (MaterialAutoCompleteTextView) view2;
                MaterialAutoCompleteTextView.a(materialAutoCompleteTextView, item);
                AdapterView.OnItemClickListener onItemClickListener = materialAutoCompleteTextView.getOnItemClickListener();
                k2 k2Var2 = materialAutoCompleteTextView.f3441w;
                if (onItemClickListener != null) {
                    if (view == null || i9 < 0) {
                        view = k2Var2.R.isShowing() ? k2Var2.f5382u.getSelectedView() : null;
                        i9 = !k2Var2.R.isShowing() ? -1 : k2Var2.f5382u.getSelectedItemPosition();
                        j5 = !k2Var2.R.isShowing() ? Long.MIN_VALUE : k2Var2.f5382u.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(k2Var2.f5382u, view, i9, j5);
                }
                k2Var2.dismiss();
                break;
        }
    }
}
