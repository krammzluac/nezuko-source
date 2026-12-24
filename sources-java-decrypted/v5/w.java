package v5;

import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9253s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f9254t;

    public /* synthetic */ w(TextInputLayout textInputLayout, int i9) {
        this.f9253s = i9;
        this.f9254t = textInputLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f9253s;
        TextInputLayout textInputLayout = this.f9254t;
        switch (i9) {
            case 0:
                CheckableImageButton checkableImageButton = textInputLayout.f3468u.f9204y;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                break;
            default:
                textInputLayout.f3470v.requestLayout();
                break;
        }
    }
}
