package k3;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class t extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6041s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ u f6042t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(u uVar, int i9) {
        super(0);
        this.f6041s = i9;
        this.f6042t = uVar;
    }

    @Override // i7.a
    public final Object invoke() {
        u uVar = this.f6042t;
        int i9 = this.f6041s;
        switch (i9) {
            case 0:
                switch (i9) {
                    case 0:
                        String str = uVar.f6053j;
                        if (str != null) {
                            return Pattern.compile(str);
                        }
                        return null;
                    default:
                        String str2 = uVar.f6049f;
                        if (str2 != null) {
                            return Pattern.compile(str2, 2);
                        }
                        return null;
                }
            default:
                switch (i9) {
                    case 0:
                        String str3 = uVar.f6053j;
                        if (str3 != null) {
                            return Pattern.compile(str3);
                        }
                        return null;
                    default:
                        String str4 = uVar.f6049f;
                        if (str4 != null) {
                            return Pattern.compile(str4, 2);
                        }
                        return null;
                }
        }
    }
}
