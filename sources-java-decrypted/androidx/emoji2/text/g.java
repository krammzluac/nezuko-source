package androidx.emoji2.text;

import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import d.g0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends g0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile a0.a0 f1225u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile h.h f1226v;

    public final void A() {
        try {
            ((l) this.f3661t).f1237f.a(new f(this));
        } catch (Throwable th) {
            ((l) this.f3661t).e(th);
        }
    }

    public final CharSequence B(CharSequence charSequence, int i9, int i10, boolean z) {
        d0 d0Var;
        b0[] b0VarArr;
        a0.a0 a0Var = this.f1225u;
        a0Var.getClass();
        boolean z8 = charSequence instanceof z;
        if (z8) {
            ((z) charSequence).a();
        }
        if (z8) {
            d0Var = new d0((Spannable) charSequence);
        } else {
            try {
                if (charSequence instanceof Spannable) {
                    d0Var = new d0((Spannable) charSequence);
                } else if (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i9 - 1, i10 + 1, b0.class) > i10) {
                    d0Var = null;
                } else {
                    d0Var = new d0();
                    d0Var.f1220s = false;
                    d0Var.f1221t = new SpannableString(charSequence);
                }
            } finally {
                if (z8) {
                    ((z) charSequence).b();
                }
            }
        }
        if (d0Var != null && (b0VarArr = (b0[]) d0Var.f1221t.getSpans(i9, i10, b0.class)) != null && b0VarArr.length > 0) {
            for (b0 b0Var : b0VarArr) {
                int spanStart = d0Var.f1221t.getSpanStart(b0Var);
                int spanEnd = d0Var.f1221t.getSpanEnd(b0Var);
                if (spanStart != i10) {
                    d0Var.removeSpan(b0Var);
                }
                i9 = Math.min(spanStart, i9);
                i10 = Math.max(spanEnd, i10);
            }
        }
        int i11 = i9;
        if (i11 != i10 && i11 < charSequence.length()) {
            d0 d0Var2 = (d0) a0Var.c(charSequence, i11, i10, Integer.MAX_VALUE, z, new p(d0Var, (v1.u) a0Var.f23b));
            if (d0Var2 != null) {
                return d0Var2.f1221t;
            }
            if (!z8) {
                return charSequence;
            }
        } else if (!z8) {
            return charSequence;
        }
        return charSequence;
    }

    public final void C(EditorInfo editorInfo) {
        Bundle bundle = editorInfo.extras;
        b3.b bVar = (b3.b) this.f1226v.f4733a;
        int iA = bVar.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? bVar.f2311b.getInt(iA + bVar.f2310a) : 0);
        Bundle bundle2 = editorInfo.extras;
        ((l) this.f3661t).getClass();
        bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
