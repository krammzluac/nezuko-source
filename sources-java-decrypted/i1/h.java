package i1;

import androidx.compose.ui.platform.j1;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class h extends j1 implements g {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final AtomicInteger f5175u = new AtomicInteger(0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final f f5176t;

    public h(boolean z, i7.c cVar, i7.c cVar2) {
        v4.d.m(cVar, "properties");
        v4.d.m(cVar2, "inspectorInfo");
        f fVar = new f();
        fVar.f5173t = z;
        fVar.f5174u = false;
        cVar.invoke(fVar);
        this.f5176t = fVar;
    }

    @Override // n0.o
    public final /* synthetic */ n0.o c(n0.o oVar) {
        return a2.a.b(this, oVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            return v4.d.c(this.f5176t, ((h) obj).f5176t);
        }
        return false;
    }

    @Override // n0.o
    public final Object h(Object obj, i7.e eVar) {
        return eVar.invoke(obj, this);
    }

    public final int hashCode() {
        return this.f5176t.hashCode();
    }

    @Override // n0.o
    public final /* synthetic */ boolean n(i7.c cVar) {
        return a2.a.a(this, cVar);
    }
}
