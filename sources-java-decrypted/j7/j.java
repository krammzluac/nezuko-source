package j7;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends n implements p7.d {
    @Override // j7.b
    public final p7.a a() {
        t.f5716a.getClass();
        return this;
    }

    public final void d() {
        if (this.f5710y) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
        }
        p7.a aVarC = c();
        if (aVarC == this) {
            throw new y6.d("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((j) ((p7.d) ((p7.e) aVarC))).d();
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        ((k) this).d();
        throw null;
    }
}
