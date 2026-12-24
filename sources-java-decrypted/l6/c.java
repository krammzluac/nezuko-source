package l6;

/* JADX INFO: loaded from: classes.dex */
public final class c extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str) {
        super(str);
        q4.a.s("Detail message must not be empty", str);
    }
}
