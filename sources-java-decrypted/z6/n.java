package z6;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class n implements q7.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11101b;

    public /* synthetic */ n(int i9, Object obj) {
        this.f11100a = i9;
        this.f11101b = obj;
    }

    @Override // q7.g
    public final Iterator iterator() {
        int i9 = this.f11100a;
        Object obj = this.f11101b;
        switch (i9) {
            case 0:
                return ((Iterable) obj).iterator();
            case 1:
                i7.e eVar = (i7.e) obj;
                v4.d.m(eVar, "block");
                q7.h hVar = new q7.h();
                hVar.f7476u = v4.d.z(hVar, hVar, eVar);
                return hVar;
            default:
                return (Iterator) obj;
        }
    }
}
