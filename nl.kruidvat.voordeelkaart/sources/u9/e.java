package u9;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: EntityDeleteOrUpdateAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H$¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H$¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lu9/e;", "T", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", "Lfa/d;", "statement", "entity", "Ll30/j0;", "a", "(Lfa/d;Ljava/lang/Object;)V", "Lfa/b;", "connection", "", "c", "(Lfa/b;Ljava/lang/Object;)I", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class e<T> {
    protected abstract void a(fa.d statement, T entity);

    protected abstract String b();

    public final int c(fa.b connection, T entity) throws Exception {
        kotlin.jvm.internal.s.i(connection, "connection");
        if (entity == null) {
            return 0;
        }
        fa.d dVarP1 = connection.P1(b());
        try {
            a(dVarP1, entity);
            dVarP1.K1();
            x30.a.a(dVarP1, null);
            return aa.k.a(connection);
        } finally {
        }
    }
}
