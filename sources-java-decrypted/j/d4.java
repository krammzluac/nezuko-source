package j;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d4 implements f6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f5325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f5326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f5327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f5329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f5330g;

    @Override // f6.d
    public final k6.a a(f6.t tVar) {
        if (((Set) this.f5325b).contains(tVar)) {
            return ((f6.d) this.f5330g).a(tVar);
        }
        throw new androidx.fragment.app.q(String.format("Attempting to request an undeclared dependency Provider<%s>.", tVar));
    }

    @Override // f6.d
    public final Object b(Class cls) {
        if (!((Set) this.f5324a).contains(f6.t.a(cls))) {
            throw new androidx.fragment.app.q(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        Object objB = ((f6.d) this.f5330g).b(cls);
        if (!cls.equals(i6.a.class)) {
            return objB;
        }
        return new f6.u();
    }

    @Override // f6.d
    public final k6.a c(Class cls) {
        return a(f6.t.a(cls));
    }

    @Override // f6.d
    public final Set d(f6.t tVar) {
        if (((Set) this.f5327d).contains(tVar)) {
            return ((f6.d) this.f5330g).d(tVar);
        }
        throw new androidx.fragment.app.q(String.format("Attempting to request an undeclared dependency Set<%s>.", tVar));
    }

    @Override // f6.d
    public final Object e(f6.t tVar) {
        if (((Set) this.f5324a).contains(tVar)) {
            return ((f6.d) this.f5330g).e(tVar);
        }
        throw new androidx.fragment.app.q(String.format("Attempting to request an undeclared dependency %s.", tVar));
    }

    public final m6.a f() {
        String strN = ((m6.c) this.f5325b) == null ? " registrationStatus" : "";
        if (((Long) this.f5328e) == null) {
            strN = strN.concat(" expiresInSecs");
        }
        if (((Long) this.f5329f) == null) {
            strN = a2.a.n(strN, " tokenCreationEpochInSecs");
        }
        if (strN.isEmpty()) {
            return new m6.a((String) this.f5324a, (m6.c) this.f5325b, (String) this.f5326c, (String) this.f5327d, ((Long) this.f5328e).longValue(), ((Long) this.f5329f).longValue(), (String) this.f5330g);
        }
        throw new IllegalStateException("Missing required properties:".concat(strN));
    }

    public final Set g(Class cls) {
        return d(f6.t.a(cls));
    }

    public final void h(m6.c cVar) {
        if (cVar == null) {
            throw new NullPointerException("Null registrationStatus");
        }
        this.f5325b = cVar;
    }
}
