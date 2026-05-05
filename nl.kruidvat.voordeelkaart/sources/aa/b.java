package aa;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: DBUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lfa/b;", "connection", "Ll30/j0;", "a", "(Lfa/b;)V", "room-runtime_release"}, k = 5, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "androidx/room/util/DBUtil")
final /* synthetic */ class b {
    public static final void a(fa.b connection) {
        s.i(connection, "connection");
        List listC = u.c();
        fa.d dVarP1 = connection.P1("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (dVarP1.K1()) {
            try {
                listC.add(dVarP1.s1(0));
            } finally {
            }
        }
        j0 j0Var = j0.f45804a;
        x30.a.a(dVarP1, null);
        for (String str : u.a(listC)) {
            if (x60.r.V(str, "room_fts_content_sync_", false, 2, null)) {
                fa.a.a(connection, "DROP TRIGGER IF EXISTS " + str);
            }
        }
    }
}
