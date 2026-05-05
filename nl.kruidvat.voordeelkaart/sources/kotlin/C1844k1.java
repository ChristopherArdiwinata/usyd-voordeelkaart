package kotlin;

import com.adyen.threeds2.R;
import g40.d;
import g40.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k9.r;
import kotlin.C1840j1;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import m20.a;
import s70.b;
import s70.q;

/* JADX INFO: renamed from: e9.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavDestinationBuilder.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0003B-\b\u0000\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bB#\b\u0016\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\fB?\b\u0016\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\u0012\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r\u0012\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000e¢\u0006\u0004\b\n\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001f\u0010\u001eR\"\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0017\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010&\u001a\u0004\b'\u0010(R&\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010)R$\u00100\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00103\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0014018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010)R\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020\u0019048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\"\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u000208018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010)¨\u0006;"}, d2 = {"Le9/k1;", "Le9/j1;", a.f49006c, "", "Le9/i2;", "navigator", "", "id", "", "route", "<init>", "(Le9/i2;ILjava/lang/String;)V", "(Le9/i2;Ljava/lang/String;)V", "Lg40/d;", "", "Lg40/p;", "Le9/y1;", "typeMap", "(Le9/i2;Lg40/d;Ljava/util/Map;)V", "name", "Le9/z;", "argument", "Ll30/j0;", "a", "(Ljava/lang/String;Le9/z;)V", "Le9/d1;", "navDeepLink", "c", "(Le9/d1;)V", "e", "()Le9/j1;", "b", "Le9/i2;", "getNavigator", "()Le9/i2;", "I", "getId", "()I", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "Ljava/util/Map;", "", "Ljava/lang/CharSequence;", "getLabel", "()Ljava/lang/CharSequence;", "setLabel", "(Ljava/lang/CharSequence;)V", "label", "", "f", "arguments", "", "g", "Ljava/util/List;", "deepLinks", "Le9/v;", "h", "actions", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class C1844k1<D extends C1840j1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC1837i2<? extends D> navigator;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int id;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String route;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Map<p, ? extends AbstractC1895y1<?>> typeMap;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private CharSequence label;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Map<String, C1896z> arguments;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private List<C1816d1> deepLinks;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Map<Integer, C1884v> actions;

    public C1844k1(AbstractC1837i2<? extends D> navigator, int i11, String str) {
        s.i(navigator, "navigator");
        this.navigator = navigator;
        this.id = i11;
        this.route = str;
        this.arguments = new LinkedHashMap();
        this.deepLinks = new ArrayList();
        this.actions = new LinkedHashMap();
    }

    public final void a(String name, C1896z argument) {
        s.i(name, "name");
        s.i(argument, "argument");
        this.arguments.put(name, argument);
    }

    public D b() {
        D d11 = (D) e();
        d11.D(this.label);
        for (Map.Entry<String, C1896z> entry : this.arguments.entrySet()) {
            d11.b(entry.getKey(), entry.getValue());
        }
        Iterator<T> it = this.deepLinks.iterator();
        while (it.hasNext()) {
            d11.c((C1816d1) it.next());
        }
        for (Map.Entry<Integer, C1884v> entry2 : this.actions.entrySet()) {
            d11.A(entry2.getKey().intValue(), entry2.getValue());
        }
        String str = this.route;
        if (str != null) {
            d11.G(str);
        }
        int i11 = this.id;
        if (i11 != -1) {
            d11.B(i11);
        }
        return d11;
    }

    public final void c(C1816d1 navDeepLink) {
        s.i(navDeepLink, "navDeepLink");
        this.deepLinks.add(navDeepLink);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getRoute() {
        return this.route;
    }

    protected D e() {
        return (D) this.navigator.c();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1844k1(AbstractC1837i2<? extends D> navigator, String str) {
        this(navigator, -1, str);
        s.i(navigator, "navigator");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1844k1(AbstractC1837i2<? extends D> navigator, d<?> dVar, Map<p, AbstractC1895y1<?>> typeMap) {
        b bVarB;
        b bVarB2;
        s.i(navigator, "navigator");
        s.i(typeMap, "typeMap");
        int iJ = (dVar == null || (bVarB2 = q.b(dVar)) == null) ? -1 : r.j(bVarB2);
        String strO = null;
        if (dVar != null && (bVarB = q.b(dVar)) != null) {
            strO = r.o(bVarB, typeMap, null, 2, null);
        }
        this(navigator, iJ, strO);
        if (dVar != null) {
            for (C1874s c1874s : r.k(q.b(dVar), typeMap)) {
                this.arguments.put(c1874s.d(), c1874s.c());
            }
        }
        this.typeMap = typeMap;
    }
}
