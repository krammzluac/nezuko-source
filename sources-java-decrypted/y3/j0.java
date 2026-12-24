package y3;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowId f10780a;

    public j0(View view) {
        this.f10780a = view.getWindowId();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof j0) && ((j0) obj).f10780a.equals(this.f10780a);
    }

    public final int hashCode() {
        return this.f10780a.hashCode();
    }
}
