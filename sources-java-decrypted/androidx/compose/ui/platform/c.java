package androidx.compose.ui.platform;

import java.text.BreakIterator;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static c f926d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BreakIterator f927c;

    @Override // androidx.compose.ui.platform.g
    public final int[] a(int i9) {
        int length = d().length();
        if (length <= 0 || i9 >= length) {
            return null;
        }
        if (i9 < 0) {
            i9 = 0;
        }
        do {
            BreakIterator breakIterator = this.f927c;
            if (breakIterator == null) {
                v4.d.q0("impl");
                throw null;
            }
            if (breakIterator.isBoundary(i9)) {
                BreakIterator breakIterator2 = this.f927c;
                if (breakIterator2 == null) {
                    v4.d.q0("impl");
                    throw null;
                }
                int iFollowing = breakIterator2.following(i9);
                if (iFollowing == -1) {
                    return null;
                }
                return c(i9, iFollowing);
            }
            BreakIterator breakIterator3 = this.f927c;
            if (breakIterator3 == null) {
                v4.d.q0("impl");
                throw null;
            }
            i9 = breakIterator3.following(i9);
        } while (i9 != -1);
        return null;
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
        do {
            BreakIterator breakIterator = this.f927c;
            if (breakIterator == null) {
                v4.d.q0("impl");
                throw null;
            }
            if (breakIterator.isBoundary(i9)) {
                BreakIterator breakIterator2 = this.f927c;
                if (breakIterator2 == null) {
                    v4.d.q0("impl");
                    throw null;
                }
                int iPreceding = breakIterator2.preceding(i9);
                if (iPreceding == -1) {
                    return null;
                }
                return c(iPreceding, i9);
            }
            BreakIterator breakIterator3 = this.f927c;
            if (breakIterator3 == null) {
                v4.d.q0("impl");
                throw null;
            }
            i9 = breakIterator3.preceding(i9);
        } while (i9 != -1);
        return null;
    }

    public final void e(String str) {
        v4.d.m(str, "text");
        this.f916a = str;
        BreakIterator breakIterator = this.f927c;
        if (breakIterator != null) {
            breakIterator.setText(str);
        } else {
            v4.d.q0("impl");
            throw null;
        }
    }
}
