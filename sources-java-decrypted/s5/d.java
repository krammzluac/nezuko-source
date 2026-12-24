package s5;

/* JADX INFO: loaded from: classes.dex */
public final class d extends i8.l {
    @Override // i8.l
    public final void k(float f9, float f10, u uVar) {
        uVar.d(f10 * f9, 180.0f, 90.0f);
        double d9 = f10;
        double d10 = f9;
        uVar.c((float) (Math.sin(Math.toRadians(90.0f)) * d9 * d10), (float) (Math.sin(Math.toRadians(0.0f)) * d9 * d10));
    }
}
