package s;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends j7.i implements i7.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final m0 f8169t = new m0(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final m0 f8170u = new m0(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8171s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(int i9) {
        super(1);
        this.f8171s = i9;
    }

    public final Float a(b1.q qVar) {
        switch (this.f8171s) {
            case 0:
                v4.d.m(qVar, "it");
                return Float.valueOf(r0.c.d(s4.h.W(qVar, true)));
            default:
                v4.d.m(qVar, "it");
                return Float.valueOf(r0.c.c(s4.h.W(qVar, true)));
        }
    }

    @Override // i7.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f8171s) {
            case 0:
                break;
        }
        return a((b1.q) obj);
    }
}
