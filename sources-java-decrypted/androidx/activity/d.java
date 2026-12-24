package androidx.activity;

import android.os.Bundle;
import androidx.fragment.app.k0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements t3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f540b;

    public /* synthetic */ d(int i9, Object obj) {
        this.f539a = i9;
        this.f540b = obj;
    }

    @Override // t3.b
    public final Bundle a() {
        int i9 = this.f539a;
        Object obj = this.f540b;
        switch (i9) {
            case 0:
                return m.a((m) obj);
            case 1:
                return androidx.fragment.app.u.d((androidx.fragment.app.u) obj);
            default:
                return ((k0) obj).T();
        }
    }
}
