package o0;

import android.view.View;
import android.view.autofill.AutofillManager;
import androidx.compose.ui.platform.j;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f6815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AutofillManager f6816c;

    public a(View view, h hVar) {
        v4.d.m(view, "view");
        v4.d.m(hVar, "autofillTree");
        this.f6814a = view;
        this.f6815b = hVar;
        AutofillManager autofillManagerB = j.b(view.getContext().getSystemService(j.d()));
        if (autofillManagerB == null) {
            throw new IllegalStateException("Autofill service could not be located.".toString());
        }
        this.f6816c = autofillManagerB;
        view.setImportantForAutofill(1);
    }
}
