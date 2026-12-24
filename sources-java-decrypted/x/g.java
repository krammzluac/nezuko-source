package x;

import e1.h0;
import e1.i0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10517s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f10518t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i9, Object obj) {
        super(1);
        this.f10517s = i9;
        this.f10518t = obj;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f10517s;
        Object obj2 = this.f10518t;
        switch (i9) {
            case 0:
                long j5 = ((r0.c) obj).f7787a;
                ((v4.d) obj2).getClass();
                throw null;
            default:
                v4.d.m((h0) obj, "$this$layout");
                List list = (List) obj2;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    y6.e eVar = (y6.e) list.get(i10);
                    h0.b((i0) eVar.f10885s, ((w1.g) eVar.f10886t).f9611a, 0.0f);
                }
                return lVar;
        }
    }
}
