package b6;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: FontFamily.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000\"\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "Lb6/l;", "fonts", "Lb6/m;", "b", "([Lb6/l;)Lb6/m;", "Lb6/v0;", "typeface", "a", "(Lb6/v0;)Lb6/m;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {
    public static final m a(v0 v0Var) {
        return new LoadedFontFamily(v0Var);
    }

    public static final m b(l... lVarArr) {
        return new FontListFontFamily(kotlin.collections.n.f(lVarArr));
    }
}
