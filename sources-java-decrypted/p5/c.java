package p5;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import i8.l;

/* JADX INFO: loaded from: classes.dex */
public final class c extends l {
    public final /* synthetic */ TextPaint A;
    public final /* synthetic */ l B;
    public final /* synthetic */ d C;
    public final /* synthetic */ Context z;

    public c(d dVar, Context context, TextPaint textPaint, l lVar) {
        this.C = dVar;
        this.z = context;
        this.A = textPaint;
        this.B = lVar;
    }

    @Override // i8.l
    public final void r(int i9) {
        this.B.r(i9);
    }

    @Override // i8.l
    public final void s(Typeface typeface, boolean z) {
        this.C.g(this.z, this.A, typeface);
        this.B.s(typeface, z);
    }
}
