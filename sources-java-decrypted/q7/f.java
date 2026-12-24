package q7;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f7471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i7.c f7473c;

    public f(m mVar) {
        l lVar = l.f7478s;
        this.f7471a = mVar;
        this.f7472b = false;
        this.f7473c = lVar;
    }

    @Override // q7.g
    public final Iterator iterator() {
        return new e(this);
    }
}
