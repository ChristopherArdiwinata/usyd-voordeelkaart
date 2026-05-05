package if0;

import com.adyen.threeds2.R;
import f40.k;
import java.io.EOFException;
import jf0.e;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: utf8.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljf0/e;", "", "a", "(Ljf0/e;)Z", "okhttp-logging-interceptor"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final boolean a(e eVar) {
        s.i(eVar, "<this>");
        try {
            e eVar2 = new e();
            eVar.z(eVar2, 0L, k.k(eVar.getSize(), 64L));
            for (int i11 = 0; i11 < 16; i11++) {
                if (eVar2.a1()) {
                    return true;
                }
                int iD1 = eVar2.d1();
                if (Character.isISOControl(iD1) && !Character.isWhitespace(iD1)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
