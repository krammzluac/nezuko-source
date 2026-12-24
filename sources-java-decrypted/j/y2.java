package j;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import androidx.appcompat.widget.SearchView;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class y2 implements TextWatcher {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5584s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f5585t;

    public /* synthetic */ y2(ViewGroup viewGroup, int i9) {
        this.f5584s = i9;
        this.f5585t = viewGroup;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.f5584s) {
            case 0:
                break;
            default:
                TextInputLayout textInputLayout = (TextInputLayout) this.f5585t;
                textInputLayout.t(!textInputLayout.P0, false);
                if (textInputLayout.C) {
                    textInputLayout.n(editable);
                }
                if (textInputLayout.K) {
                    textInputLayout.u(editable);
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        switch (this.f5584s) {
            case 0:
                SearchView searchView = (SearchView) this.f5585t;
                Editable text = searchView.H.getText();
                searchView.f671q0 = text;
                boolean zIsEmpty = TextUtils.isEmpty(text);
                searchView.x(!zIsEmpty);
                int i12 = 8;
                if (searchView.f670p0 && !searchView.f663i0 && zIsEmpty) {
                    searchView.M.setVisibility(8);
                    i12 = 0;
                }
                searchView.O.setVisibility(i12);
                searchView.t();
                searchView.w();
                charSequence.toString();
                searchView.getClass();
                break;
        }
    }
}
