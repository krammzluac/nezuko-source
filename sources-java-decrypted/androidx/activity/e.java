package androidx.activity;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f542b;

    public /* synthetic */ e(androidx.fragment.app.u uVar, int i9) {
        this.f541a = i9;
        this.f542b = uVar;
    }

    @Override // a.b
    public final void a(Context context) {
        int i9 = this.f541a;
        m mVar = this.f542b;
        switch (i9) {
            case 0:
                m.b(mVar);
                break;
            default:
                androidx.fragment.app.u.c((androidx.fragment.app.u) mVar);
                break;
        }
    }
}
