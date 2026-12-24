package k3;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends j0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Class f5972n;

    public f0(Class cls) {
        super(cls, 0);
        if (cls.isEnum()) {
            this.f5972n = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " is not an Enum type.").toString());
    }

    @Override // k3.j0, k3.k0
    public final String b() {
        return this.f5972n.getName();
    }

    @Override // k3.j0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Enum c(String str) {
        Object obj;
        v4.d.m(str, "value");
        Class cls = this.f5972n;
        Object[] enumConstants = cls.getEnumConstants();
        v4.d.l(enumConstants, "type.enumConstants");
        int length = enumConstants.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                obj = null;
                break;
            }
            obj = enumConstants[i9];
            if (r7.i.C0(((Enum) obj).name(), str)) {
                break;
            }
            i9++;
        }
        Enum r8 = (Enum) obj;
        if (r8 != null) {
            return r8;
        }
        throw new IllegalArgumentException("Enum value " + str + " not found for type " + cls.getName() + '.');
    }
}
