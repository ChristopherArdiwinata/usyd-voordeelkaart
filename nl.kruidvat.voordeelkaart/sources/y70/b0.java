package y70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: JsonStreams.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"T", "Lx70/b;", "json", "Ly70/t;", "writer", "Ls70/i;", "serializer", "value", "Ll30/j0;", "a", "(Lx70/b;Ly70/t;Ls70/i;Ljava/lang/Object;)V", "kotlinx-serialization-json"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b0 {
    public static final <T> void a(x70.b json, t writer, s70.i<? super T> serializer, T t11) {
        kotlin.jvm.internal.s.i(json, "json");
        kotlin.jvm.internal.s.i(writer, "writer");
        kotlin.jvm.internal.s.i(serializer, "serializer");
        new j0(writer, json, q0.OBJ, new x70.s[q0.b().size()]).l(serializer, t11);
    }
}
