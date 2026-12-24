package y3;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f10781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f10782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10783c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f10784d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f10785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f10786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f10787g;

    public k(m mVar, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f10787g = mVar;
        this.f10781a = obj;
        this.f10782b = arrayList;
        this.f10785e = obj2;
        this.f10786f = arrayList2;
    }

    @Override // y3.q
    public final void b(r rVar) {
        rVar.w(this);
    }

    @Override // y3.s, y3.q
    public final void d(r rVar) {
        m mVar = this.f10787g;
        Object obj = this.f10781a;
        if (obj != null) {
            mVar.s(obj, this.f10782b, null);
        }
        Object obj2 = this.f10783c;
        if (obj2 != null) {
            mVar.s(obj2, this.f10784d, null);
        }
        Object obj3 = this.f10785e;
        if (obj3 != null) {
            mVar.s(obj3, this.f10786f, null);
        }
    }
}
