package v;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k extends j7.g implements i7.a {
    public final /* synthetic */ p A;
    public final /* synthetic */ e1.l B;
    public final /* synthetic */ i7.a C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar, e1.l lVar, i7.a aVar) {
        super(0, j7.h.class, "localRect", "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderModifier;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
        this.A = pVar;
        this.B = lVar;
        this.C = aVar;
    }

    @Override // i7.a
    public final Object invoke() {
        return p.f(this.A, this.B, this.C);
    }
}
