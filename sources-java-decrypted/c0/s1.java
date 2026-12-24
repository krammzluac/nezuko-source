package c0;

/* JADX INFO: loaded from: classes.dex */
public abstract class s1 extends l0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(i7.a aVar) {
        super(aVar);
        v4.d.m(aVar, "defaultFactory");
    }

    public final t1 b(Object obj) {
        return new t1(this, obj, true);
    }
}
