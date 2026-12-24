package androidx.compose.ui.platform;

/* JADX INFO: loaded from: classes.dex */
public final class f extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static f f966c;

    @Override // androidx.compose.ui.platform.g
    public final int[] a(int i9) {
        int length = d().length();
        if (length <= 0 || i9 >= length) {
            return null;
        }
        if (i9 < 0) {
            i9 = 0;
        }
        while (i9 < length && d().charAt(i9) == '\n' && !f(i9)) {
            i9++;
        }
        if (i9 >= length) {
            return null;
        }
        int i10 = i9 + 1;
        while (i10 < length && !e(i10)) {
            i10++;
        }
        return c(i9, i10);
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
        while (i9 > 0 && d().charAt(i9 - 1) == '\n' && !e(i9)) {
            i9--;
        }
        if (i9 <= 0) {
            return null;
        }
        int i10 = i9 - 1;
        while (i10 > 0 && !f(i10)) {
            i10--;
        }
        return c(i10, i9);
    }

    public final boolean e(int i9) {
        return i9 > 0 && d().charAt(i9 + (-1)) != '\n' && (i9 == d().length() || d().charAt(i9) == '\n');
    }

    public final boolean f(int i9) {
        return d().charAt(i9) != '\n' && (i9 == 0 || d().charAt(i9 - 1) == '\n');
    }
}
