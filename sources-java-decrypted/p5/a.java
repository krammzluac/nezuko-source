package p5;

import android.graphics.Typeface;
import i8.l;
import y3.z;

/* JADX INFO: loaded from: classes.dex */
public final class a extends l {
    public final z A;
    public boolean B;
    public final Typeface z;

    public a(z zVar, Typeface typeface) {
        this.z = typeface;
        this.A = zVar;
    }

    @Override // i8.l
    public final void r(int i9) {
        if (this.B) {
            return;
        }
        m5.b bVar = (m5.b) this.A.f10818t;
        if (bVar.j(this.z)) {
            bVar.h(false);
        }
    }

    @Override // i8.l
    public final void s(Typeface typeface, boolean z) {
        if (this.B) {
            return;
        }
        m5.b bVar = (m5.b) this.A.f10818t;
        if (bVar.j(typeface)) {
            bVar.h(false);
        }
    }
}
