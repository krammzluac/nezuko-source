package androidx.emoji2.text;

import android.text.Spannable;
import android.text.SpannableString;

/* JADX INFO: loaded from: classes.dex */
public final class p implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d0 f1243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v1.u f1244b;

    public p(d0 d0Var, v1.u uVar) {
        this.f1243a = d0Var;
        this.f1244b = uVar;
    }

    @Override // androidx.emoji2.text.q
    public final Object a() {
        return this.f1243a;
    }

    @Override // androidx.emoji2.text.q
    public final boolean b(CharSequence charSequence, int i9, int i10, a0 a0Var) {
        if ((a0Var.f1214c & 4) > 0) {
            return true;
        }
        if (this.f1243a == null) {
            this.f1243a = new d0(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        this.f1244b.getClass();
        this.f1243a.setSpan(new b0(a0Var), i9, i10, 33);
        return true;
    }
}
