package androidx.emoji2.text;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class r implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1246b;

    public /* synthetic */ r(int i9, String str) {
        this.f1245a = i9;
        this.f1246b = str;
    }

    @Override // androidx.emoji2.text.q
    public final Object a() {
        return this;
    }

    @Override // androidx.emoji2.text.q
    public final boolean b(CharSequence charSequence, int i9, int i10, a0 a0Var) {
        if (!TextUtils.equals(charSequence.subSequence(i9, i10), this.f1246b)) {
            return true;
        }
        a0Var.f1214c = (a0Var.f1214c & 3) | 4;
        return false;
    }

    public final String toString() {
        switch (this.f1245a) {
            case 1:
                return "<" + this.f1246b + '>';
            default:
                return super.toString();
        }
    }
}
