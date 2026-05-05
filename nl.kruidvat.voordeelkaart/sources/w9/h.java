package w9;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ConnectionPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lfa/c;", "driver", "", "fileName", "Lw9/b;", "b", "(Lfa/c;Ljava/lang/String;)Lw9/b;", "", "maxNumOfReaders", "maxNumOfWriters", "a", "(Lfa/c;Ljava/lang/String;II)Lw9/b;", "room-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    public static final b a(fa.c driver, String fileName, int i11, int i12) {
        s.i(driver, "driver");
        s.i(fileName, "fileName");
        return new g(driver, fileName, i11, i12);
    }

    public static final b b(fa.c driver, String fileName) {
        s.i(driver, "driver");
        s.i(fileName, "fileName");
        return new g(driver, fileName);
    }
}
