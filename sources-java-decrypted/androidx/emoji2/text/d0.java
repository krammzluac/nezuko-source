package androidx.emoji2.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Spannable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1220s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Spannable f1221t;

    public d0(Spannable spannable) {
        this.f1221t = spannable;
    }

    public final void a() {
        Spannable spannable = this.f1221t;
        if (!this.f1220s) {
            if ((Build.VERSION.SDK_INT < 28 ? new v1.u() : new c0()).f(spannable)) {
                this.f1221t = new SpannableString(spannable);
            }
        }
        this.f1220s = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i9) {
        return this.f1221t.charAt(i9);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f1221t.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f1221t.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f1221t.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f1221t.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f1221t.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i9, int i10, Class cls) {
        return this.f1221t.getSpans(i9, i10, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f1221t.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i9, int i10, Class cls) {
        return this.f1221t.nextSpanTransition(i9, i10, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f1221t.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i9, int i10, int i11) {
        a();
        this.f1221t.setSpan(obj, i9, i10, i11);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i9, int i10) {
        return this.f1221t.subSequence(i9, i10);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f1221t.toString();
    }
}
