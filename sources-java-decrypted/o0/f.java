package o0;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f6818a = new f();

    public final AutofillId a(ViewStructure viewStructure) {
        v4.d.m(viewStructure, "structure");
        return viewStructure.getAutofillId();
    }

    public final boolean b(AutofillValue autofillValue) {
        v4.d.m(autofillValue, "value");
        return autofillValue.isDate();
    }

    public final boolean c(AutofillValue autofillValue) {
        v4.d.m(autofillValue, "value");
        return autofillValue.isList();
    }

    public final boolean d(AutofillValue autofillValue) {
        v4.d.m(autofillValue, "value");
        return autofillValue.isText();
    }

    public final boolean e(AutofillValue autofillValue) {
        v4.d.m(autofillValue, "value");
        return autofillValue.isToggle();
    }

    public final void f(ViewStructure viewStructure, String[] strArr) {
        v4.d.m(viewStructure, "structure");
        v4.d.m(strArr, "hints");
        viewStructure.setAutofillHints(strArr);
    }

    public final void g(ViewStructure viewStructure, AutofillId autofillId, int i9) {
        v4.d.m(viewStructure, "structure");
        v4.d.m(autofillId, "parent");
        viewStructure.setAutofillId(autofillId, i9);
    }

    public final void h(ViewStructure viewStructure, int i9) {
        v4.d.m(viewStructure, "structure");
        viewStructure.setAutofillType(i9);
    }

    public final CharSequence i(AutofillValue autofillValue) {
        v4.d.m(autofillValue, "value");
        CharSequence textValue = autofillValue.getTextValue();
        v4.d.l(textValue, "value.textValue");
        return textValue;
    }
}
