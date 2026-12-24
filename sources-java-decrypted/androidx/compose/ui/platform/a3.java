package androidx.compose.ui.platform;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import com.google.android.gms.internal.measurement.k4;
import com.google.android.gms.internal.measurement.n4;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a3 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f915b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a3(Object obj, int i9) {
        super(null);
        this.f914a = i9;
        this.f915b = obj;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        switch (this.f914a) {
            case 1:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        Cursor cursor;
        switch (this.f914a) {
            case 1:
                w2.a aVar = (w2.a) this.f915b;
                if (!aVar.f9624t || (cursor = aVar.f9625u) == null || cursor.isClosed()) {
                    return;
                }
                aVar.f9623s = aVar.f9625u.requery();
                return;
            case 2:
            default:
                super.onChange(z);
                return;
            case 3:
                ((k4) this.f915b).f2975a.set(true);
                return;
            case 4:
                n4 n4Var = (n4) this.f915b;
                synchronized (n4Var.f3055w) {
                    n4Var.f3056x = null;
                    n4Var.f3053u.run();
                    break;
                }
                synchronized (n4Var) {
                    try {
                        Iterator it = n4Var.f3057y.iterator();
                        if (it.hasNext()) {
                            a2.a.v(it.next());
                            throw null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a3(u7.c cVar, Handler handler, int i9) {
        super(handler);
        this.f914a = i9;
        this.f915b = cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(w2.a aVar) {
        super(new Handler());
        this.f914a = 1;
        this.f915b = aVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        int i9 = this.f914a;
        Object obj = this.f915b;
        switch (i9) {
            case 0:
                ((u7.g) obj).k(y6.l.f10897a);
                break;
            case 1:
            default:
                super.onChange(z, uri);
                break;
            case 2:
                ((androidx.emoji2.text.u) obj).c();
                break;
        }
    }
}
