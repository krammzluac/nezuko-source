package h8;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class n extends d8.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f4948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f4950g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, p pVar, int i9, int i10) {
        super(str, true);
        this.f4948e = pVar;
        this.f4949f = i9;
        this.f4950g = i10;
    }

    @Override // d8.a
    public final long a() {
        u uVar = this.f4948e.f4955t;
        int i9 = this.f4949f;
        int i10 = this.f4950g;
        uVar.getClass();
        try {
            uVar.Q.k(i9, i10, true);
            return -1L;
        } catch (IOException e9) {
            uVar.b(e9);
            return -1L;
        }
    }
}
