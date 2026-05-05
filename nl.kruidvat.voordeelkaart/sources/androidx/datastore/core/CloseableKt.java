package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Closeable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\u0005\u001a\u00028\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u0002*\u00028\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0007"}, d2 = {"Landroidx/datastore/core/Closeable;", "T", "R", "Lkotlin/Function1;", "block", "use", "(Landroidx/datastore/core/Closeable;Lz30/l;)Ljava/lang/Object;", "datastore-core"}, k = 2, mv = {2, 0, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class CloseableKt {
    public static final <T extends Closeable, R> R use(T t11, z30.l<? super T, ? extends R> block) throws Throwable {
        s.i(t11, "<this>");
        s.i(block, "block");
        try {
            R rInvoke = block.invoke(t11);
            q.b(1);
            try {
                t11.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
            if (th != null) {
                throw th;
            }
            q.a(1);
            return rInvoke;
        } catch (Throwable th3) {
            q.b(1);
            try {
                t11.close();
            } catch (Throwable th4) {
                l30.g.a(th3, th4);
            }
            throw th3;
        }
    }
}
