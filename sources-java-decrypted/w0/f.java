package w0;

import android.graphics.PathMeasure;

/* JADX INFO: loaded from: classes.dex */
public final class f extends j7.i implements i7.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final f f9481t = new f(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final f f9482u = new f(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f9483s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i9) {
        super(0);
        this.f9483s = i9;
    }

    @Override // i7.a
    public final Object invoke() {
        switch (this.f9483s) {
            case 0:
                return new s0.h(new PathMeasure());
            default:
                return y6.l.f10897a;
        }
    }
}
