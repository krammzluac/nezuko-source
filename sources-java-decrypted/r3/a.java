package r3;

import com.nvidia.devtech.NvEventQueueActivity;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7932s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f7933t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7934u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f7935v;

    public /* synthetic */ a(int i9, int i10, Object obj, Serializable serializable) {
        this.f7932s = i10;
        this.f7935v = obj;
        this.f7933t = i9;
        this.f7934u = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f7932s;
        int i10 = this.f7933t;
        Object obj = this.f7934u;
        Object obj2 = this.f7935v;
        switch (i9) {
            case 0:
                ((b) obj2).f7937b.j(i10, obj);
                break;
            case 1:
                ((d) obj2).j(i10, obj);
                break;
            default:
                ((NvEventQueueActivity) obj2).lambda$setInputText$4((String) obj, i10);
                break;
        }
    }

    public /* synthetic */ a(NvEventQueueActivity nvEventQueueActivity, String str, int i9) {
        this.f7932s = 2;
        this.f7935v = nvEventQueueActivity;
        this.f7934u = str;
        this.f7933t = i9;
    }
}
