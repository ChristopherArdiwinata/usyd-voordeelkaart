package l90;

import com.adyen.threeds2.R;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.o;
import x60.r;

/* JADX INFO: compiled from: FirebaseGenericButtonEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ln80/a;", "Ll90/a;", "c", "(Ln80/a;)Ll90/a;", "", "input", "b", "(Ljava/lang/String;)Ljava/lang/String;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        s.h(lowerCase, "toLowerCase(...)");
        return r.m1(new o("\\s+").k(new o("[^a-z0-9_\\-\\s]").k(lowerCase, ""), " ")).toString();
    }

    public static final a c(n80.a aVar) {
        s.i(aVar, "<this>");
        return new a(aVar.getClickText(), aVar.getClickUrl(), aVar.getLocation());
    }
}
