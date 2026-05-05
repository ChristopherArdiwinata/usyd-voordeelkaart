package j9;

import android.net.Uri;
import android.os.Bundle;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C1805a2;
import kotlin.C1807b0;
import kotlin.C1816d1;
import kotlin.C1832h1;
import kotlin.C1840j1;
import kotlin.C1896z;
import kotlin.Metadata;
import kotlin.collections.r0;

/* JADX INFO: compiled from: NavDestinationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010 \u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\f2\u000e\u0010\u000e\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001fH\u0000¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\rH\u0000¢\u0006\u0004\b$\u0010%J'\u0010'\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f2\u000e\u0010&\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001fH\u0000¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R$\u00103\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R \u00109\u001a\b\u0012\u0004\u0012\u00020\u0006048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R.\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0:8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R*\u0010B\u001a\u00020A2\u0006\u0010B\u001a\u00020A8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR.\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\bI\u0010.\u001a\u0004\bJ\u00100\"\u0004\bK\u00102R\u001e\u0010N\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010M¨\u0006O"}, d2 = {"Lj9/a0;", "", "Le9/j1;", "destination", "<init>", "(Le9/j1;)V", "Le9/d1;", "deepLink", "Landroid/net/Uri;", "Landroidx/navigation/NavUri;", "uri", "", "", "Le9/z;", "arguments", "", "p", "(Le9/d1;Landroid/net/Uri;Ljava/util/Map;)Z", "navDeepLink", "Ll30/j0;", "i", "(Le9/d1;)V", "route", "Le9/j1$b;", "t", "(Ljava/lang/String;)Le9/j1$b;", "Le9/h1;", "navDeepLinkRequest", "s", "(Le9/h1;)Le9/j1$b;", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "r", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "argumentName", "argument", "g", "(Ljava/lang/String;Le9/z;)V", "args", "j", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "a", "Le9/j1;", "getDestination", "()Le9/j1;", "b", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "v", "(Ljava/lang/String;)V", "idName", "", "c", "Ljava/util/List;", "l", "()Ljava/util/List;", "deepLinks", "", "d", "Ljava/util/Map;", "k", "()Ljava/util/Map;", "setArguments$navigation_common_release", "(Ljava/util/Map;)V", "", "id", "e", "I", "m", "()I", "u", "(I)V", "f", "o", "w", "Ll30/m;", "Ll30/m;", "routeDeepLink", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C1840j1 destination;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String idName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<C1816d1> deepLinks;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Map<String, C1896z> arguments;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int id;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String route;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private l30.m<C1816d1> routeDeepLink;

    public a0(C1840j1 destination) {
        kotlin.jvm.internal.s.i(destination, "destination");
        this.destination = destination;
        this.deepLinks = new ArrayList();
        this.arguments = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(C1816d1 c1816d1, String key) {
        kotlin.jvm.internal.s.i(key, "key");
        return !c1816d1.q().contains(key);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1816d1 f(String str) {
        return new C1816d1.a().d(str).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(C1816d1 c1816d1, String key) {
        kotlin.jvm.internal.s.i(key, "key");
        return !c1816d1.q().contains(key);
    }

    private final boolean p(C1816d1 deepLink, Uri uri, Map<String, C1896z> arguments) {
        final Bundle bundleX = deepLink.x(uri, arguments);
        return C1807b0.a(arguments, new z30.l() { // from class: j9.z
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(a0.q(bundleX, (String) obj));
            }
        }).isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(Bundle bundle, String key) {
        kotlin.jvm.internal.s.i(key, "key");
        return !ba.b.b(ba.b.a(bundle), key);
    }

    public final void g(String argumentName, C1896z argument) {
        kotlin.jvm.internal.s.i(argumentName, "argumentName");
        kotlin.jvm.internal.s.i(argument, "argument");
        this.arguments.put(argumentName, argument);
    }

    public final void i(final C1816d1 navDeepLink) {
        kotlin.jvm.internal.s.i(navDeepLink, "navDeepLink");
        List<String> listA = C1807b0.a(this.arguments, new z30.l() { // from class: j9.w
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(a0.h(navDeepLink, (String) obj));
            }
        });
        if (listA.isEmpty()) {
            this.deepLinks.add(navDeepLink);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + navDeepLink.getUriPattern() + " can't be used to open destination " + this.destination + ".\nFollowing required arguments are missing: " + listA).toString());
    }

    public final Bundle j(Bundle args) {
        l30.s[] sVarArr;
        if (args == null && this.arguments.isEmpty()) {
            return null;
        }
        Map mapI = r0.i();
        if (mapI.isEmpty()) {
            sVarArr = new l30.s[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList.add(l30.z.a((String) entry.getKey(), entry.getValue()));
            }
            sVarArr = (l30.s[]) arrayList.toArray(new l30.s[0]);
        }
        Bundle bundleB = j7.c.b((l30.s[]) Arrays.copyOf(sVarArr, sVarArr.length));
        ba.i.a(bundleB);
        for (Map.Entry<String, C1896z> entry2 : this.arguments.entrySet()) {
            entry2.getValue().e(entry2.getKey(), bundleB);
        }
        if (args != null) {
            ba.i.b(ba.i.a(bundleB), args);
            for (Map.Entry<String, C1896z> entry3 : this.arguments.entrySet()) {
                String key = entry3.getKey();
                C1896z value = entry3.getValue();
                if (!value.getIsDefaultValueUnknown() && !value.f(key, bundleB)) {
                    throw new IllegalArgumentException(("Wrong argument type for '" + key + "' in argument savedState. " + value.a().getName() + " expected.").toString());
                }
            }
        }
        return bundleB;
    }

    public final Map<String, C1896z> k() {
        return this.arguments;
    }

    public final List<C1816d1> l() {
        return this.deepLinks;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getIdName() {
        return this.idName;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getRoute() {
        return this.route;
    }

    public final boolean r(String route, Bundle arguments) {
        kotlin.jvm.internal.s.i(route, "route");
        if (kotlin.jvm.internal.s.e(this.route, route)) {
            return true;
        }
        C1840j1.b bVarT = t(route);
        if (kotlin.jvm.internal.s.e(this.destination, bVarT != null ? bVarT.getDestination() : null)) {
            return bVarT.d(arguments);
        }
        return false;
    }

    public final C1840j1.b s(C1832h1 navDeepLinkRequest) {
        kotlin.jvm.internal.s.i(navDeepLinkRequest, "navDeepLinkRequest");
        if (this.deepLinks.isEmpty()) {
            return null;
        }
        C1840j1.b bVar = null;
        for (C1816d1 c1816d1 : this.deepLinks) {
            Uri uri = navDeepLinkRequest.getUri();
            if (c1816d1.N(navDeepLinkRequest)) {
                Bundle bundleV = uri != null ? c1816d1.v(uri, this.arguments) : null;
                int iK = c1816d1.k(uri);
                String action = navDeepLinkRequest.getAction();
                boolean z11 = action != null && kotlin.jvm.internal.s.e(action, c1816d1.getAction());
                String mimeType = navDeepLinkRequest.getMimeType();
                int iC = mimeType != null ? c1816d1.C(mimeType) : -1;
                if (bundleV == null) {
                    if (z11 || iC > -1) {
                        if (p(c1816d1, uri, this.arguments)) {
                        }
                    }
                }
                C1840j1.b bVar2 = new C1840j1.b(this.destination, bundleV, c1816d1.getIsExactDeepLink(), iK, z11, iC);
                if (bVar == null || bVar2.compareTo(bVar) > 0) {
                    bVar = bVar2;
                }
            }
        }
        return bVar;
    }

    public final C1840j1.b t(String route) {
        C1816d1 value;
        Uri uriA;
        Bundle bundleV;
        kotlin.jvm.internal.s.i(route, "route");
        l30.m<C1816d1> mVar = this.routeDeepLink;
        if (mVar == null || (value = mVar.getValue()) == null || (bundleV = value.v((uriA = C1805a2.a(C1840j1.INSTANCE.c(route))), this.arguments)) == null) {
            return null;
        }
        return new C1840j1.b(this.destination, bundleV, value.getIsExactDeepLink(), value.k(uriA), false, -1);
    }

    public final void u(int i11) {
        this.id = i11;
        this.idName = null;
    }

    public final void v(String str) {
        this.idName = str;
    }

    public final void w(String str) {
        if (str == null) {
            u(0);
        } else {
            if (x60.r.q0(str)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            final String strC = C1840j1.INSTANCE.c(str);
            final C1816d1 c1816d1A = new C1816d1.a().d(strC).a();
            List<String> listA = C1807b0.a(this.arguments, new z30.l() { // from class: j9.x
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(a0.e(c1816d1A, (String) obj));
                }
            });
            if (!listA.isEmpty()) {
                throw new IllegalArgumentException(("Cannot set route \"" + str + "\" for destination " + this.destination + ". Following required arguments are missing: " + listA).toString());
            }
            this.routeDeepLink = l30.n.b(new z30.a() { // from class: j9.y
                @Override // z30.a
                public final Object invoke() {
                    return a0.f(strC);
                }
            });
            u(strC.hashCode());
        }
        this.route = str;
    }
}
