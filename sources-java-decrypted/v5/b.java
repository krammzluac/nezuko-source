package v5;

import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.nezukosamp.game.ui.widgets.ButtonPanel;
import com.nezukosamp.game.ui.widgets.Chat;
import com.nezukosamp.game.ui.widgets.Voice;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9163s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f9164t;

    public /* synthetic */ b(int i9, Object obj) {
        this.f9163s = i9;
        this.f9164t = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EditText editText;
        PasswordTransformationMethod passwordTransformationMethod;
        int i9 = this.f9163s;
        Object obj = this.f9164t;
        switch (i9) {
            case 0:
                e eVar = (e) obj;
                EditText editText2 = eVar.f9173i;
                if (editText2 != null) {
                    Editable text = editText2.getText();
                    if (text != null) {
                        text.clear();
                    }
                    eVar.q();
                    break;
                }
                break;
            case 1:
                ((l) obj).u();
                break;
            case 2:
                u uVar = (u) obj;
                EditText editText3 = uVar.f9244f;
                if (editText3 != null) {
                    int selectionEnd = editText3.getSelectionEnd();
                    EditText editText4 = uVar.f9244f;
                    if (editText4 == null || !(editText4.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                        editText = uVar.f9244f;
                        passwordTransformationMethod = PasswordTransformationMethod.getInstance();
                    } else {
                        editText = uVar.f9244f;
                        passwordTransformationMethod = null;
                    }
                    editText.setTransformationMethod(passwordTransformationMethod);
                    if (selectionEnd >= 0) {
                        uVar.f9244f.setSelection(selectionEnd);
                    }
                    uVar.q();
                    break;
                }
                break;
            case 3:
                ((ButtonPanel) obj).lambda$new$0(view);
                break;
            case 4:
                ((Chat.Listener) obj).chatShowKeyboard(true);
                break;
            default:
                ((Voice) obj).lambda$new$0(view);
                break;
        }
    }
}
