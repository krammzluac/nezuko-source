package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static n a(o oVar) {
        v4.d.m(oVar, "state");
        int iOrdinal = oVar.ordinal();
        if (iOrdinal == 2) {
            return n.ON_DESTROY;
        }
        if (iOrdinal == 3) {
            return n.ON_STOP;
        }
        if (iOrdinal != 4) {
            return null;
        }
        return n.ON_PAUSE;
    }

    public static n b(o oVar) {
        v4.d.m(oVar, "state");
        int iOrdinal = oVar.ordinal();
        if (iOrdinal == 1) {
            return n.ON_CREATE;
        }
        if (iOrdinal == 2) {
            return n.ON_START;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return n.ON_RESUME;
    }

    public static n c(o oVar) {
        v4.d.m(oVar, "state");
        int iOrdinal = oVar.ordinal();
        if (iOrdinal == 2) {
            return n.ON_CREATE;
        }
        if (iOrdinal == 3) {
            return n.ON_START;
        }
        if (iOrdinal != 4) {
            return null;
        }
        return n.ON_RESUME;
    }
}
