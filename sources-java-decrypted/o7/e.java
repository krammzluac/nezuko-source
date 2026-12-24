package o7;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final e f6876v = new e(1, 0, 1);

    public final boolean b(int i9) {
        return this.f6869s <= i9 && i9 <= this.f6870t;
    }

    @Override // o7.c
    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            if (!isEmpty() || !((e) obj).isEmpty()) {
                e eVar = (e) obj;
                if (this.f6869s == eVar.f6869s) {
                    if (this.f6870t == eVar.f6870t) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // o7.c
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f6869s * 31) + this.f6870t;
    }

    @Override // o7.c
    public final boolean isEmpty() {
        return this.f6869s > this.f6870t;
    }

    @Override // o7.c
    public final String toString() {
        return this.f6869s + ".." + this.f6870t;
    }
}
