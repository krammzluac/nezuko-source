package w4;

import com.google.android.gms.internal.measurement.e9;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.s3 f9904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BitSet f9905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BitSet f9906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f9907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o.b f9908g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h8 f9909h;

    public i8(h8 h8Var, String str) {
        this.f9909h = h8Var;
        this.f9902a = str;
        this.f9903b = true;
        this.f9905d = new BitSet();
        this.f9906e = new BitSet();
        this.f9907f = new o.b();
        this.f9908g = new o.b();
    }

    public final void a(c cVar) {
        int iR;
        com.google.android.gms.internal.measurement.c6 c6Var = cVar.f9712i;
        int i9 = cVar.f9710g;
        switch (i9) {
            case 0:
                iR = ((com.google.android.gms.internal.measurement.d2) c6Var).r();
                break;
            default:
                iR = ((com.google.android.gms.internal.measurement.w1) c6Var).v();
                break;
        }
        Boolean bool = cVar.f9738c;
        if (bool != null) {
            this.f9906e.set(iR, bool.booleanValue());
        }
        Boolean bool2 = cVar.f9739d;
        if (bool2 != null) {
            this.f9905d.set(iR, bool2.booleanValue());
        }
        if (cVar.f9740e != null) {
            Integer numValueOf = Integer.valueOf(iR);
            Map map = this.f9907f;
            Long l9 = (Long) map.get(numValueOf);
            long jLongValue = cVar.f9740e.longValue() / 1000;
            if (l9 == null || jLongValue > l9.longValue()) {
                map.put(Integer.valueOf(iR), Long.valueOf(jLongValue));
            }
        }
        if (cVar.f9741f != null) {
            o.b bVar = this.f9908g;
            List arrayList = (List) bVar.getOrDefault(Integer.valueOf(iR), null);
            if (arrayList == null) {
                arrayList = new ArrayList();
                bVar.put(Integer.valueOf(iR), arrayList);
            }
            switch (i9) {
                case 0:
                    arrayList.clear();
                    break;
            }
            e9.a();
            h8 h8Var = this.f9909h;
            f fVarK = h8Var.k();
            h4 h4Var = y.f10326i0;
            String str = this.f9902a;
            if (fVarK.A(str, h4Var)) {
                switch (i9) {
                    case 0:
                        break;
                    default:
                        if (((com.google.android.gms.internal.measurement.w1) cVar.f9712i).D()) {
                            arrayList.clear();
                        }
                        break;
                }
            }
            e9.a();
            boolean zA = h8Var.k().A(str, h4Var);
            Long l10 = cVar.f9741f;
            if (!zA) {
                arrayList.add(Long.valueOf(l10.longValue() / 1000));
                return;
            }
            long jLongValue2 = l10.longValue() / 1000;
            if (arrayList.contains(Long.valueOf(jLongValue2))) {
                return;
            }
            arrayList.add(Long.valueOf(jLongValue2));
        }
    }

    public i8(h8 h8Var, String str, com.google.android.gms.internal.measurement.s3 s3Var, BitSet bitSet, BitSet bitSet2, o.b bVar, o.b bVar2) {
        this.f9909h = h8Var;
        this.f9902a = str;
        this.f9905d = bitSet;
        this.f9906e = bitSet2;
        this.f9907f = bVar;
        this.f9908g = new o.b();
        for (Integer num : (o.h) bVar2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) bVar2.getOrDefault(num, null));
            this.f9908g.put(num, arrayList);
        }
        this.f9903b = false;
        this.f9904c = s3Var;
    }
}
