package h8;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class t extends d8.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f4967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f4969g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(String str, u uVar, int i9, long j5) {
        super(str, true);
        this.f4967e = uVar;
        this.f4968f = i9;
        this.f4969g = j5;
    }

    @Override // d8.a
    public final long a() {
        u uVar = this.f4967e;
        try {
            uVar.Q.y(this.f4969g, this.f4968f);
            return -1L;
        } catch (IOException e9) {
            uVar.b(e9);
            return -1L;
        }
    }
}
