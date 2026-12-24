package k3;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ j7.o f6029s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ List f6030t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ j7.q f6031u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ a0 f6032v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Bundle f6033w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(j7.o oVar, ArrayList arrayList, j7.q qVar, a0 a0Var, Bundle bundle) {
        super(1);
        this.f6029s = oVar;
        this.f6030t = arrayList;
        this.f6031u = qVar;
        this.f6032v = a0Var;
        this.f6033w = bundle;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        List listSubList;
        k kVar = (k) obj;
        v4.d.m(kVar, "entry");
        this.f6029s.f5711s = true;
        List list = this.f6030t;
        int iIndexOf = list.indexOf(kVar);
        if (iIndexOf != -1) {
            j7.q qVar = this.f6031u;
            int i9 = iIndexOf + 1;
            listSubList = list.subList(qVar.f5713s, i9);
            qVar.f5713s = i9;
        } else {
            listSubList = z6.q.f11103s;
        }
        this.f6032v.a(kVar.f5985t, this.f6033w, kVar, listSubList);
        return y6.l.f10897a;
    }
}
