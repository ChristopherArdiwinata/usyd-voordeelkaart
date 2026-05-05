package g9;

import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC1837i2;
import kotlin.AbstractC2194c0;
import kotlin.AbstractC2200e0;
import kotlin.C1815d0;
import kotlin.C1840j1;
import kotlin.C1886v1;
import kotlin.C3886n5;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2211i;
import kotlin.InterfaceC2216j1;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: ComposeNavigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@AbstractC1837i2.b("composable")
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001a\u00020\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0018R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006'"}, d2 = {"Lg9/e;", "Le9/i2;", "Lg9/e$b;", "<init>", "()V", "", "Le9/d0;", "entries", "Le9/v1;", "navOptions", "Le9/i2$a;", "navigatorExtras", "Ll30/j0;", "g", "(Ljava/util/List;Le9/v1;Le9/i2$a;)V", "p", "()Lg9/e$b;", "popUpTo", "", "savedState", "n", "(Le9/d0;Z)V", "entry", "t", "(Le9/d0;)V", "s", "Lz3/i2;", "d", "Lz3/i2;", "r", "()Lz3/i2;", "isPop", "Li70/p0;", "q", "()Li70/p0;", "backStack", "e", "b", "a", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e extends AbstractC1837i2<b> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f31536f = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<Boolean> isPop;

    /* JADX INFO: compiled from: ComposeNavigator.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nR,\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR8\u0010\u0018\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R8\u0010\u001d\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015\"\u0004\b\u001c\u0010\u0017R8\u0010!\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R8\u0010%\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010\u0017R8\u0010*\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0010\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0013\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017¨\u0006+"}, d2 = {"Lg9/e$b;", "Le9/j1;", "Lg9/e;", "navigator", "Lkotlin/Function2;", "Lh2/g;", "Le9/d0;", "Ll30/j0;", "content", "<init>", "(Lg9/e;Lz30/r;)V", "h", "Lz30/r;", "I", "()Lz30/r;", "Lkotlin/Function1;", "Lh2/i;", "Lh2/c0;", "i", "Lz30/l;", "J", "()Lz30/l;", "O", "(Lz30/l;)V", "enterTransition", "Lh2/e0;", "j", "K", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "exitTransition", "k", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Q", "popEnterTransition", "l", "M", "R", "popExitTransition", "Lh2/j1;", "m", "N", "T", "sizeTransform", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends C1840j1 {

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final z30.r<InterfaceC2205g, C1815d0, InterfaceC3901q, Integer, l30.j0> content;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> enterTransition;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> exitTransition;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> popEnterTransition;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> popExitTransition;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private z30.l<InterfaceC2211i<C1815d0>, InterfaceC2216j1> sizeTransform;

        /* JADX WARN: Multi-variable type inference failed */
        public b(e eVar, z30.r<? super InterfaceC2205g, C1815d0, ? super InterfaceC3901q, ? super Integer, l30.j0> rVar) {
            super(eVar);
            this.content = rVar;
        }

        public final z30.r<InterfaceC2205g, C1815d0, InterfaceC3901q, Integer, l30.j0> I() {
            return this.content;
        }

        public final z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> J() {
            return this.enterTransition;
        }

        public final z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> K() {
            return this.exitTransition;
        }

        public final z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> L() {
            return this.popEnterTransition;
        }

        public final z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> M() {
            return this.popExitTransition;
        }

        public final z30.l<InterfaceC2211i<C1815d0>, InterfaceC2216j1> N() {
            return this.sizeTransform;
        }

        public final void O(z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> lVar) {
            this.enterTransition = lVar;
        }

        public final void P(z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> lVar) {
            this.exitTransition = lVar;
        }

        public final void Q(z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> lVar) {
            this.popEnterTransition = lVar;
        }

        public final void R(z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> lVar) {
            this.popExitTransition = lVar;
        }

        public final void T(z30.l<InterfaceC2211i<C1815d0>, InterfaceC2216j1> lVar) {
            this.sizeTransform = lVar;
        }
    }

    public e() {
        super("composable");
        this.isPop = C3886n5.e(Boolean.FALSE, null, 2, null);
    }

    @Override // kotlin.AbstractC1837i2
    public void g(List<C1815d0> entries, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras) {
        Iterator<T> it = entries.iterator();
        while (it.hasNext()) {
            d().m((C1815d0) it.next());
        }
        this.isPop.setValue(Boolean.FALSE);
    }

    @Override // kotlin.AbstractC1837i2
    public void n(C1815d0 popUpTo, boolean savedState) {
        d().j(popUpTo, savedState);
        this.isPop.setValue(Boolean.TRUE);
    }

    @Override // kotlin.AbstractC1837i2
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public b c() {
        return new b(this, g9.b.f31510a.a());
    }

    public final i70.p0<List<C1815d0>> q() {
        return d().c();
    }

    public final InterfaceC3848i2<Boolean> r() {
        return this.isPop;
    }

    public final void s(C1815d0 entry) {
        d().f(entry);
    }

    public final void t(C1815d0 entry) {
        d().k(entry);
    }
}
