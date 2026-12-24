package y1;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f10729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10730c;

    public e(int i9, int i10) {
        this.f10728a = i10;
        if (i10 != 1) {
            if (i9 <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.f10729b = new Object[i9];
        } else {
            if (i9 <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.f10729b = new Object[i9];
        }
    }

    public Object a() {
        int i9 = this.f10728a;
        Object[] objArr = this.f10729b;
        switch (i9) {
            case 0:
                int i10 = this.f10730c;
                if (i10 <= 0) {
                    return null;
                }
                int i11 = i10 - 1;
                Object obj = objArr[i11];
                objArr[i11] = null;
                this.f10730c = i11;
                return obj;
            default:
                int i12 = this.f10730c;
                if (i12 <= 0) {
                    return null;
                }
                int i13 = i12 - 1;
                Object obj2 = objArr[i13];
                objArr[i13] = null;
                this.f10730c = i13;
                return obj2;
        }
    }

    public boolean b(Object obj) {
        int i9 = this.f10728a;
        Object[] objArr = this.f10729b;
        switch (i9) {
            case 0:
                int i10 = this.f10730c;
                if (i10 >= objArr.length) {
                    return false;
                }
                objArr[i10] = obj;
                this.f10730c = i10 + 1;
                return true;
            default:
                int i11 = 0;
                while (true) {
                    int i12 = this.f10730c;
                    if (i11 >= i12) {
                        if (i12 >= objArr.length) {
                            return false;
                        }
                        objArr[i12] = obj;
                        this.f10730c = i12 + 1;
                        return true;
                    }
                    if (objArr[i11] == obj) {
                        throw new IllegalStateException("Already in the pool!");
                    }
                    i11++;
                }
                break;
        }
    }
}
