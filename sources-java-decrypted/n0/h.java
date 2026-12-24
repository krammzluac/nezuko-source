package n0;

/* JADX INFO: loaded from: classes.dex */
public final class h extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final h f6633s = new h(2);

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        m mVar = (m) obj2;
        v4.d.m(str, "acc");
        v4.d.m(mVar, "element");
        if (str.length() == 0) {
            return mVar.toString();
        }
        return str + ", " + mVar;
    }
}
