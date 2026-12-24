package i1;

import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f5194s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final m f5188t = new m(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final m f5189u = new m(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final m f5190v = new m(4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final m f5191w = new m(5);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final m f5192x = new m(6);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final m f5193y = new m(7);
    public static final m z = new m(8);
    public static final m A = new m(9);
    public static final m B = new m(10);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(int i9) {
        super(2);
        this.f5194s = i9;
    }

    public final List a(List list, List list2) {
        switch (this.f5194s) {
            case 0:
                v4.d.m(list2, "childValue");
                if (list == null) {
                    return list2;
                }
                ArrayList arrayListT0 = z6.o.T0(list);
                arrayListT0.addAll(list2);
                return arrayListT0;
            default:
                v4.d.m(list2, "childValue");
                if (list == null) {
                    return list2;
                }
                ArrayList arrayListT1 = z6.o.T0(list);
                arrayListT1.addAll(list2);
                return arrayListT1;
        }
    }

    public final void b(y6.l lVar, y6.l lVar2) {
        switch (this.f5194s) {
            case 1:
                v4.d.m(lVar2, "<anonymous parameter 1>");
                return;
            case 2:
                v4.d.m(lVar2, "<anonymous parameter 1>");
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            default:
                v4.d.m(lVar2, "<anonymous parameter 1>");
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
        }
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        String str;
        y6.a aVar;
        int i9 = this.f5194s;
        switch (i9) {
            case 0:
                return a((List) obj, (List) obj2);
            case 1:
                y6.l lVar = (y6.l) obj;
                b(lVar, (y6.l) obj2);
                return lVar;
            case 2:
                y6.l lVar2 = (y6.l) obj;
                b(lVar2, (y6.l) obj2);
                return lVar2;
            case 3:
                y6.l lVar3 = (y6.l) obj;
                b(lVar3, (y6.l) obj2);
                return lVar3;
            case 4:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                switch (i9) {
                    case 4:
                        v4.d.m(str3, "<anonymous parameter 1>");
                        throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
                    default:
                        v4.d.m(str3, "<anonymous parameter 1>");
                        return str2;
                }
            case 5:
                c cVar = (c) obj;
                int i10 = ((c) obj2).f5149a;
                return cVar;
            case 6:
                String str4 = (String) obj;
                String str5 = (String) obj2;
                switch (i9) {
                    case 4:
                        v4.d.m(str5, "<anonymous parameter 1>");
                        throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
                    default:
                        v4.d.m(str5, "<anonymous parameter 1>");
                        return str4;
                }
            case 7:
                return a((List) obj, (List) obj2);
            case NezukoMenu.$stable /* 8 */:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 9:
                a aVar2 = (a) obj;
                a aVar3 = (a) obj2;
                v4.d.m(aVar3, "childValue");
                if (aVar2 == null || (str = aVar2.f5143a) == null) {
                    str = aVar3.f5143a;
                }
                if (aVar2 == null || (aVar = aVar2.f5144b) == null) {
                    aVar = aVar3.f5144b;
                }
                return new a(str, aVar);
            default:
                return obj == null ? obj2 : obj;
        }
    }
}
