package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class j6 extends IOException {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f2968s = 0;

    public static j6 a() {
        return new j6("Protocol message had invalid UTF-8.");
    }

    public static j6 b() {
        return new j6("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static j6 c() {
        return new j6("Failed to parse the message.");
    }

    public static j6 d() {
        return new j6("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
