package kotlin;

import android.os.Bundle;
import com.adyen.threeds2.R;
import i70.b0;
import i70.i;
import i70.p0;
import i70.r0;
import j9.d0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: renamed from: e9.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavigatorState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ'\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0018\u0010\bJ\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\bJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u001b\u0010\bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\"R \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040$0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\"R*\u0010.\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R#\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040!0/8\u0006¢\u0006\f\n\u0004\b*\u00100\u001a\u0004\b%\u00101R#\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040$0/8\u0006¢\u0006\f\n\u0004\b\u001a\u00100\u001a\u0004\b(\u00101¨\u00064"}, d2 = {"Le9/k2;", "", "<init>", "()V", "Le9/d0;", "backStackEntry", "Ll30/j0;", "l", "(Le9/d0;)V", "m", "Le9/j1;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "b", "(Le9/j1;Landroid/os/Bundle;)Le9/d0;", "popUpTo", "", "saveState", "i", "(Le9/d0;Z)V", "j", "g", "h", "entry", "f", "k", "Lj9/d0;", "a", "Lj9/d0;", "backStackLock", "Li70/b0;", "", "Li70/b0;", "_backStack", "", "c", "_transitionsInProgress", "value", "d", "Z", "e", "()Z", "n", "(Z)V", "isNavigating", "Li70/p0;", "Li70/p0;", "()Li70/p0;", "backStack", "transitionsInProgress", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC1845k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d0 backStackLock = new d0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b0<List<C1815d0>> _backStack;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final b0<Set<C1815d0>> _transitionsInProgress;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isNavigating;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p0<List<C1815d0>> backStack;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p0<Set<C1815d0>> transitionsInProgress;

    public AbstractC1845k2() {
        b0<List<C1815d0>> b0VarA = r0.a(u.n());
        this._backStack = b0VarA;
        b0<Set<C1815d0>> b0VarA2 = r0.a(a1.d());
        this._transitionsInProgress = b0VarA2;
        this.backStack = i.b(b0VarA);
        this.transitionsInProgress = i.b(b0VarA2);
    }

    public abstract C1815d0 b(C1840j1 destination, Bundle arguments);

    public final p0<List<C1815d0>> c() {
        return this.backStack;
    }

    public final p0<Set<C1815d0>> d() {
        return this.transitionsInProgress;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsNavigating() {
        return this.isNavigating;
    }

    public void f(C1815d0 entry) {
        s.i(entry, "entry");
        b0<Set<C1815d0>> b0Var = this._transitionsInProgress;
        b0Var.setValue(a1.k(b0Var.getValue(), entry));
    }

    public void g(C1815d0 backStackEntry) {
        int iNextIndex;
        s.i(backStackEntry, "backStackEntry");
        synchronized (this.backStackLock) {
            try {
                List listN1 = u.n1(c().getValue());
                ListIterator listIterator = listN1.listIterator(listN1.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    } else if (s.e(((C1815d0) listIterator.previous()).getId(), backStackEntry.getId())) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                listN1.set(iNextIndex, backStackEntry);
                this._backStack.setValue(listN1);
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void h(C1815d0 backStackEntry) {
        s.i(backStackEntry, "backStackEntry");
        List<C1815d0> value = this.backStack.getValue();
        ListIterator<C1815d0> listIterator = value.listIterator(value.size());
        while (listIterator.hasPrevious()) {
            C1815d0 c1815d0Previous = listIterator.previous();
            if (s.e(c1815d0Previous.getId(), backStackEntry.getId())) {
                b0<Set<C1815d0>> b0Var = this._transitionsInProgress;
                b0Var.setValue(a1.m(a1.m(b0Var.getValue(), c1815d0Previous), backStackEntry));
                g(backStackEntry);
                return;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    public void i(C1815d0 popUpTo, boolean saveState) {
        s.i(popUpTo, "popUpTo");
        synchronized (this.backStackLock) {
            try {
                b0 b0Var = this._backStack;
                Iterable iterable = (Iterable) this._backStack.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (s.e((C1815d0) obj, popUpTo)) {
                        break;
                    } else {
                        arrayList.add(obj);
                    }
                }
                b0Var.setValue(arrayList);
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void j(C1815d0 popUpTo, boolean saveState) {
        C1815d0 c1815d0Previous;
        s.i(popUpTo, "popUpTo");
        Set<C1815d0> value = this._transitionsInProgress.getValue();
        if (!(value instanceof Collection) || !value.isEmpty()) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((C1815d0) it.next()) == popUpTo) {
                    List<C1815d0> value2 = this.backStack.getValue();
                    if ((value2 instanceof Collection) && value2.isEmpty()) {
                        return;
                    }
                    Iterator<T> it2 = value2.iterator();
                    while (it2.hasNext()) {
                        if (((C1815d0) it2.next()) == popUpTo) {
                        }
                    }
                    return;
                }
            }
        }
        b0<Set<C1815d0>> b0Var = this._transitionsInProgress;
        b0Var.setValue(a1.m(b0Var.getValue(), popUpTo));
        List<C1815d0> value3 = this.backStack.getValue();
        ListIterator<C1815d0> listIterator = value3.listIterator(value3.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                c1815d0Previous = null;
                break;
            }
            c1815d0Previous = listIterator.previous();
            C1815d0 c1815d0 = c1815d0Previous;
            if (!s.e(c1815d0, popUpTo) && this.backStack.getValue().lastIndexOf(c1815d0) < this.backStack.getValue().lastIndexOf(popUpTo)) {
                break;
            }
        }
        C1815d0 c1815d02 = c1815d0Previous;
        if (c1815d02 != null) {
            b0<Set<C1815d0>> b0Var2 = this._transitionsInProgress;
            b0Var2.setValue(a1.m(b0Var2.getValue(), c1815d02));
        }
        i(popUpTo, saveState);
    }

    public void k(C1815d0 entry) {
        s.i(entry, "entry");
        b0<Set<C1815d0>> b0Var = this._transitionsInProgress;
        b0Var.setValue(a1.m(b0Var.getValue(), entry));
    }

    public void l(C1815d0 backStackEntry) {
        s.i(backStackEntry, "backStackEntry");
        synchronized (this.backStackLock) {
            this._backStack.setValue(u.Q0((Collection) this._backStack.getValue(), backStackEntry));
            j0 j0Var = j0.f45804a;
        }
    }

    public void m(C1815d0 backStackEntry) {
        s.i(backStackEntry, "backStackEntry");
        Set<C1815d0> value = this._transitionsInProgress.getValue();
        if (!(value instanceof Collection) || !value.isEmpty()) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((C1815d0) it.next()) == backStackEntry) {
                    List<C1815d0> value2 = this.backStack.getValue();
                    if (!(value2 instanceof Collection) || !value2.isEmpty()) {
                        Iterator<T> it2 = value2.iterator();
                        while (it2.hasNext()) {
                            if (((C1815d0) it2.next()) == backStackEntry) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        C1815d0 c1815d0 = (C1815d0) u.G0(this.backStack.getValue());
        if (c1815d0 != null) {
            b0<Set<C1815d0>> b0Var = this._transitionsInProgress;
            b0Var.setValue(a1.m(b0Var.getValue(), c1815d0));
        }
        b0<Set<C1815d0>> b0Var2 = this._transitionsInProgress;
        b0Var2.setValue(a1.m(b0Var2.getValue(), backStackEntry));
        l(backStackEntry);
    }

    public final void n(boolean z11) {
        this.isNavigating = z11;
    }
}
