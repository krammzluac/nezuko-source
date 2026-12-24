package r7;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements q7.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f7998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i7.e f8001d;

    public c(CharSequence charSequence, int i9, int i10, h hVar) {
        v4.d.m(charSequence, "input");
        this.f7998a = charSequence;
        this.f7999b = i9;
        this.f8000c = i10;
        this.f8001d = hVar;
    }

    @Override // q7.g
    public final Iterator iterator() {
        return new b(this);
    }
}
