package k2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ComposePlugin.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0015\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "a", "()Ljava/lang/String;", "Lk2/d;", "feature", "b", "(Lk2/d;)Ljava/lang/String;", "kotlin-compose-compiler-plugin"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final String a() {
        return "plugin:androidx.compose.compiler.plugins.kotlin:" + a.INSTANCE.a().getOptionName();
    }

    public static final String b(d feature) {
        s.i(feature, "feature");
        return "Use " + a() + '=' + feature.getFeatureName() + " instead";
    }
}
