package g0;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a implements k7.c {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final h f4430u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f4431v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h hVar, Object obj, Object obj2) {
        super(obj, obj2);
        v4.d.m(hVar, "parentIterator");
        this.f4430u = hVar;
        this.f4431v = obj2;
    }

    @Override // g0.a, java.util.Map.Entry
    public final Object getValue() {
        return this.f4431v;
    }

    @Override // g0.a, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f4431v;
        this.f4431v = obj;
        f fVar = (f) this.f4430u.f4451t;
        e eVar = fVar.f4444v;
        Object obj3 = this.f4428s;
        if (eVar.containsKey(obj3)) {
            boolean z = fVar.f4437u;
            if (!z) {
                eVar.put(obj3, obj);
            } else {
                if (!z) {
                    throw new NoSuchElementException();
                }
                o oVar = fVar.f4435s[fVar.f4436t];
                Object obj4 = oVar.f4461s[oVar.f4463u];
                eVar.put(obj3, obj);
                fVar.c(obj4 != null ? obj4.hashCode() : 0, eVar.f4440u, obj4, 0);
            }
            fVar.f4447y = eVar.f4442w;
        }
        return obj2;
    }
}
