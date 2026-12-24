package j8;

import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* JADX INFO: loaded from: classes.dex */
public final class e extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f5721a = new e();

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }

    @Override // java.util.logging.Handler
    public final void publish(LogRecord logRecord) {
        int i9;
        int iMin;
        v4.d.m(logRecord, "record");
        CopyOnWriteArraySet copyOnWriteArraySet = d.f5719a;
        String loggerName = logRecord.getLoggerName();
        v4.d.l(loggerName, "record.loggerName");
        int iIntValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            i9 = 5;
        } else {
            i9 = logRecord.getLevel().intValue() == level.intValue() ? 4 : 3;
        }
        String message = logRecord.getMessage();
        v4.d.l(message, "record.message");
        Throwable thrown = logRecord.getThrown();
        String strSubstring = (String) d.f5720b.get(loggerName);
        if (strSubstring == null) {
            int length = loggerName.length();
            if (23 <= length) {
                length = 23;
            }
            strSubstring = loggerName.substring(0, length);
            v4.d.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        if (Log.isLoggable(strSubstring, i9)) {
            if (thrown != null) {
                message = message + "\n" + Log.getStackTraceString(thrown);
            }
            int length2 = message.length();
            int i10 = 0;
            while (i10 < length2) {
                int iG0 = r7.i.G0(message, '\n', i10, false, 4);
                if (iG0 == -1) {
                    iG0 = length2;
                }
                while (true) {
                    iMin = Math.min(iG0, i10 + 4000);
                    String strSubstring2 = message.substring(i10, iMin);
                    v4.d.l(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    Log.println(i9, strSubstring, strSubstring2);
                    if (iMin >= iG0) {
                        break;
                    } else {
                        i10 = iMin;
                    }
                }
                i10 = iMin + 1;
            }
        }
    }
}
