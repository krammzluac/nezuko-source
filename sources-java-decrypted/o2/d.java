package o2;

import android.content.Context;
import j.r;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f6839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f6840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6841e;

    public /* synthetic */ d(String str, Context context, r rVar, int i9, int i10) {
        this.f6837a = i10;
        this.f6838b = str;
        this.f6839c = context;
        this.f6840d = rVar;
        this.f6841e = i9;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str = this.f6838b;
        Context context = this.f6839c;
        r rVar = this.f6840d;
        int i9 = this.f6841e;
        int i10 = this.f6837a;
        switch (i10) {
            case 0:
                switch (i10) {
                    case 0:
                        return g.a(str, context, rVar, i9);
                    default:
                        try {
                            return g.a(str, context, rVar, i9);
                        } catch (Throwable unused) {
                            return new f(-3);
                        }
                }
            default:
                switch (i10) {
                    case 0:
                        return g.a(str, context, rVar, i9);
                    default:
                        try {
                            return g.a(str, context, rVar, i9);
                        } catch (Throwable unused2) {
                            return new f(-3);
                        }
                }
        }
    }
}
