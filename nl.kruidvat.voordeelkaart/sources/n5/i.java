package n5;

import com.adyen.threeds2.R;
import kotlin.AbstractC3853j0;
import kotlin.Metadata;

/* JADX INFO: compiled from: CompositionLocalConsumerModifierNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "Ln5/h;", "Lz3/j0;", "local", "a", "(Ln5/h;Lz3/j0;)Ljava/lang/Object;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    public static final <T> T a(h hVar, AbstractC3853j0<T> abstractC3853j0) {
        if (!hVar.getNode().getIsAttached()) {
            k5.a.c("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        return (T) k.q(hVar).getCompositionLocalMap().b(abstractC3853j0);
    }
}
