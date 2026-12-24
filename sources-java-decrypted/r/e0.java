package r;

import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7553s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ i7.a f7554t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(i7.a aVar, int i9) {
        super(0);
        this.f7553s = i9;
        this.f7554t = aVar;
    }

    @Override // i7.a
    public final Object invoke() {
        int i9 = this.f7553s;
        i7.a aVar = this.f7554t;
        switch (i9) {
            case 0:
                switch (i9) {
                    case 0:
                        aVar.invoke();
                        return Boolean.TRUE;
                    default:
                        aVar.invoke();
                        return Boolean.TRUE;
                }
            case 1:
                switch (i9) {
                    case 0:
                        aVar.invoke();
                        return Boolean.TRUE;
                    default:
                        aVar.invoke();
                        return Boolean.TRUE;
                }
            case 2:
                return aVar.invoke();
            case 3:
                return aVar.invoke();
            default:
                try {
                    return (List) aVar.invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return z6.q.f11103s;
                }
        }
    }
}
