package androidx.compose.ui.platform;

import com.google.android.gms.internal.measurement.z5;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f962c;

    public /* synthetic */ e0(Object obj, int i9, Object obj2) {
        this.f960a = i9;
        this.f961b = obj;
        this.f962c = obj2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i9 = this.f960a;
        Object obj3 = this.f962c;
        Object obj4 = this.f961b;
        switch (i9) {
            case 0:
                int iCompare = ((Comparator) obj4).compare(obj, obj2);
                return iCompare != 0 ? iCompare : ((Comparator) obj3).compare(((i1.k) obj).f5182c, ((i1.k) obj2).f5182c);
            default:
                com.google.android.gms.internal.measurement.n nVar = (com.google.android.gms.internal.measurement.n) obj;
                com.google.android.gms.internal.measurement.n nVar2 = (com.google.android.gms.internal.measurement.n) obj2;
                com.google.android.gms.internal.measurement.j jVar = (com.google.android.gms.internal.measurement.j) obj4;
                h.h hVar = (h.h) obj3;
                if (nVar instanceof com.google.android.gms.internal.measurement.t) {
                    return !(nVar2 instanceof com.google.android.gms.internal.measurement.t) ? 1 : 0;
                }
                if (nVar2 instanceof com.google.android.gms.internal.measurement.t) {
                    return -1;
                }
                return jVar == null ? nVar.f().compareTo(nVar2.f()) : (int) z5.a(jVar.c(hVar, Arrays.asList(nVar, nVar2)).i().doubleValue());
        }
    }
}
