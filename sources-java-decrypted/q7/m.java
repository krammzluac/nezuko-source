package q7;

import java.util.Iterator;
import r.j0;

/* JADX INFO: loaded from: classes.dex */
public final class m implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i7.c f7481c;

    public m(g gVar, i7.c cVar, int i9) {
        this.f7479a = i9;
        if (i9 != 1) {
            this.f7480b = gVar;
            this.f7481c = cVar;
        } else {
            this.f7480b = gVar;
            this.f7481c = cVar;
        }
    }

    @Override // q7.g
    public final Iterator iterator() {
        switch (this.f7479a) {
            case 0:
                return new e(this);
            case 1:
                return new n(this);
            default:
                return new h0.c(this);
        }
    }

    public m(j0 j0Var, i7.c cVar) {
        this.f7479a = 2;
        this.f7480b = j0Var;
        this.f7481c = cVar;
    }
}
