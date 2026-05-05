package kotlin;

import android.os.Bundle;
import ba.b;
import ba.i;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: e9.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u00020\u000b2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ&\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00162\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00192\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Le9/m;", "Le9/h;", "", "<init>", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "Ll30/j0;", "q", "(Landroid/os/Bundle;Ljava/lang/String;[I)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)[I", "o", "(Ljava/lang/String;)[I", "previousValue", "p", "(Ljava/lang/String;[I)[I", "other", "", "s", "([I[I)Z", "", "r", "([I)Ljava/util/List;", "m", "()[I", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1850m extends AbstractC1830h<int[]> {
    public C1850m() {
        super(true);
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: b */
    public String getName() {
        return "integer[]";
    }

    @Override // kotlin.AbstractC1830h
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public int[] k() {
        return new int[0];
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int[] a(Bundle bundle, String key) {
        s.i(bundle, "bundle");
        s.i(key, "key");
        Bundle bundleA = b.a(bundle);
        if (!b.b(bundleA, key) || b.y(bundleA, key)) {
            return null;
        }
        return b.m(bundleA, key);
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public int[] l(String value) {
        s.i(value, "value");
        return new int[]{AbstractC1895y1.f25272d.l(value).intValue()};
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public int[] g(String value, int[] previousValue) {
        int[] iArrH;
        s.i(value, "value");
        return (previousValue == null || (iArrH = n.H(previousValue, l(value))) == null) ? l(value) : iArrH;
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void h(Bundle bundle, String key, int[] value) {
        s.i(bundle, "bundle");
        s.i(key, "key");
        Bundle bundleA = i.a(bundle);
        if (value != null) {
            i.j(bundleA, key, value);
        } else {
            i.m(bundleA, key);
        }
    }

    @Override // kotlin.AbstractC1830h
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public List<String> l(int[] value) {
        List<Integer> listG1;
        if (value == null || (listG1 = n.g1(value)) == null) {
            return u.n();
        }
        ArrayList arrayList = new ArrayList(u.y(listG1, 10));
        Iterator<T> it = listG1.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        return arrayList;
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public boolean j(int[] value, int[] other) {
        return n.d(value != null ? n.U(value) : null, other != null ? n.U(other) : null);
    }
}
