package z0;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyEvent f10948a;

    public /* synthetic */ b(KeyEvent keyEvent) {
        this.f10948a = keyEvent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return v4.d.c(this.f10948a, ((b) obj).f10948a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10948a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f10948a + ')';
    }
}
