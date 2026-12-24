package g1;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d0 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4493a;

    public /* synthetic */ d0(int i9) {
        this.f4493a = i9;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f4493a) {
            case 0:
                i0 i0Var = (i0) obj;
                i0 i0Var2 = (i0) obj2;
                float f9 = i0Var.R;
                float f10 = i0Var2.R;
                return f9 == f10 ? v4.d.v(i0Var.L, i0Var2.L) : Float.compare(f9, f10);
            case 1:
                y6.e eVar = (y6.e) obj;
                y6.e eVar2 = (y6.e) obj2;
                return (((Number) eVar.f10886t).intValue() - ((Number) eVar.f10885s).intValue()) - (((Number) eVar2.f10886t).intValue() - ((Number) eVar2.f10885s).intValue());
            default:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i9 = 0; i9 < bArr.length; i9++) {
                    byte b9 = bArr[i9];
                    byte b10 = bArr2[i9];
                    if (b9 != b10) {
                        return b9 - b10;
                    }
                }
                return 0;
        }
    }
}
