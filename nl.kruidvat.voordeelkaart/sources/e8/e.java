package e8;

import com.adyen.threeds2.R;
import e8.d;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.r0;
import l30.s;
import l30.z;

/* JADX INFO: compiled from: ActionParameters.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a1\u0010\u0005\u001a\u00020\u00042\"\u0010\u0003\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00010\u0000\"\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a1\u0010\b\u001a\u00020\u00072\"\u0010\u0003\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00010\u0000\"\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\n\u001a\u00020\u0007*\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "Le8/d$b;", "", "pairs", "Le8/d;", "a", "([Le8/d$b;)Le8/d;", "Le8/g;", "b", "([Le8/d$b;)Le8/g;", "c", "(Le8/d;)Le8/g;", "glance_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final d a(d.b<? extends Object>... bVarArr) {
        return b((d.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
    }

    public static final g b(d.b<? extends Object>... bVarArr) {
        ArrayList arrayList = new ArrayList(bVarArr.length);
        for (d.b<? extends Object> bVar : bVarArr) {
            arrayList.add(z.a(bVar.a(), bVar.b()));
        }
        s[] sVarArr = (s[]) arrayList.toArray(new s[0]);
        return new g(r0.m((s[]) Arrays.copyOf(sVarArr, sVarArr.length)));
    }

    public static final g c(d dVar) {
        return new g(r0.w(dVar.a()));
    }
}
