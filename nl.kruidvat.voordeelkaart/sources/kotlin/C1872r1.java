package kotlin;

import android.os.Bundle;
import ba.b;
import ba.i;
import com.adyen.threeds2.R;
import j7.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC1837i2;
import kotlin.C1840j1;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s;
import l30.z;
import z30.l;

/* JADX INFO: renamed from: e9.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavGraphNavigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@AbstractC1837i2.b("navigation")
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\b\u0017\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0014\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Le9/r1;", "Le9/i2;", "Le9/n1;", "Le9/j2;", "navigatorProvider", "<init>", "(Le9/j2;)V", "Le9/d0;", "entry", "Le9/v1;", "navOptions", "Le9/i2$a;", "navigatorExtras", "Ll30/j0;", "r", "(Le9/d0;Le9/v1;Le9/i2$a;)V", "q", "()Le9/n1;", "", "entries", "g", "(Ljava/util/List;Le9/v1;Le9/i2$a;)V", "d", "Le9/j2;", "e", "a", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class C1872r1 extends AbstractC1837i2<C1856n1> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final C1841j2 navigatorProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1872r1(C1841j2 navigatorProvider) {
        super("navigation");
        s.i(navigatorProvider, "navigatorProvider");
        this.navigatorProvider = navigatorProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v16, types: [T, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, android.os.Bundle] */
    private final void r(C1815d0 entry, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras) {
        l30.s[] sVarArr;
        C1840j1 destination = entry.getDestination();
        s.g(destination, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        C1856n1 c1856n1 = (C1856n1) destination;
        final n0 n0Var = new n0();
        n0Var.f45123a = entry.b();
        int iQ = c1856n1.Q();
        String strR = c1856n1.R();
        if (iQ == 0 && strR == null) {
            throw new IllegalStateException(("no start destination defined via app:startDestination for " + c1856n1.m()).toString());
        }
        C1840j1 c1840j1M = strR != null ? c1856n1.M(strR, false) : c1856n1.O().e(iQ);
        if (c1840j1M == null) {
            throw new IllegalArgumentException("navigation destination " + c1856n1.P() + " is not a direct child of this NavGraph");
        }
        if (strR != null) {
            if (!s.e(strR, c1840j1M.r())) {
                C1840j1.b bVarW = c1840j1M.w(strR);
                Bundle matchingArgs = bVarW != null ? bVarW.getMatchingArgs() : null;
                if (matchingArgs != null && !b.x(b.a(matchingArgs))) {
                    Map mapI = r0.i();
                    if (mapI.isEmpty()) {
                        sVarArr = new l30.s[0];
                    } else {
                        ArrayList arrayList = new ArrayList(mapI.size());
                        for (Map.Entry entry2 : mapI.entrySet()) {
                            arrayList.add(z.a((String) entry2.getKey(), entry2.getValue()));
                        }
                        sVarArr = (l30.s[]) arrayList.toArray(new l30.s[0]);
                    }
                    ?? B = c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
                    Bundle bundleA = i.a(B);
                    i.b(bundleA, matchingArgs);
                    Bundle bundle = (Bundle) n0Var.f45123a;
                    if (bundle != null) {
                        i.b(bundleA, bundle);
                    }
                    n0Var.f45123a = B;
                }
            }
            if (!c1840j1M.j().isEmpty()) {
                List<String> listA = C1807b0.a(c1840j1M.j(), new l() { // from class: e9.q1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C1872r1.s(n0Var, (String) obj));
                    }
                });
                if (!listA.isEmpty()) {
                    throw new IllegalArgumentException(("Cannot navigate to startDestination " + c1840j1M + ". Missing required arguments [" + listA + ']').toString());
                }
            }
        }
        this.navigatorProvider.e(c1840j1M.getNavigatorName()).g(u.e(d().b(c1840j1M, c1840j1M.d((Bundle) n0Var.f45123a))), navOptions, navigatorExtras);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean s(n0 n0Var, String key) {
        s.i(key, "key");
        T t11 = n0Var.f45123a;
        return t11 == 0 || !b.b(b.a((Bundle) t11), key);
    }

    @Override // kotlin.AbstractC1837i2
    public void g(List<C1815d0> entries, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras) {
        s.i(entries, "entries");
        Iterator<C1815d0> it = entries.iterator();
        while (it.hasNext()) {
            r(it.next(), navOptions, navigatorExtras);
        }
    }

    @Override // kotlin.AbstractC1837i2
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public C1856n1 c() {
        return new C1856n1(this);
    }
}
