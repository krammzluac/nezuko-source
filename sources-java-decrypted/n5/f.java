package n5;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p2.g {
    @Override // p2.g
    public final float h(Object obj) {
        return ((g) obj).G * 10000.0f;
    }

    @Override // p2.g
    public final void j(float f9, Object obj) {
        g gVar = (g) obj;
        gVar.G = f9 / 10000.0f;
        gVar.invalidateSelf();
    }
}
