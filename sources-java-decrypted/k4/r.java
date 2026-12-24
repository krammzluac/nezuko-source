package k4;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class r extends s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Callable f6118e;

    public /* synthetic */ r(h hVar) {
        super(false, null, null);
        this.f6118e = hVar;
    }

    @Override // k4.s
    public final String a() {
        try {
            return (String) this.f6118e.call();
        } catch (Exception e9) {
            throw new RuntimeException(e9);
        }
    }
}
