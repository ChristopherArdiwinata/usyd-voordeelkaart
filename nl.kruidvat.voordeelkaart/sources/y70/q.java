package y70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Composers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ly70/t;", "sb", "Lx70/b;", "json", "Ly70/h;", "a", "(Ly70/t;Lx70/b;)Ly70/h;", "kotlinx-serialization-json"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {
    public static final h a(t sb2, x70.b json) {
        kotlin.jvm.internal.s.i(sb2, "sb");
        kotlin.jvm.internal.s.i(json, "json");
        return json.getConfiguration().getPrettyPrint() ? new p(sb2, json) : new h(sb2);
    }
}
