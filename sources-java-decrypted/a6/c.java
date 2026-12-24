package a6;

import android.content.Context;
import f6.l;
import f6.t;
import j.d4;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements k6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f335c;

    public /* synthetic */ c(Context context, String str) {
        this.f333a = 2;
        this.f335c = context;
        this.f334b = str;
    }

    @Override // k6.a
    public final Object get() {
        int i9 = this.f333a;
        Object obj = this.f334b;
        Object obj2 = this.f335c;
        switch (i9) {
            case 0:
                g gVar = (g) obj;
                String strC = gVar.c();
                return new o6.a((Context) obj2, strC);
            case 1:
                f6.i iVar = (f6.i) obj;
                f6.c cVar = (f6.c) obj2;
                iVar.getClass();
                f6.f fVar = cVar.f4375f;
                d4 d4Var = new d4();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                HashSet hashSet4 = new HashSet();
                HashSet hashSet5 = new HashSet();
                for (l lVar : cVar.f4372c) {
                    int i10 = lVar.f4395c;
                    boolean z = i10 == 0;
                    int i11 = lVar.f4394b;
                    t tVar = lVar.f4393a;
                    if (z) {
                        if (i11 == 2) {
                            hashSet4.add(tVar);
                        } else {
                            hashSet.add(tVar);
                        }
                    } else if (i10 == 2) {
                        hashSet3.add(tVar);
                    } else if (i11 == 2) {
                        hashSet5.add(tVar);
                    } else {
                        hashSet2.add(tVar);
                    }
                }
                Set set = cVar.f4376g;
                if (!set.isEmpty()) {
                    hashSet.add(t.a(i6.a.class));
                }
                d4Var.f5324a = Collections.unmodifiableSet(hashSet);
                d4Var.f5325b = Collections.unmodifiableSet(hashSet2);
                d4Var.f5326c = Collections.unmodifiableSet(hashSet3);
                d4Var.f5327d = Collections.unmodifiableSet(hashSet4);
                d4Var.f5328e = Collections.unmodifiableSet(hashSet5);
                d4Var.f5329f = set;
                d4Var.f5330g = iVar;
                return fVar.b(d4Var);
            default:
                return new j6.g((Context) obj2, (String) obj);
        }
    }

    public /* synthetic */ c(Object obj, int i9, Object obj2) {
        this.f333a = i9;
        this.f334b = obj;
        this.f335c = obj2;
    }
}
