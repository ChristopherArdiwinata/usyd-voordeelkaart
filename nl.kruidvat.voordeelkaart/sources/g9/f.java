package g9;

import com.adyen.threeds2.R;
import g9.e;
import java.util.Map;
import kotlin.AbstractC1895y1;
import kotlin.AbstractC2194c0;
import kotlin.AbstractC2200e0;
import kotlin.C1815d0;
import kotlin.C1844k1;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2211i;
import kotlin.InterfaceC2216j1;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: ComposeNavigatorDestinationBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rBO\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u000e\u0012\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u000f\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR8\u0010%\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R8\u0010)\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001d\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"\"\u0004\b\u0017\u0010$R8\u0010,\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\"\"\u0004\b\u001a\u0010$R8\u0010/\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001d\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\"\"\u0004\b\u001f\u0010$R8\u00103\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001d\u0012\u0006\u0012\u0004\u0018\u000100\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010 \u001a\u0004\b2\u0010\"\"\u0004\b'\u0010$¨\u00064"}, d2 = {"Lg9/f;", "Le9/k1;", "Lg9/e$b;", "Lg9/e;", "navigator", "", "route", "Lkotlin/Function2;", "Lh2/g;", "Le9/d0;", "Ll30/j0;", "content", "<init>", "(Lg9/e;Ljava/lang/String;Lz30/r;)V", "Lg40/d;", "", "Lg40/p;", "Le9/y1;", "typeMap", "(Lg9/e;Lg40/d;Ljava/util/Map;Lz30/r;)V", "g", "()Lg9/e$b;", "f", "i", "Lg9/e;", "composeNavigator", "j", "Lz30/r;", "Lkotlin/Function1;", "Lh2/i;", "Lh2/c0;", "k", "Lz30/l;", "getEnterTransition", "()Lz30/l;", "h", "(Lz30/l;)V", "enterTransition", "Lh2/e0;", "l", "getExitTransition", "exitTransition", "m", "getPopEnterTransition", "popEnterTransition", "n", "getPopExitTransition", "popExitTransition", "Lh2/j1;", "o", "getSizeTransform", "sizeTransform", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f extends C1844k1<e.b> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final e composeNavigator;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final z30.r<InterfaceC2205g, C1815d0, InterfaceC3901q, Integer, l30.j0> content;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> enterTransition;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> exitTransition;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> popEnterTransition;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> popExitTransition;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private z30.l<InterfaceC2211i<C1815d0>, InterfaceC2216j1> sizeTransform;

    /* JADX WARN: Multi-variable type inference failed */
    public f(e eVar, String str, z30.r<? super InterfaceC2205g, ? super C1815d0, ? super InterfaceC3901q, ? super Integer, l30.j0> rVar) {
        super(eVar, str);
        this.composeNavigator = eVar;
        this.content = rVar;
    }

    @Override // kotlin.C1844k1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e.b b() {
        e.b bVar = (e.b) super.b();
        bVar.O(this.enterTransition);
        bVar.P(this.exitTransition);
        bVar.Q(this.popEnterTransition);
        bVar.R(this.popExitTransition);
        bVar.T(this.sizeTransform);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.C1844k1
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public e.b e() {
        return new e.b(this.composeNavigator, this.content);
    }

    public final void h(z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> lVar) {
        this.enterTransition = lVar;
    }

    public final void i(z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> lVar) {
        this.exitTransition = lVar;
    }

    public final void j(z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> lVar) {
        this.popEnterTransition = lVar;
    }

    public final void k(z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> lVar) {
        this.popExitTransition = lVar;
    }

    public final void l(z30.l<InterfaceC2211i<C1815d0>, InterfaceC2216j1> lVar) {
        this.sizeTransform = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(e eVar, g40.d<?> dVar, Map<g40.p, AbstractC1895y1<?>> map, z30.r<? super InterfaceC2205g, ? super C1815d0, ? super InterfaceC3901q, ? super Integer, l30.j0> rVar) {
        super(eVar, dVar, map);
        this.composeNavigator = eVar;
        this.content = rVar;
    }
}
