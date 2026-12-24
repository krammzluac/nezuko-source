package w0;

/* JADX INFO: loaded from: classes.dex */
public final class d1 extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ e1 f9458s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ String f9459t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ float f9460u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ float f9461v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ i7.g f9462w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f9463x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(e1 e1Var, String str, float f9, float f10, i7.g gVar, int i9) {
        super(2);
        this.f9458s = e1Var;
        this.f9459t = str;
        this.f9460u = f9;
        this.f9461v = f10;
        this.f9462w = gVar;
        this.f9463x = i9;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        this.f9458s.c(this.f9459t, this.f9460u, this.f9461v, this.f9462w, (c0.m) obj, c0.e0.H(this.f9463x | 1));
        return y6.l.f10897a;
    }
}
