package x1;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h {
    public final /* synthetic */ k z;

    public j(k kVar) {
        this.z = kVar;
    }

    @Override // x1.h
    public final String g() {
        i iVar = (i) this.z.f10572s.get();
        if (iVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + iVar.f10568a + "]";
    }
}
