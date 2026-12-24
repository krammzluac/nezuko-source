package a3;

import android.view.Choreographer;
import d.g0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p2.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Choreographer f256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f257c;

    public c(g0 g0Var) {
        super(g0Var);
        this.f256b = Choreographer.getInstance();
        this.f257c = new b(this);
    }

    public final void p() {
        this.f256b.postFrameCallback(this.f257c);
    }
}
