package o0;

import android.util.Log;
import android.view.View;
import android.view.autofill.AutofillManager;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AutofillManager.AutofillCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f6819a = new g();

    public final void a(a aVar) {
        v4.d.m(aVar, "autofill");
        aVar.f6816c.registerCallback(e.f(this));
    }

    public final void b(a aVar) {
        v4.d.m(aVar, "autofill");
        aVar.f6816c.unregisterCallback(e.f(this));
    }

    @Override // android.view.autofill.AutofillManager.AutofillCallback
    public final void onAutofillEvent(View view, int i9, int i10) {
        String str;
        v4.d.m(view, "view");
        super.onAutofillEvent(view, i9, i10);
        if (i10 == 1) {
            str = "Autofill popup was shown.";
        } else if (i10 != 2) {
            str = i10 != 3 ? "Unknown status event." : "Autofill popup isn't shown because autofill is not available.\n\nDid you set up autofill?\n1. Go to Settings > System > Languages&input > Advanced > Autofill Service\n2. Pick a service\n\nDid you add an account?\n1. Go to Settings > System > Languages&input > Advanced\n2. Click on the settings icon next to the Autofill Service\n3. Add your account";
        } else {
            str = "Autofill popup was hidden.";
        }
        Log.d("Autofill Status", str);
    }
}
