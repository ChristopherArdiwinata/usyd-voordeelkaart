package kotlin;

import a40.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import f2.m1;
import f2.o1;
import j9.c0;
import java.util.Collection;
import java.util.Iterator;
import kotlin.C1840j1;
import kotlin.C1856n1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import s70.b;
import w60.h;
import w60.k;
import z30.l;

/* JADX INFO: renamed from: e9.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavGraph.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010)\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0016\u0018\u0000 `2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002:\u0001aB\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0019\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u000b2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010 ¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J9\u0010)\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010%\u001a\u00020$2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u0004\u0018\u00010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u0010H\u0007¢\u0006\u0004\b.\u0010/J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u000100H\u0086\u0002¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u00020\u000b2\u0006\u00103\u001a\u00020$¢\u0006\u0004\b4\u00105J\u0015\u00107\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000e¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\u000b\"\b\b\u0000\u0010\u0019*\u0002092\u0006\u00106\u001a\u00028\u0000¢\u0006\u0004\b:\u0010;J7\u0010@\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u00192\f\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00000<2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000e0>H\u0007¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u000eH\u0016¢\u0006\u0004\bB\u0010CJ\u001a\u0010E\u001a\u00020\u00102\b\u0010D\u001a\u0004\u0018\u000109H\u0096\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020$H\u0016¢\u0006\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR+\u0010R\u001a\u00020$2\u0006\u0010M\u001a\u00020$8G@BX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bN\u0010H\"\u0004\bO\u00105*\u0004\bP\u0010QR!\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010S8GX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\bT\u0010U*\u0004\bV\u0010QR\u0014\u0010X\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010CR/\u0010\\\u001a\u0004\u0018\u00010\u000e2\b\u0010M\u001a\u0004\u0018\u00010\u000e8F@BX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bY\u0010C\"\u0004\bZ\u00108*\u0004\b[\u0010QR\u001b\u0010_\u001a\u00020\u000e8GX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b]\u0010C*\u0004\b^\u0010Q¨\u0006b"}, d2 = {"Le9/n1;", "Le9/j1;", "", "Le9/i2;", "navGraphNavigator", "<init>", "(Le9/i2;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Ll30/j0;", "x", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "route", "", "searchChildren", "searchParent", "lastVisited", "Le9/j1$b;", "U", "(Ljava/lang/String;ZZLe9/j1;)Le9/j1$b;", "Le9/h1;", "navDeepLinkRequest", "T", "(Le9/h1;ZZLe9/j1;)Le9/j1$b;", "v", "(Le9/h1;)Le9/j1$b;", "node", "I", "(Le9/j1;)V", "", "nodes", "J", "(Ljava/util/Collection;)V", "", "resId", "K", "(I)Le9/j1;", "matchingDest", "N", "(ILe9/j1;ZLe9/j1;)Le9/j1;", i.f21760u, "(Ljava/lang/String;)Le9/j1;", "searchParents", "M", "(Ljava/lang/String;Z)Le9/j1;", "", "iterator", "()Ljava/util/Iterator;", "startDestId", "V", "(I)V", "startDestRoute", "X", "(Ljava/lang/String;)V", "", "W", "(Ljava/lang/Object;)V", "Ls70/b;", "serializer", "Lkotlin/Function1;", "parseRoute", "Y", "(Ls70/b;Lz30/l;)V", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lj9/c0;", "h", "Lj9/c0;", "impl", "<set-?>", "Q", "Z", "getStartDestinationId$delegate", "(Le9/n1;)Ljava/lang/Object;", "startDestinationId", "Lf2/m1;", "O", "()Lf2/m1;", "getNodes$delegate", "m", "displayName", "R", "setStartDestinationRoute", "getStartDestinationRoute$delegate", "startDestinationRoute", i.f21752m, "getStartDestDisplayName$delegate", "startDestDisplayName", "i", "a", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class C1856n1 extends C1840j1 implements Iterable<C1840j1>, a {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final c0 impl;

    /* JADX INFO: renamed from: e9.n1$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavGraph.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b*\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Le9/n1$a;", "", "<init>", "()V", "Le9/n1;", "Le9/j1;", "d", "(Le9/n1;)Le9/j1;", "Lw60/h;", "b", "(Le9/n1;)Lw60/h;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C1840j1 c(C1840j1 it) {
            s.i(it, "it");
            if (!(it instanceof C1856n1)) {
                return null;
            }
            C1856n1 c1856n1 = (C1856n1) it;
            return c1856n1.K(c1856n1.Q());
        }

        public final h<C1840j1> b(C1856n1 c1856n1) {
            s.i(c1856n1, "<this>");
            return k.n(c1856n1, new l() { // from class: e9.m1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C1856n1.Companion.c((C1840j1) obj);
                }
            });
        }

        public final C1840j1 d(C1856n1 c1856n1) {
            s.i(c1856n1, "<this>");
            return (C1840j1) k.Q(b(c1856n1));
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1856n1(AbstractC1837i2<? extends C1856n1> navGraphNavigator) {
        super(navGraphNavigator);
        s.i(navGraphNavigator, "navGraphNavigator");
        this.impl = new c0(this);
    }

    private final void Z(int i11) {
        this.impl.z(i11);
    }

    public final void I(C1840j1 node) {
        s.i(node, "node");
        this.impl.b(node);
    }

    public final void J(Collection<? extends C1840j1> nodes) {
        s.i(nodes, "nodes");
        this.impl.c(nodes);
    }

    public final C1840j1 K(int resId) {
        return this.impl.d(resId);
    }

    public final C1840j1 L(String route) {
        return this.impl.e(route);
    }

    public final C1840j1 M(String route, boolean searchParents) {
        s.i(route, "route");
        return this.impl.f(route, searchParents);
    }

    public final C1840j1 N(int resId, C1840j1 lastVisited, boolean searchChildren, C1840j1 matchingDest) {
        return this.impl.g(resId, lastVisited, searchChildren, matchingDest);
    }

    public final m1<C1840j1> O() {
        return this.impl.j();
    }

    public final String P() {
        return this.impl.k();
    }

    public final int Q() {
        return this.impl.n();
    }

    public final String R() {
        return this.impl.getStartDestinationRoute();
    }

    public final C1840j1.b T(C1832h1 navDeepLinkRequest, boolean searchChildren, boolean searchParent, C1840j1 lastVisited) {
        s.i(navDeepLinkRequest, "navDeepLinkRequest");
        s.i(lastVisited, "lastVisited");
        return this.impl.r(super.v(navDeepLinkRequest), navDeepLinkRequest, searchChildren, searchParent, lastVisited);
    }

    public final C1840j1.b U(String route, boolean searchChildren, boolean searchParent, C1840j1 lastVisited) {
        s.i(route, "route");
        s.i(lastVisited, "lastVisited");
        return this.impl.s(route, searchChildren, searchParent, lastVisited);
    }

    public final void V(int startDestId) {
        this.impl.v(startDestId);
    }

    public final /* synthetic */ void W(Object startDestRoute) {
        s.i(startDestRoute, "startDestRoute");
        this.impl.w(startDestRoute);
    }

    public final void X(String startDestRoute) {
        s.i(startDestRoute, "startDestRoute");
        this.impl.x(startDestRoute);
    }

    public final <T> void Y(b<T> serializer, l<? super C1840j1, String> parseRoute) {
        s.i(serializer, "serializer");
        s.i(parseRoute, "parseRoute");
        this.impl.y(serializer, parseRoute);
    }

    @Override // kotlin.C1840j1
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && (other instanceof C1856n1) && super.equals(other)) {
            C1856n1 c1856n1 = (C1856n1) other;
            if (O().q() == c1856n1.O().q() && Q() == c1856n1.Q()) {
                for (C1840j1 c1840j1 : k.g(o1.b(O()))) {
                    if (!s.e(c1840j1, c1856n1.O().e(c1840j1.n()))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.C1840j1
    public int hashCode() {
        int iQ = Q();
        m1<C1840j1> m1VarO = O();
        int iQ2 = m1VarO.q();
        for (int i11 = 0; i11 < iQ2; i11++) {
            iQ = (((iQ * 31) + m1VarO.m(i11)) * 31) + m1VarO.r(i11).hashCode();
        }
        return iQ;
    }

    @Override // java.lang.Iterable
    public final Iterator<C1840j1> iterator() {
        return this.impl.p();
    }

    @Override // kotlin.C1840j1
    public String m() {
        return this.impl.i(super.m());
    }

    @Override // kotlin.C1840j1
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        C1840j1 c1840j1L = L(R());
        if (c1840j1L == null) {
            c1840j1L = K(Q());
        }
        sb2.append(" startDestination=");
        if (c1840j1L != null) {
            sb2.append("{");
            sb2.append(c1840j1L.toString());
            sb2.append("}");
        } else if (R() != null) {
            sb2.append(R());
        } else if (this.impl.getStartDestIdName() != null) {
            sb2.append(this.impl.getStartDestIdName());
        } else {
            sb2.append("0x" + Integer.toHexString(this.impl.getStartDestId()));
        }
        String string = sb2.toString();
        s.h(string, "toString(...)");
        return string;
    }

    @Override // kotlin.C1840j1
    public C1840j1.b v(C1832h1 navDeepLinkRequest) {
        s.i(navDeepLinkRequest, "navDeepLinkRequest");
        return this.impl.q(super.v(navDeepLinkRequest), navDeepLinkRequest);
    }

    @Override // kotlin.C1840j1
    public void x(Context context, AttributeSet attrs) {
        s.i(context, "context");
        s.i(attrs, "attrs");
        super.x(context, attrs);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, f9.a.f28333v);
        s.h(typedArrayObtainAttributes, "obtainAttributes(...)");
        Z(typedArrayObtainAttributes.getResourceId(f9.a.f28334w, 0));
        this.impl.t(C1840j1.INSTANCE.d(new j9.h(context), this.impl.getStartDestId()));
        j0 j0Var = j0.f45804a;
        typedArrayObtainAttributes.recycle();
    }
}
