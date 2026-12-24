package r2;

import android.view.DisplayCutout;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f7860a;

    public j(DisplayCutout displayCutout) {
        this.f7860a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        return q2.b.a(this.f7860a, ((j) obj).f7860a);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f7860a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f7860a + "}";
    }
}
