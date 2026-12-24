package s1;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import androidx.emoji2.text.j;
import androidx.emoji2.text.l;
import c0.j1;
import c0.m1;
import c0.n2;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8438a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8440c;

    public e(TextView textView, c3.e eVar) {
        this.f8439b = new WeakReference(textView);
        this.f8440c = new WeakReference(eVar);
    }

    @Override // androidx.emoji2.text.j
    public final void a() {
        switch (this.f8438a) {
            case 0:
                ((f) this.f8440c).f8441a = h.f8443a;
                break;
        }
    }

    @Override // androidx.emoji2.text.j
    public final void b() {
        InputFilter[] filters;
        int length;
        int i9 = this.f8438a;
        Object obj = this.f8440c;
        Object obj2 = this.f8439b;
        switch (i9) {
            case 0:
                ((n2) ((j1) obj2)).a(Boolean.TRUE);
                ((f) obj).f8441a = new i(true);
                break;
            default:
                TextView textView = (TextView) ((Reference) obj2).get();
                InputFilter inputFilter = (InputFilter) ((Reference) obj).get();
                if (inputFilter != null && textView != null && (filters = textView.getFilters()) != null) {
                    for (InputFilter inputFilter2 : filters) {
                        if (inputFilter2 == inputFilter) {
                            if (textView.isAttachedToWindow()) {
                                CharSequence text = textView.getText();
                                l lVarA = l.a();
                                if (text == null) {
                                    length = 0;
                                } else {
                                    lVarA.getClass();
                                    length = text.length();
                                }
                                CharSequence charSequenceG = lVarA.g(0, length, text);
                                if (text != charSequenceG) {
                                    int selectionStart = Selection.getSelectionStart(charSequenceG);
                                    int selectionEnd = Selection.getSelectionEnd(charSequenceG);
                                    textView.setText(charSequenceG);
                                    if (charSequenceG instanceof Spannable) {
                                        Spannable spannable = (Spannable) charSequenceG;
                                        if (selectionStart >= 0 && selectionEnd >= 0) {
                                            Selection.setSelection(spannable, selectionStart, selectionEnd);
                                        } else if (selectionStart >= 0) {
                                            Selection.setSelection(spannable, selectionStart);
                                        } else if (selectionEnd >= 0) {
                                            Selection.setSelection(spannable, selectionEnd);
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    }
                    break;
                }
                break;
        }
    }

    public e(m1 m1Var, f fVar) {
        this.f8439b = m1Var;
        this.f8440c = fVar;
    }
}
