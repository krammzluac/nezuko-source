package v5;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import j.f1;

/* JADX INFO: loaded from: classes.dex */
public final class x extends r2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextInputLayout f9255d;

    public x(TextInputLayout textInputLayout) {
        this.f9255d = textInputLayout;
    }

    @Override // r2.c
    public final void d(View view, s2.k kVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f7830a;
        AccessibilityNodeInfo accessibilityNodeInfo = kVar.f8467a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        TextInputLayout textInputLayout = this.f9255d;
        EditText editText = textInputLayout.getEditText();
        CharSequence text = editText != null ? editText.getText() : null;
        CharSequence hint = textInputLayout.getHint();
        CharSequence error = textInputLayout.getError();
        CharSequence placeholderText = textInputLayout.getPlaceholderText();
        int counterMaxLength = textInputLayout.getCounterMaxLength();
        CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        boolean z = !zIsEmpty;
        boolean z8 = true;
        boolean z9 = !TextUtils.isEmpty(hint);
        boolean z10 = !textInputLayout.J0;
        boolean z11 = !TextUtils.isEmpty(error);
        if (!z11 && TextUtils.isEmpty(counterOverflowDescription)) {
            z8 = false;
        }
        String string = z9 ? hint.toString() : "";
        v vVar = textInputLayout.f3466t;
        View view2 = vVar.f9247t;
        if (view2.getVisibility() == 0) {
            accessibilityNodeInfo.setLabelFor(view2);
            if (Build.VERSION.SDK_INT >= 22) {
                accessibilityNodeInfo.setTraversalAfter(view2);
            }
        } else if (Build.VERSION.SDK_INT >= 22) {
            view2 = vVar.f9249v;
            accessibilityNodeInfo.setTraversalAfter(view2);
        }
        if (z) {
            kVar.p(text);
        } else if (!TextUtils.isEmpty(string)) {
            kVar.p(string);
            if (z10 && placeholderText != null) {
                kVar.p(string + ", " + ((Object) placeholderText));
            }
        } else if (placeholderText != null) {
            kVar.p(placeholderText);
        }
        if (!TextUtils.isEmpty(string)) {
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 26) {
                kVar.l(string);
            } else {
                if (z) {
                    string = ((Object) text) + ", " + string;
                }
                kVar.p(string);
            }
            if (i9 >= 26) {
                accessibilityNodeInfo.setShowingHintText(zIsEmpty);
            } else {
                kVar.h(4, zIsEmpty);
            }
        }
        if (text == null || text.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
        if (z8) {
            accessibilityNodeInfo.setError(z11 ? error : counterOverflowDescription);
        }
        f1 f1Var = textInputLayout.B.f9239y;
        if (f1Var != null) {
            accessibilityNodeInfo.setLabelFor(f1Var);
        }
        textInputLayout.f3468u.b().n(kVar);
    }

    @Override // r2.c
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        super.e(view, accessibilityEvent);
        this.f9255d.f3468u.b().o(accessibilityEvent);
    }
}
