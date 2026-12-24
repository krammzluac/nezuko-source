package androidx.compose.ui.platform;

import java.text.BreakIterator;

/* JADX INFO: loaded from: classes.dex */
public final class h extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h f991d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BreakIterator f992c;

    @Override // androidx.compose.ui.platform.g
    public final int[] a(int i9) {
        if (d().length() <= 0 || i9 >= d().length()) {
            return null;
        }
        if (i9 < 0) {
            i9 = 0;
        }
        while (!g(i9) && (!g(i9) || (i9 != 0 && g(i9 - 1)))) {
            BreakIterator breakIterator = this.f992c;
            if (breakIterator == null) {
                v4.d.q0("impl");
                throw null;
            }
            i9 = breakIterator.following(i9);
            if (i9 == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.f992c;
        if (breakIterator2 == null) {
            v4.d.q0("impl");
            throw null;
        }
        int iFollowing = breakIterator2.following(i9);
        if (iFollowing == -1 || !f(iFollowing)) {
            return null;
        }
        return c(i9, iFollowing);
    }

    @Override // androidx.compose.ui.platform.g
    public final int[] b(int i9) {
        int length = d().length();
        if (length <= 0 || i9 <= 0) {
            return null;
        }
        if (i9 > length) {
            i9 = length;
        }
        while (i9 > 0 && !g(i9 - 1) && !f(i9)) {
            BreakIterator breakIterator = this.f992c;
            if (breakIterator == null) {
                v4.d.q0("impl");
                throw null;
            }
            i9 = breakIterator.preceding(i9);
            if (i9 == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.f992c;
        if (breakIterator2 == null) {
            v4.d.q0("impl");
            throw null;
        }
        int iPreceding = breakIterator2.preceding(i9);
        if (iPreceding == -1 || !g(iPreceding) || (iPreceding != 0 && g(iPreceding - 1))) {
            return null;
        }
        return c(iPreceding, i9);
    }

    public final void e(String str) {
        v4.d.m(str, "text");
        this.f916a = str;
        BreakIterator breakIterator = this.f992c;
        if (breakIterator != null) {
            breakIterator.setText(str);
        } else {
            v4.d.q0("impl");
            throw null;
        }
    }

    public final boolean f(int i9) {
        return i9 > 0 && g(i9 + (-1)) && (i9 == d().length() || !g(i9));
    }

    public final boolean g(int i9) {
        if (i9 < 0 || i9 >= d().length()) {
            return false;
        }
        return Character.isLetterOrDigit(d().codePointAt(i9));
    }
}
