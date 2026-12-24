package s5;

/* JADX INFO: loaded from: classes.dex */
public final class i extends i8.l {
    @Override // i8.l
    public final void k(float f9, float f10, u uVar) {
        uVar.d(f10 * f9, 180.0f, 90.0f);
        float f11 = f10 * 2.0f * f9;
        q qVar = new q(0.0f, 0.0f, f11, f11);
        qVar.f8583f = 180.0f;
        qVar.f8584g = 90.0f;
        uVar.f8596g.add(qVar);
        o oVar = new o(qVar);
        uVar.a(180.0f);
        uVar.f8597h.add(oVar);
        uVar.f8594e = 270.0f;
        float f12 = (0.0f + f11) * 0.5f;
        float f13 = (f11 - 0.0f) / 2.0f;
        double d9 = 270.0f;
        uVar.f8592c = (((float) Math.cos(Math.toRadians(d9))) * f13) + f12;
        uVar.f8593d = (f13 * ((float) Math.sin(Math.toRadians(d9)))) + f12;
    }
}
