package p5;

import android.graphics.Typeface;
import i8.l;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i8.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f7085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f7086g;

    public b(d dVar, l lVar) {
        this.f7086g = dVar;
        this.f7085f = lVar;
    }

    @Override // i8.d
    public final void P(int i9) {
        this.f7086g.f7099m = true;
        this.f7085f.r(i9);
    }

    @Override // i8.d
    public final void Q(Typeface typeface) {
        d dVar = this.f7086g;
        dVar.f7100n = Typeface.create(typeface, dVar.f7089c);
        dVar.f7099m = true;
        this.f7085f.s(dVar.f7100n, false);
    }
}
