package e3;

import androidx.fragment.app.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends RuntimeException {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final r f4177s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(r rVar, String str) {
        super(str);
        v4.d.m(rVar, "fragment");
        this.f4177s = rVar;
    }
}
