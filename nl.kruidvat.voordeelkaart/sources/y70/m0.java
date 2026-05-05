package y70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: StringJsonLexer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lx70/b;", "json", "", "source", "Ly70/l0;", "a", "(Lx70/b;Ljava/lang/String;)Ly70/l0;", "kotlinx-serialization-json"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m0 {
    public static final l0 a(x70.b json, String source) {
        kotlin.jvm.internal.s.i(json, "json");
        kotlin.jvm.internal.s.i(source, "source");
        return !json.getConfiguration().getAllowComments() ? new l0(source) : new n0(source);
    }
}
