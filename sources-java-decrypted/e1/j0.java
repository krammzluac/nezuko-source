package e1;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final j0 f4112t = new j0(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final j0 f4113u = new j0(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4114s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0(int i9) {
        super(1);
        this.f4114s = i9;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f4114s) {
            case 0:
                v4.d.m((s0.b0) obj, "$this$null");
                break;
            default:
                v4.d.m((h0) obj, "$this$layout");
                break;
        }
        return lVar;
    }
}
