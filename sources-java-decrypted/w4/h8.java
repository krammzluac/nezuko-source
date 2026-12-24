package w4;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class h8 extends s7 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashSet f9874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public o.b f9875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f9876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f9877h;

    @Override // w4.s7
    public final boolean u() {
        return false;
    }

    public final i8 v(Integer num) {
        if (this.f9875f.containsKey(num)) {
            return (i8) this.f9875f.getOrDefault(num, null);
        }
        i8 i8Var = new i8(this, this.f9873d);
        this.f9875f.put(num, i8Var);
        return i8Var;
    }
}
