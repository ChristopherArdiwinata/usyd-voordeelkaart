package q90;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: FirebaseDisableNotificationEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ls80/c;", "Lq90/e;", "a", "(Ls80/c;)Lq90/e;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    public static final e a(s80.c cVar) {
        s.i(cVar, "<this>");
        return new e(cVar.getEventLabel(), cVar.getContentName(), cVar.getContentType().getCode(), cVar.getLocation());
    }
}
