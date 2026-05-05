package kotlin;

import com.adyen.threeds2.R;
import g40.d;
import g40.p;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import m20.a;
import s70.q;
import z30.l;

/* JADX INFO: renamed from: e9.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavGraphBuilder.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0004\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tB?\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\n\u0012\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\f¢\u0006\u0004\b\b\u0010\u0010J%\u0010\u0015\u001a\u00020\u0014\"\b\b\u0000\u0010\u0012*\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Le9/p1;", "Le9/k1;", "Le9/n1;", "Le9/j2;", "provider", "", "startDestination", "route", "<init>", "(Le9/j2;Ljava/lang/String;Ljava/lang/String;)V", "", "Lg40/d;", "", "Lg40/p;", "Le9/y1;", "typeMap", "(Le9/j2;Ljava/lang/Object;Lg40/d;Ljava/util/Map;)V", "Le9/j1;", a.f49006c, "navDestination", "Ll30/j0;", "i", "(Le9/k1;)V", "g", "()Le9/n1;", "Le9/j2;", "j", "()Le9/j2;", "", "I", "startDestinationId", "k", "Ljava/lang/String;", "startDestinationRoute", "l", "Lg40/d;", "startDestinationClass", "m", "Ljava/lang/Object;", "startDestinationObject", "", "n", "Ljava/util/List;", "destinations", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class C1864p1 extends C1844k1<C1856n1> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final C1841j2 provider;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int startDestinationId;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String startDestinationRoute;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private d<?> startDestinationClass;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private Object startDestinationObject;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final List<C1840j1> destinations;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1864p1(C1841j2 provider, String startDestination, String str) {
        super(provider.d(C1872r1.class), str);
        s.i(provider, "provider");
        s.i(startDestination, "startDestination");
        this.destinations = new ArrayList();
        this.provider = provider;
        this.startDestinationRoute = startDestination;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h(C1840j1 it) {
        s.i(it, "it");
        String strR = it.r();
        s.f(strR);
        return strR;
    }

    @Override // kotlin.C1844k1
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C1856n1 b() {
        C1856n1 c1856n1 = (C1856n1) super.b();
        c1856n1.J(this.destinations);
        int i11 = this.startDestinationId;
        if (i11 == 0 && this.startDestinationRoute == null && this.startDestinationClass == null && this.startDestinationObject == null) {
            if (getRoute() != null) {
                throw new IllegalStateException("You must set a start destination route");
            }
            throw new IllegalStateException("You must set a start destination id");
        }
        String str = this.startDestinationRoute;
        if (str != null) {
            s.f(str);
            c1856n1.X(str);
            return c1856n1;
        }
        d<?> dVar = this.startDestinationClass;
        if (dVar != null) {
            s.f(dVar);
            c1856n1.Y(q.b(dVar), new l() { // from class: e9.o1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C1864p1.h((C1840j1) obj);
                }
            });
            return c1856n1;
        }
        Object obj = this.startDestinationObject;
        if (obj == null) {
            c1856n1.V(i11);
            return c1856n1;
        }
        s.f(obj);
        c1856n1.W(obj);
        return c1856n1;
    }

    public final <D extends C1840j1> void i(C1844k1<? extends D> navDestination) {
        s.i(navDestination, "navDestination");
        this.destinations.add(navDestination.b());
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final C1841j2 getProvider() {
        return this.provider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1864p1(C1841j2 provider, Object startDestination, d<?> dVar, Map<p, AbstractC1895y1<?>> typeMap) {
        super(provider.d(C1872r1.class), dVar, typeMap);
        s.i(provider, "provider");
        s.i(startDestination, "startDestination");
        s.i(typeMap, "typeMap");
        this.destinations = new ArrayList();
        this.provider = provider;
        this.startDestinationObject = startDestination;
    }
}
