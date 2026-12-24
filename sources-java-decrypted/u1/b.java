package u1;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import r0.f;
import s0.o;
import v4.d;
import y6.e;

/* JADX INFO: loaded from: classes.dex */
public final class b extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f8959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f8961c = f.f7802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f8962d;

    public b(o oVar, float f9) {
        this.f8959a = oVar;
        this.f8960b = f9;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        d.m(textPaint, "textPaint");
        float f9 = this.f8960b;
        if (!Float.isNaN(f9)) {
            textPaint.setAlpha(i8.d.X(d.t(f9, 0.0f, 1.0f) * 255));
        }
        long j5 = this.f8961c;
        int i9 = f.f7803d;
        if (j5 == f.f7802c) {
            return;
        }
        e eVar = this.f8962d;
        Shader shader = (eVar == null || !f.a(((f) eVar.f10885s).f7804a, j5)) ? this.f8959a.f8395c : (Shader) eVar.f10886t;
        textPaint.setShader(shader);
        this.f8962d = new e(new f(this.f8961c), shader);
    }
}
