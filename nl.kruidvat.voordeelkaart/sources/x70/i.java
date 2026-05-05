package x70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: JsonElementBuilders.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a1\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\n\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lx70/c0;", "", "key", "Lkotlin/Function1;", "Ll30/j0;", "builderAction", "Lx70/h;", "b", "(Lx70/c0;Ljava/lang/String;Lz30/l;)Lx70/h;", "value", "a", "(Lx70/c0;Ljava/lang/String;Ljava/lang/String;)Lx70/h;", "kotlinx-serialization-json"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    public static final h a(c0 c0Var, String key, String str) {
        kotlin.jvm.internal.s.i(c0Var, "<this>");
        kotlin.jvm.internal.s.i(key, "key");
        return c0Var.b(key, j.a(str));
    }

    public static final h b(c0 c0Var, String key, z30.l<? super c0, j0> builderAction) {
        kotlin.jvm.internal.s.i(c0Var, "<this>");
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(builderAction, "builderAction");
        c0 c0Var2 = new c0();
        builderAction.invoke(c0Var2);
        return c0Var.b(key, c0Var2.a());
    }
}
