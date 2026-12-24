package c0;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f2379b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2380c;

    public a(Object obj) {
        this.f2378a = obj;
        this.f2380c = obj;
    }

    @Override // c0.e
    public final Object a() {
        return this.f2380c;
    }

    @Override // c0.e
    public final void c(Object obj) {
        this.f2379b.add(this.f2380c);
        this.f2380c = obj;
    }

    @Override // c0.e
    public final void clear() {
        this.f2379b.clear();
        this.f2380c = this.f2378a;
        j();
    }

    @Override // c0.e
    public final /* synthetic */ void d() {
    }

    @Override // c0.e
    public final void e() {
        ArrayList arrayList = this.f2379b;
        if (!(!arrayList.isEmpty())) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f2380c = arrayList.remove(arrayList.size() - 1);
    }

    @Override // c0.e
    public /* synthetic */ void g() {
    }

    public abstract void j();
}
