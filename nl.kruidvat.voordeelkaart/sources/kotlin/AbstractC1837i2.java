package kotlin;

import android.os.Bundle;
import com.adyen.threeds2.R;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.C1840j1;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;
import w60.k;
import z30.l;

/* JADX INFO: renamed from: e9.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Navigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0016\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u00020-B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00028\u0000H&¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0017\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ=\u0010 \u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001c\u001a\u00028\u00002\u000e\u0010\u001f\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020#H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001eH\u0016¢\u0006\u0004\b)\u0010*J\u001b\u0010+\u001a\u00020\u000b2\n\u0010$\u001a\u00060\u001dj\u0002`\u001eH\u0016¢\u0006\u0004\b+\u0010,R\u0016\u0010/\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R$\u00106\u001a\u00020#2\u0006\u00103\u001a\u00020#8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u00104\u001a\u0004\b5\u0010(R\u0014\u0010\n\u001a\u00020\t8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Le9/i2;", "Le9/j1;", m20.a.f49006c, "", "<init>", "()V", "", "name", "(Ljava/lang/String;)V", "Le9/k2;", "state", "Ll30/j0;", "i", "(Le9/k2;)V", "c", "()Le9/j1;", "", "Le9/d0;", "entries", "Le9/v1;", "navOptions", "Le9/i2$a;", "navigatorExtras", "g", "(Ljava/util/List;Le9/v1;Le9/i2$a;)V", "backStackEntry", "j", "(Le9/d0;)V", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "f", "(Le9/j1;Landroid/os/Bundle;Le9/v1;Le9/i2$a;)Le9/j1;", "popUpTo", "", "savedState", "n", "(Le9/d0;Z)V", "o", "()Z", "m", "()Landroid/os/Bundle;", "l", "(Landroid/os/Bundle;)V", "a", "Ljava/lang/String;", "_name", "b", "Le9/k2;", "_state", "value", "Z", "e", "isAttached", "d", "()Le9/k2;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC1837i2<D extends C1840j1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String _name;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC1845k2 _state;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isAttached;

    /* JADX INFO: renamed from: e9.i2$a */
    /* JADX INFO: compiled from: Navigator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Le9/i2$a;", "", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface a {
    }

    /* JADX INFO: renamed from: e9.i2$b */
    /* JADX INFO: compiled from: Navigator.kt */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0007"}, d2 = {"Le9/i2$b;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "()Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    @Retention(RetentionPolicy.RUNTIME)
    public @interface b {
        String value();
    }

    public AbstractC1837i2() {
        this._name = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final C1815d0 h(AbstractC1837i2 abstractC1837i2, C1886v1 c1886v1, a aVar, C1815d0 backStackEntry) {
        C1840j1 c1840j1F;
        s.i(backStackEntry, "backStackEntry");
        C1840j1 destination = backStackEntry.getDestination();
        if (destination == null) {
            destination = null;
        }
        if (destination == null || (c1840j1F = abstractC1837i2.f(destination, backStackEntry.b(), c1886v1, aVar)) == null) {
            return null;
        }
        return s.e(c1840j1F, destination) ? backStackEntry : abstractC1837i2.d().b(c1840j1F, c1840j1F.d(backStackEntry.b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(C1889w1 navOptions) {
        s.i(navOptions, "$this$navOptions");
        navOptions.d(true);
        return j0.f45804a;
    }

    public abstract D c();

    protected final AbstractC1845k2 d() {
        AbstractC1845k2 abstractC1845k2 = this._state;
        if (abstractC1845k2 != null) {
            return abstractC1845k2;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsAttached() {
        return this.isAttached;
    }

    public C1840j1 f(D destination, Bundle args, C1886v1 navOptions, a navigatorExtras) {
        s.i(destination, "destination");
        return destination;
    }

    public void g(List<C1815d0> entries, final C1886v1 navOptions, final a navigatorExtras) {
        s.i(entries, "entries");
        Iterator it = k.I(k.R(u.e0(entries), new l() { // from class: e9.g2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return AbstractC1837i2.h(this.f25127a, navOptions, navigatorExtras, (C1815d0) obj);
            }
        })).iterator();
        while (it.hasNext()) {
            d().l((C1815d0) it.next());
        }
    }

    public void i(AbstractC1845k2 state) {
        s.i(state, "state");
        this._state = state;
        this.isAttached = true;
    }

    public void j(C1815d0 backStackEntry) {
        s.i(backStackEntry, "backStackEntry");
        C1840j1 destination = backStackEntry.getDestination();
        if (destination == null) {
            destination = null;
        }
        if (destination == null) {
            return;
        }
        f(destination, null, C1892x1.a(new l() { // from class: e9.h2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return AbstractC1837i2.k((C1889w1) obj);
            }
        }), null);
        d().g(backStackEntry);
    }

    public void l(Bundle savedState) {
        s.i(savedState, "savedState");
    }

    public Bundle m() {
        return null;
    }

    public void n(C1815d0 popUpTo, boolean savedState) {
        s.i(popUpTo, "popUpTo");
        List<C1815d0> value = d().c().getValue();
        if (!value.contains(popUpTo)) {
            throw new IllegalStateException(("popBackStack was called with " + popUpTo + " which does not exist in back stack " + value).toString());
        }
        ListIterator<C1815d0> listIterator = value.listIterator(value.size());
        C1815d0 c1815d0Previous = null;
        while (o()) {
            c1815d0Previous = listIterator.previous();
            if (s.e(c1815d0Previous, popUpTo)) {
                break;
            }
        }
        if (c1815d0Previous != null) {
            d().i(c1815d0Previous, savedState);
        }
    }

    public boolean o() {
        return true;
    }

    public AbstractC1837i2(String name) {
        s.i(name, "name");
        this._name = name;
    }
}
