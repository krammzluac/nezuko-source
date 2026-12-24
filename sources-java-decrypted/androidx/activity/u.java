package androidx.activity;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class u implements a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final q f600s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ v f601t;

    public u(v vVar, q qVar) {
        this.f601t = vVar;
        this.f600s = qVar;
    }

    @Override // androidx.activity.a
    public final void cancel() {
        v vVar = this.f601t;
        z6.j jVar = vVar.f603b;
        q qVar = this.f600s;
        jVar.remove(qVar);
        qVar.getClass();
        qVar.f563b.remove(this);
        if (Build.VERSION.SDK_INT >= 33) {
            qVar.f564c = null;
            vVar.c();
        }
    }
}
