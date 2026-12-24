package s0;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class o extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Shader f8393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f8394b = r0.f.f7802c;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Shader f8395c;

    public o(Shader shader) {
        this.f8395c = shader;
    }

    @Override // s0.n
    public final void a(float f9, long j5, e eVar) {
        v4.d.m(eVar, "p");
        Shader shader = this.f8393a;
        if (shader == null || !r0.f.a(this.f8394b, j5)) {
            shader = this.f8395c;
            this.f8393a = shader;
            this.f8394b = j5;
        }
        Paint paint = eVar.f8372a;
        v4.d.m(paint, "<this>");
        long color = ((long) paint.getColor()) << 32;
        long j9 = r.f8397b;
        if (!r.c(color, j9)) {
            eVar.c(j9);
        }
        if (!v4.d.c(eVar.f8374c, shader)) {
            eVar.d(shader);
        }
        Paint paint2 = eVar.f8372a;
        v4.d.m(paint2, "<this>");
        if (paint2.getAlpha() / 255.0f == f9) {
            return;
        }
        eVar.a(f9);
    }
}
