package v5;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f9205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f9206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f9207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f9208d;

    public p(o oVar) {
        this.f9205a = oVar.f9198s;
        this.f9206b = oVar;
        this.f9207c = oVar.getContext();
        this.f9208d = oVar.f9204y;
    }

    public void a() {
    }

    public void b() {
    }

    public int c() {
        return 0;
    }

    public int d() {
        return 0;
    }

    public View.OnFocusChangeListener e() {
        return null;
    }

    public View.OnClickListener f() {
        return null;
    }

    public View.OnFocusChangeListener g() {
        return null;
    }

    public s2.d h() {
        return null;
    }

    public boolean i(int i9) {
        return true;
    }

    public boolean j() {
        return false;
    }

    public boolean k() {
        return this instanceof l;
    }

    public boolean l() {
        return false;
    }

    public void m(EditText editText) {
    }

    public void n(s2.k kVar) {
    }

    public void o(AccessibilityEvent accessibilityEvent) {
    }

    public void p(boolean z) {
    }

    public final void q() {
        this.f9206b.e(false);
    }

    public abstract void r();

    public void s() {
    }
}
