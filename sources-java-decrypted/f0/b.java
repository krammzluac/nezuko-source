package f0;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4298s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Collection f4299t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i9, Collection collection) {
        super(1);
        this.f4298s = i9;
        this.f4299t = collection;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        Collection<?> collection = this.f4299t;
        int i9 = this.f4298s;
        switch (i9) {
            case 0:
                switch (i9) {
                    case 0:
                        return Boolean.valueOf(collection.contains(obj));
                    default:
                        return Boolean.valueOf(collection.contains(obj));
                }
            case 1:
                switch (i9) {
                    case 0:
                        return Boolean.valueOf(collection.contains(obj));
                    default:
                        return Boolean.valueOf(collection.contains(obj));
                }
            default:
                List list = (List) obj;
                v4.d.m(list, "it");
                return Boolean.valueOf(list.retainAll(collection));
        }
    }
}
