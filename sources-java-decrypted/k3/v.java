package k3;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Comparable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final w f6056s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Bundle f6057t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f6058u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f6059v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f6060w;

    public v(w wVar, Bundle bundle, boolean z, boolean z8, int i9) {
        v4.d.m(wVar, "destination");
        this.f6056s = wVar;
        this.f6057t = bundle;
        this.f6058u = z;
        this.f6059v = z8;
        this.f6060w = i9;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(v vVar) {
        v4.d.m(vVar, "other");
        boolean z = vVar.f6058u;
        boolean z8 = this.f6058u;
        if (z8 && !z) {
            return 1;
        }
        if (!z8 && z) {
            return -1;
        }
        Bundle bundle = vVar.f6057t;
        Bundle bundle2 = this.f6057t;
        if (bundle2 != null && bundle == null) {
            return 1;
        }
        if (bundle2 == null && bundle != null) {
            return -1;
        }
        if (bundle2 != null) {
            int size = bundle2.size();
            v4.d.j(bundle);
            int size2 = size - bundle.size();
            if (size2 > 0) {
                return 1;
            }
            if (size2 < 0) {
                return -1;
            }
        }
        boolean z9 = vVar.f6059v;
        boolean z10 = this.f6059v;
        if (z10 && !z9) {
            return 1;
        }
        if (z10 || !z9) {
            return this.f6060w - vVar.f6060w;
        }
        return -1;
    }
}
