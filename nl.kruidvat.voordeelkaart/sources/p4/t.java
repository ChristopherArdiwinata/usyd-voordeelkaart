package p4;

import com.adyen.threeds2.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: AutofillTree.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0011"}, d2 = {"Lp4/t;", "", "<init>", "()V", "", "id", "", "value", "Ll30/j0;", "b", "(ILjava/lang/String;)Ll30/j0;", "", "Lp4/s;", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "children", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@l30.e
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Map<Integer, s> children = new LinkedHashMap();

    public final Map<Integer, s> a() {
        return this.children;
    }

    public final j0 b(int id2, String value) {
        z30.l<String, j0> lVarC;
        s sVar = this.children.get(Integer.valueOf(id2));
        if (sVar == null || (lVarC = sVar.c()) == null) {
            return null;
        }
        lVarC.invoke(value);
        return j0.f45804a;
    }
}
