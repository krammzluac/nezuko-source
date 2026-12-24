package o;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6767e;

    public a(int i9, Object obj) {
        this.f6766d = i9;
        this.f6767e = obj;
    }

    @Override // i.d
    public final void d() {
        int i9 = this.f6766d;
        Object obj = this.f6767e;
        switch (i9) {
            case 0:
                ((b) obj).clear();
                break;
            default:
                ((c) obj).clear();
                break;
        }
    }

    @Override // i.d
    public final Object e(int i9, int i10) {
        int i11 = this.f6766d;
        Object obj = this.f6767e;
        switch (i11) {
            case 0:
                return ((b) obj).f6804t[(i9 << 1) + i10];
            default:
                return ((c) obj).f6772t[i9];
        }
    }

    @Override // i.d
    public final b f() {
        switch (this.f6766d) {
            case 0:
                return (b) this.f6767e;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }

    @Override // i.d
    public final int g() {
        int i9 = this.f6766d;
        Object obj = this.f6767e;
        switch (i9) {
            case 0:
                return ((b) obj).f6805u;
            default:
                return ((c) obj).f6773u;
        }
    }

    @Override // i.d
    public final int h(Object obj) {
        int i9 = this.f6766d;
        Object obj2 = this.f6767e;
        switch (i9) {
            case 0:
                return ((b) obj2).e(obj);
            default:
                return ((c) obj2).indexOf(obj);
        }
    }

    @Override // i.d
    public final int i(Object obj) {
        int i9 = this.f6766d;
        Object obj2 = this.f6767e;
        switch (i9) {
            case 0:
                return ((b) obj2).g(obj);
            default:
                return ((c) obj2).indexOf(obj);
        }
    }

    @Override // i.d
    public final void j(Object obj, Object obj2) {
        int i9 = this.f6766d;
        Object obj3 = this.f6767e;
        switch (i9) {
            case 0:
                ((b) obj3).put(obj, obj2);
                break;
            default:
                ((c) obj3).add(obj);
                break;
        }
    }

    @Override // i.d
    public final void k(int i9) {
        int i10 = this.f6766d;
        Object obj = this.f6767e;
        switch (i10) {
            case 0:
                ((b) obj).i(i9);
                break;
            default:
                ((c) obj).h(i9);
                break;
        }
    }

    @Override // i.d
    public final Object l(int i9, Object obj) {
        switch (this.f6766d) {
            case 0:
                int i10 = (i9 << 1) + 1;
                Object[] objArr = ((b) this.f6767e).f6804t;
                Object obj2 = objArr[i10];
                objArr[i10] = obj;
                return obj2;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }
}
