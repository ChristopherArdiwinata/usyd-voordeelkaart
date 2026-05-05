package aa;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ConnectionUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lfa/b;", "connection", "", "a", "(Lfa/b;)I", "room-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {
    public static final int a(fa.b connection) throws Exception {
        s.i(connection, "connection");
        fa.d dVarP1 = connection.P1("SELECT changes()");
        try {
            dVarP1.K1();
            int i11 = (int) dVarP1.getLong(0);
            x30.a.a(dVarP1, null);
            return i11;
        } finally {
        }
    }
}
