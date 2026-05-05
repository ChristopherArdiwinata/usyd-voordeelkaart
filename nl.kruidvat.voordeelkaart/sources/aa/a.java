package aa;

import com.adyen.threeds2.R;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import u9.t;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"aa/b", "aa/c"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final void a(fa.b bVar) {
        b.a(bVar);
    }

    public static final Object b(t tVar, boolean z11, Continuation<? super p30.h> continuation) {
        return c.a(tVar, z11, continuation);
    }

    public static final <R> R c(t tVar, boolean z11, boolean z12, z30.l<? super fa.b, ? extends R> lVar) {
        return (R) c.b(tVar, z11, z12, lVar);
    }

    public static final <R> Object d(t tVar, boolean z11, boolean z12, z30.l<? super fa.b, ? extends R> lVar, Continuation<? super R> continuation) {
        return c.c(tVar, z11, z12, lVar, continuation);
    }

    public static final int e(File file) throws IOException {
        return c.d(file);
    }
}
