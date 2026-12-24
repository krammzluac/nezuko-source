package f8;

import a8.v;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f4424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4426c;

    public h(v vVar, int i9, String str) {
        this.f4424a = vVar;
        this.f4425b = i9;
        this.f4426c = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4424a == v.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f4425b);
        sb.append(' ');
        sb.append(this.f4426c);
        String string = sb.toString();
        v4.d.l(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
