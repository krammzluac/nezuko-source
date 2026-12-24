package j2;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f5644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources.Theme f5645b;

    public l(Resources resources, Resources.Theme theme) {
        this.f5644a = resources;
        this.f5645b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return this.f5644a.equals(lVar.f5644a) && q2.b.a(this.f5645b, lVar.f5645b);
    }

    public final int hashCode() {
        return q2.b.b(this.f5644a, this.f5645b);
    }
}
