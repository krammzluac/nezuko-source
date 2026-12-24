package v5;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f9197a;

    public n(o oVar) {
        this.f9197a = oVar;
    }

    public final void a(TextInputLayout textInputLayout) {
        o oVar = this.f9197a;
        if (oVar.K == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = oVar.K;
        m mVar = oVar.N;
        if (editText != null) {
            editText.removeTextChangedListener(mVar);
            if (oVar.K.getOnFocusChangeListener() == oVar.b().e()) {
                oVar.K.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        oVar.K = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(mVar);
        }
        oVar.b().m(oVar.K);
        oVar.i(oVar.b());
    }
}
