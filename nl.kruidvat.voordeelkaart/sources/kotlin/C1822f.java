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

/* JADX INFO: renamed from: e9.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0000\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\r\u001a\u00020\f2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ,\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\t2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0017\u001a\u00020\u00032\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Le9/f;", "Le9/h;", "", "", "<init>", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "Ll30/j0;", "q", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/util/List;)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/List;", "o", "(Ljava/lang/String;)Ljava/util/List;", "previousValue", "p", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "other", "s", "(Ljava/util/List;Ljava/util/List;)Z", "r", "(Ljava/util/List;)Ljava/util/List;", "m", "()Ljava/util/List;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1822f extends AbstractC1830h<List<? extends Boolean>> {
    public C1822f() {
        super(true);
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: b */
    public String getName() {
        return "List<Boolean>";
    }

    @Override // kotlin.AbstractC1830h
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public List<Boolean> k() {
        return u.n();
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public List<Boolean> a(Bundle bundle, String key) {
        s.i(bundle, "bundle");
        s.i(key, "key");
        Bundle bundleA = b.a(bundle);
        if (!b.b(bundleA, key) || b.y(bundleA, key)) {
            return null;
        }
        return n.k1(b.f(bundleA, key));
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public List<Boolean> l(String value) {
        s.i(value, "value");
        return u.e(AbstractC1895y1.f25282n.l(value));
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public List<Boolean> g(String value, List<Boolean> previousValue) {
        List<Boolean> listP0;
        s.i(value, "value");
        return (previousValue == null || (listP0 = u.P0(previousValue, l(value))) == null) ? l(value) : listP0;
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void h(Bundle bundle, String key, List<Boolean> value) {
        s.i(bundle, "bundle");
        s.i(key, "key");
        Bundle bundleA = i.a(bundle);
        if (value != null) {
            i.d(bundleA, key, u.d1(value));
        } else {
            i.m(bundleA, key);
        }
    }

    @Override // kotlin.AbstractC1830h
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public List<String> l(List<Boolean> value) {
        if (value == null) {
            return u.n();
        }
        ArrayList arrayList = new ArrayList(u.y(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Boolean) it.next()).booleanValue()));
        }
        return arrayList;
    }

    @Override // kotlin.AbstractC1895y1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public boolean j(List<Boolean> value, List<Boolean> other) {
        return n.d(value != null ? (Boolean[]) value.toArray(new Boolean[0]) : null, other != null ? (Boolean[]) other.toArray(new Boolean[0]) : null);
    }
}
