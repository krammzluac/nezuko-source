package l0;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends d0 implements Iterator, k7.a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f6162x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(v vVar, Iterator it, int i9) {
        super(vVar, it);
        this.f6162x = i9;
        if (i9 == 1) {
            v4.d.m(vVar, "map");
            v4.d.m(it, "iterator");
            super(vVar, it);
        } else if (i9 != 2) {
            v4.d.m(vVar, "map");
            v4.d.m(it, "iterator");
        } else {
            v4.d.m(vVar, "map");
            v4.d.m(it, "iterator");
            super(vVar, it);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f6162x) {
            case 0:
                a();
                if (this.f6168v != null) {
                    return new b0(this);
                }
                throw new IllegalStateException();
            case 1:
                Map.Entry entry = this.f6169w;
                if (entry == null) {
                    throw new IllegalStateException();
                }
                a();
                return entry.getKey();
            default:
                Map.Entry entry2 = this.f6169w;
                if (entry2 == null) {
                    throw new IllegalStateException();
                }
                a();
                return entry2.getValue();
        }
    }
}
