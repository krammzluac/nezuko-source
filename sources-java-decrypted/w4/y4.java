package w4;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x4 f10368e;

    public y4(x4 x4Var, String str, boolean z) {
        this.f10368e = x4Var;
        q4.a.r(str);
        this.f10364a = str;
        this.f10365b = z;
    }

    public final void a(boolean z) {
        SharedPreferences.Editor editorEdit = this.f10368e.x().edit();
        editorEdit.putBoolean(this.f10364a, z);
        editorEdit.apply();
        this.f10367d = z;
    }

    public final boolean b() {
        if (!this.f10366c) {
            this.f10366c = true;
            this.f10367d = this.f10368e.x().getBoolean(this.f10364a, this.f10365b);
        }
        return this.f10367d;
    }
}
