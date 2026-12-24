package w4;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f9683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x4 f9684e;

    public a5(x4 x4Var, String str, long j5) {
        this.f9684e = x4Var;
        q4.a.r(str);
        this.f9680a = str;
        this.f9681b = j5;
    }

    public final long a() {
        if (!this.f9682c) {
            this.f9682c = true;
            this.f9683d = this.f9684e.x().getLong(this.f9680a, this.f9681b);
        }
        return this.f9683d;
    }

    public final void b(long j5) {
        SharedPreferences.Editor editorEdit = this.f9684e.x().edit();
        editorEdit.putLong(this.f9680a, j5);
        editorEdit.apply();
        this.f9683d = j5;
    }
}
