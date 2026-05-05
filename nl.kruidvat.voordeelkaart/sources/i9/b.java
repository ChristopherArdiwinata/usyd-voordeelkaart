package i9;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.l0;
import androidx.view.InterfaceC1415v;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC1837i2;
import kotlin.AbstractC1845k2;
import kotlin.C1815d0;
import kotlin.C1840j1;
import kotlin.C1886v1;
import kotlin.InterfaceC1846l;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u0;

/* JADX INFO: compiled from: DialogFragmentNavigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@AbstractC1837i2.b("dialog")
@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0006*\u00013\b\u0007\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002:;B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\"\u001a\u00020\u000f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010\u0014J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00105\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00104R \u00109\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u0015068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006<"}, d2 = {"Li9/b;", "Le9/i2;", "Li9/b$b;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V", "", "popUpToIndex", "Le9/d0;", "popUpTo", "", "savedState", "Ll30/j0;", "w", "(ILe9/d0;Z)V", "entry", "u", "(Le9/d0;)V", "Landroidx/fragment/app/o;", "t", "(Le9/d0;)Landroidx/fragment/app/o;", "n", "(Le9/d0;Z)V", "s", "()Li9/b$b;", "", "entries", "Le9/v1;", "navOptions", "Le9/i2$a;", "navigatorExtras", "g", "(Ljava/util/List;Le9/v1;Le9/i2$a;)V", "backStackEntry", "j", "Le9/k2;", "state", "i", "(Le9/k2;)V", "d", "Landroid/content/Context;", "e", "Landroidx/fragment/app/FragmentManager;", "", "", "f", "Ljava/util/Set;", "restoredTagsAwaitingAttach", "i9/b$c", "Li9/b$c;", "observer", "", "h", "Ljava/util/Map;", "transitioningFragments", "b", "a", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends AbstractC1837i2<C0527b> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f37172i = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final FragmentManager fragmentManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Set<String> restoredTagsAwaitingAttach;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final c observer;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Map<String, androidx.fragment.app.o> transitioningFragments;

    /* JADX INFO: compiled from: DialogFragmentNavigator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Li9/b$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: i9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DialogFragmentNavigator.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Li9/b$b;", "Le9/j1;", "Le9/l;", "Le9/i2;", "fragmentNavigator", "<init>", "(Le9/i2;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Ll30/j0;", "x", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "className", "J", "(Ljava/lang/String;)Li9/b$b;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "h", "Ljava/lang/String;", "_className", "I", "()Ljava/lang/String;", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static class C0527b extends C1840j1 implements InterfaceC1846l {

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private String _className;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0527b(AbstractC1837i2<? extends C0527b> fragmentNavigator) {
            super(fragmentNavigator);
            s.i(fragmentNavigator, "fragmentNavigator");
        }

        public final String I() {
            String str = this._className;
            if (str == null) {
                throw new IllegalStateException("DialogFragment class was not set");
            }
            s.g(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        public final C0527b J(String className) {
            s.i(className, "className");
            this._className = className;
            return this;
        }

        @Override // kotlin.C1840j1
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return other != null && (other instanceof C0527b) && super.equals(other) && s.e(this._className, ((C0527b) other)._className);
        }

        @Override // kotlin.C1840j1
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this._className;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // kotlin.C1840j1
        public void x(Context context, AttributeSet attrs) {
            s.i(context, "context");
            s.i(attrs, "attrs");
            super.x(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, p.f37199a);
            s.h(typedArrayObtainAttributes, "obtainAttributes(...)");
            String string = typedArrayObtainAttributes.getString(p.f37200b);
            if (string != null) {
                J(string);
            }
            typedArrayObtainAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: DialogFragmentNavigator.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"i9/b$c", "Landroidx/lifecycle/v;", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$a;", "event", "Ll30/j0;", "g", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$a;)V", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements InterfaceC1415v {

        /* JADX INFO: compiled from: DialogFragmentNavigator.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f37180a;

            static {
                int[] iArr = new int[Lifecycle.a.values().length];
                try {
                    iArr[Lifecycle.a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Lifecycle.a.ON_RESUME.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Lifecycle.a.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Lifecycle.a.ON_DESTROY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f37180a = iArr;
            }
        }

        c() {
        }

        @Override // androidx.view.InterfaceC1415v
        public void g(LifecycleOwner source, Lifecycle.a event) {
            int iNextIndex;
            s.i(source, "source");
            s.i(event, "event");
            int i11 = a.f37180a[event.ordinal()];
            if (i11 == 1) {
                androidx.fragment.app.o oVar = (androidx.fragment.app.o) source;
                List<C1815d0> value = b.this.d().c().getValue();
                if (!(value instanceof Collection) || !value.isEmpty()) {
                    Iterator<T> it = value.iterator();
                    while (it.hasNext()) {
                        if (s.e(((C1815d0) it.next()).getId(), oVar.getTag())) {
                            return;
                        }
                    }
                }
                oVar.dismiss();
                return;
            }
            Object obj = null;
            if (i11 == 2) {
                androidx.fragment.app.o oVar2 = (androidx.fragment.app.o) source;
                for (Object obj2 : b.this.d().d().getValue()) {
                    if (s.e(((C1815d0) obj2).getId(), oVar2.getTag())) {
                        obj = obj2;
                    }
                }
                C1815d0 c1815d0 = (C1815d0) obj;
                if (c1815d0 != null) {
                    b.this.d().f(c1815d0);
                    return;
                }
                return;
            }
            if (i11 != 3) {
                if (i11 != 4) {
                    return;
                }
                androidx.fragment.app.o oVar3 = (androidx.fragment.app.o) source;
                for (Object obj3 : b.this.d().d().getValue()) {
                    if (s.e(((C1815d0) obj3).getId(), oVar3.getTag())) {
                        obj = obj3;
                    }
                }
                C1815d0 c1815d02 = (C1815d0) obj;
                if (c1815d02 != null) {
                    b.this.d().f(c1815d02);
                }
                oVar3.getLifecycle().d(this);
                return;
            }
            androidx.fragment.app.o oVar4 = (androidx.fragment.app.o) source;
            if (oVar4.requireDialog().isShowing()) {
                return;
            }
            List<C1815d0> value2 = b.this.d().c().getValue();
            ListIterator<C1815d0> listIterator = value2.listIterator(value2.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (s.e(listIterator.previous().getId(), oVar4.getTag())) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                } else {
                    iNextIndex = -1;
                    break;
                }
            }
            C1815d0 c1815d03 = (C1815d0) u.v0(value2, iNextIndex);
            if (!s.e(u.G0(value2), c1815d03)) {
                Log.i("DialogFragmentNavigator", "Dialog " + oVar4 + " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog");
            }
            if (c1815d03 != null) {
                b.this.w(iNextIndex, c1815d03, false);
            }
        }
    }

    public b(Context context, FragmentManager fragmentManager) {
        s.i(context, "context");
        s.i(fragmentManager, "fragmentManager");
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.restoredTagsAwaitingAttach = new LinkedHashSet();
        this.observer = new c();
        this.transitioningFragments = new LinkedHashMap();
    }

    private final androidx.fragment.app.o t(C1815d0 entry) {
        C1840j1 destination = entry.getDestination();
        s.g(destination, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination");
        C0527b c0527b = (C0527b) destination;
        String strI = c0527b.I();
        if (strI.charAt(0) == '.') {
            strI = this.context.getPackageName() + strI;
        }
        Fragment fragmentA = this.fragmentManager.w0().a(this.context.getClassLoader(), strI);
        s.h(fragmentA, "instantiate(...)");
        if (androidx.fragment.app.o.class.isAssignableFrom(fragmentA.getClass())) {
            androidx.fragment.app.o oVar = (androidx.fragment.app.o) fragmentA;
            oVar.setArguments(entry.b());
            oVar.getLifecycle().a(this.observer);
            this.transitioningFragments.put(entry.getId(), oVar);
            return oVar;
        }
        throw new IllegalArgumentException(("Dialog destination " + c0527b.I() + " is not an instance of DialogFragment").toString());
    }

    private final void u(C1815d0 entry) {
        t(entry).show(this.fragmentManager, entry.getId());
        C1815d0 c1815d0 = (C1815d0) u.G0(d().c().getValue());
        boolean zH0 = u.h0(d().d().getValue(), c1815d0);
        d().m(entry);
        if (c1815d0 == null || zH0) {
            return;
        }
        d().f(c1815d0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(b bVar, FragmentManager fragmentManager, Fragment childFragment) {
        s.i(fragmentManager, "<unused var>");
        s.i(childFragment, "childFragment");
        Set<String> set = bVar.restoredTagsAwaitingAttach;
        if (u0.a(set).remove(childFragment.getTag())) {
            childFragment.getLifecycle().a(bVar.observer);
        }
        Map<String, androidx.fragment.app.o> map = bVar.transitioningFragments;
        u0.d(map).remove(childFragment.getTag());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(int popUpToIndex, C1815d0 popUpTo, boolean savedState) {
        C1815d0 c1815d0 = (C1815d0) u.v0(d().c().getValue(), popUpToIndex - 1);
        boolean zH0 = u.h0(d().d().getValue(), c1815d0);
        d().j(popUpTo, savedState);
        if (c1815d0 == null || zH0) {
            return;
        }
        d().f(c1815d0);
    }

    @Override // kotlin.AbstractC1837i2
    public void g(List<C1815d0> entries, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras) {
        s.i(entries, "entries");
        if (this.fragmentManager.T0()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator<C1815d0> it = entries.iterator();
        while (it.hasNext()) {
            u(it.next());
        }
    }

    @Override // kotlin.AbstractC1837i2
    public void i(AbstractC1845k2 state) {
        Lifecycle lifecycle;
        s.i(state, "state");
        super.i(state);
        for (C1815d0 c1815d0 : state.c().getValue()) {
            androidx.fragment.app.o oVar = (androidx.fragment.app.o) this.fragmentManager.findFragmentByTag(c1815d0.getId());
            if (oVar == null || (lifecycle = oVar.getLifecycle()) == null) {
                this.restoredTagsAwaitingAttach.add(c1815d0.getId());
            } else {
                lifecycle.a(this.observer);
            }
        }
        this.fragmentManager.k(new l0() { // from class: i9.a
            @Override // androidx.fragment.app.l0
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                b.v(this.f37171a, fragmentManager, fragment);
            }
        });
    }

    @Override // kotlin.AbstractC1837i2
    public void j(C1815d0 backStackEntry) {
        s.i(backStackEntry, "backStackEntry");
        if (this.fragmentManager.T0()) {
            Log.i("DialogFragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        androidx.fragment.app.o oVar = this.transitioningFragments.get(backStackEntry.getId());
        if (oVar == null) {
            Fragment fragmentFindFragmentByTag = this.fragmentManager.findFragmentByTag(backStackEntry.getId());
            oVar = fragmentFindFragmentByTag instanceof androidx.fragment.app.o ? (androidx.fragment.app.o) fragmentFindFragmentByTag : null;
        }
        if (oVar != null) {
            oVar.getLifecycle().d(this.observer);
            oVar.dismiss();
        }
        t(backStackEntry).show(this.fragmentManager, backStackEntry.getId());
        d().h(backStackEntry);
    }

    @Override // kotlin.AbstractC1837i2
    public void n(C1815d0 popUpTo, boolean savedState) {
        s.i(popUpTo, "popUpTo");
        if (this.fragmentManager.T0()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List<C1815d0> value = d().c().getValue();
        int iIndexOf = value.indexOf(popUpTo);
        Iterator it = u.R0(value.subList(iIndexOf, value.size())).iterator();
        while (it.hasNext()) {
            Fragment fragmentFindFragmentByTag = this.fragmentManager.findFragmentByTag(((C1815d0) it.next()).getId());
            if (fragmentFindFragmentByTag != null) {
                ((androidx.fragment.app.o) fragmentFindFragmentByTag).dismiss();
            }
        }
        w(iIndexOf, popUpTo, savedState);
    }

    @Override // kotlin.AbstractC1837i2
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C0527b c() {
        return new C0527b(this);
    }
}
