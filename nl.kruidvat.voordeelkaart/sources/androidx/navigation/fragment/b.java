package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.p0;
import androidx.view.InterfaceC1415v;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.d1;
import androidx.view.l0;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.checkout.components.core.Address;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import i9.p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.o0;
import l30.j0;
import l30.s;
import l30.z;
import w60.k;
import z30.l;

/* JADX INFO: compiled from: FragmentNavigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@AbstractC1837i2.b("fragment")
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 R2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004S=TUB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010#\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\f2\b\b\u0002\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J'\u0010)\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\fH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0002H\u0016¢\u0006\u0004\b/\u00100J1\u00103\u001a\u00020\u00132\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f012\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u000fH\u0016¢\u0006\u0004\b6\u00107J\u0011\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010,\u001a\u000208H\u0016¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010\u001dR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001f0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010CR,\u0010K\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f0F0E8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010MR \u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020L0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010P¨\u0006V"}, d2 = {"Landroidx/navigation/fragment/b;", "Le9/i2;", "Landroidx/navigation/fragment/b$c;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "containerId", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;I)V", "level", "", "N", "(I)Z", "Le9/d0;", "entry", "Landroidx/fragment/app/Fragment;", "fragment", "Ll30/j0;", "F", "(Le9/d0;Landroidx/fragment/app/Fragment;)V", "Le9/v1;", "navOptions", "Le9/i2$a;", "navigatorExtras", "O", "(Le9/d0;Le9/v1;Le9/i2$a;)V", "Landroidx/fragment/app/p0;", "I", "(Le9/d0;Le9/v1;)Landroidx/fragment/app/p0;", "", "id", "isPop", "deduplicate", "z", "(Ljava/lang/String;ZZ)V", "Le9/k2;", "state", "i", "(Le9/k2;)V", "E", "(Landroidx/fragment/app/Fragment;Le9/d0;Le9/k2;)V", "popUpTo", "savedState", "n", "(Le9/d0;Z)V", i.f21753n, "()Landroidx/navigation/fragment/b$c;", "", "entries", "g", "(Ljava/util/List;Le9/v1;Le9/i2$a;)V", "backStackEntry", "j", "(Le9/d0;)V", "Landroid/os/Bundle;", "m", "()Landroid/os/Bundle;", "l", "(Landroid/os/Bundle;)V", "d", "Landroid/content/Context;", "e", "Landroidx/fragment/app/FragmentManager;", "f", "", "Ljava/util/Set;", "savedIds", "", "Ll30/s;", "h", "Ljava/util/List;", "M", "()Ljava/util/List;", "pendingOps", "Landroidx/lifecycle/v;", "Landroidx/lifecycle/v;", "fragmentObserver", "Lkotlin/Function1;", "Lz30/l;", "fragmentViewObserver", "k", "c", "b", "a", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class b extends AbstractC1837i2<c> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final C0104b f7828k = new C0104b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final FragmentManager fragmentManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int containerId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Set<String> savedIds;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final List<s<String, Boolean>> pendingOps;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1415v fragmentObserver;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final l<C1815d0, InterfaceC1415v> fragmentViewObserver;

    /* JADX INFO: compiled from: FragmentNavigator.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R.\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/navigation/fragment/b$a;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Ll30/j0;", "s", "Ljava/lang/ref/WeakReference;", "Lkotlin/Function0;", "b", "Ljava/lang/ref/WeakReference;", "t", "()Ljava/lang/ref/WeakReference;", "u", "(Ljava/lang/ref/WeakReference;)V", "completeTransition", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends d1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public WeakReference<z30.a<j0>> completeTransition;

        @Override // androidx.view.d1
        protected void s() {
            super.s();
            z30.a<j0> aVar = t().get();
            if (aVar != null) {
                aVar.invoke();
            }
        }

        public final WeakReference<z30.a<j0>> t() {
            WeakReference<z30.a<j0>> weakReference = this.completeTransition;
            if (weakReference != null) {
                return weakReference;
            }
            kotlin.jvm.internal.s.y("completeTransition");
            return null;
        }

        public final void u(WeakReference<z30.a<j0>> weakReference) {
            kotlin.jvm.internal.s.i(weakReference, "<set-?>");
            this.completeTransition = weakReference;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.fragment.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FragmentNavigator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/navigation/fragment/b$b;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "KEY_SAVED_IDS", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class C0104b {
        public /* synthetic */ C0104b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0104b() {
        }
    }

    /* JADX INFO: compiled from: FragmentNavigator.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012¨\u0006\u001f"}, d2 = {"Landroidx/navigation/fragment/b$c;", "Le9/j1;", "Le9/i2;", "fragmentNavigator", "<init>", "(Le9/i2;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Ll30/j0;", "x", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "className", "J", "(Ljava/lang/String;)Landroidx/navigation/fragment/b$c;", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "h", "Ljava/lang/String;", "_className", "I", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static class c extends C1840j1 {

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private String _className;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC1837i2<? extends c> fragmentNavigator) {
            super(fragmentNavigator);
            kotlin.jvm.internal.s.i(fragmentNavigator, "fragmentNavigator");
        }

        public final String I() {
            String str = this._className;
            if (str == null) {
                throw new IllegalStateException("Fragment class was not set");
            }
            kotlin.jvm.internal.s.g(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        public final c J(String className) {
            kotlin.jvm.internal.s.i(className, "className");
            this._className = className;
            return this;
        }

        @Override // kotlin.C1840j1
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return other != null && (other instanceof c) && super.equals(other) && kotlin.jvm.internal.s.e(this._className, ((c) other)._className);
        }

        @Override // kotlin.C1840j1
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this._className;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // kotlin.C1840j1
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(super.toString());
            sb2.append(" class=");
            String str = this._className;
            if (str == null) {
                sb2.append(Address.ADDRESS_NULL_PLACEHOLDER);
            } else {
                sb2.append(str);
            }
            String string = sb2.toString();
            kotlin.jvm.internal.s.h(string, "toString(...)");
            return string;
        }

        @Override // kotlin.C1840j1
        public void x(Context context, AttributeSet attrs) {
            kotlin.jvm.internal.s.i(context, "context");
            kotlin.jvm.internal.s.i(attrs, "attrs");
            super.x(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, p.f37201c);
            kotlin.jvm.internal.s.h(typedArrayObtainAttributes, "obtainAttributes(...)");
            String string = typedArrayObtainAttributes.getString(p.f37202d);
            if (string != null) {
                J(string);
            }
            j0 j0Var = j0.f45804a;
            typedArrayObtainAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: FragmentNavigator.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/navigation/fragment/b$d;", "Le9/i2$a;", "", "Landroid/view/View;", "", "a", "()Ljava/util/Map;", "sharedElements", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements AbstractC1837i2.a {
        public final Map<View, String> a() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: FragmentNavigator.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements l0, m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ l f7840a;

        f(l function) {
            kotlin.jvm.internal.s.i(function, "function");
            this.f7840a = function;
        }

        @Override // androidx.view.l0
        public final /* synthetic */ void a(Object obj) {
            this.f7840a.invoke(obj);
        }

        @Override // kotlin.jvm.internal.m
        public final l30.i<?> c() {
            return this.f7840a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof l0) && (obj instanceof m)) {
                return kotlin.jvm.internal.s.e(c(), ((m) obj).c());
            }
            return false;
        }

        public final int hashCode() {
            return c().hashCode();
        }
    }

    public b(Context context, FragmentManager fragmentManager, int i11) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(fragmentManager, "fragmentManager");
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.containerId = i11;
        this.savedIds = new LinkedHashSet();
        this.pendingOps = new ArrayList();
        this.fragmentObserver = new InterfaceC1415v() { // from class: i9.c
            @Override // androidx.view.InterfaceC1415v
            public final void g(LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
                androidx.navigation.fragment.b.J(this.f37181a, lifecycleOwner, aVar);
            }
        };
        this.fragmentViewObserver = new l() { // from class: i9.d
            @Override // z30.l
            public final Object invoke(Object obj) {
                return androidx.navigation.fragment.b.K(this.f37182a, (C1815d0) obj);
            }
        };
    }

    static /* synthetic */ void A(b bVar, String str, boolean z11, boolean z12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPendingOps");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            z12 = true;
        }
        bVar.z(str, z11, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(String str, s it) {
        kotlin.jvm.internal.s.i(it, "it");
        return kotlin.jvm.internal.s.e(it.c(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(C1815d0 c1815d0, AbstractC1845k2 abstractC1845k2, b bVar, Fragment fragment) {
        for (C1815d0 c1815d02 : abstractC1845k2.d().getValue()) {
            if (bVar.N(2)) {
                Log.v("FragmentNavigator", "Marking transition complete for entry " + c1815d02 + " due to fragment " + fragment + " viewmodel being cleared");
            }
            abstractC1845k2.f(c1815d02);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a D(CreationExtras initializer) {
        kotlin.jvm.internal.s.i(initializer, "$this$initializer");
        return new a();
    }

    private final void F(final C1815d0 entry, final Fragment fragment) {
        fragment.getViewLifecycleOwnerLiveData().h(fragment, new f(new l() { // from class: i9.g
            @Override // z30.l
            public final Object invoke(Object obj) {
                return androidx.navigation.fragment.b.G(this.f37187a, fragment, entry, (LifecycleOwner) obj);
            }
        }));
        fragment.getLifecycle().a(this.fragmentObserver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(b bVar, Fragment fragment, C1815d0 c1815d0, LifecycleOwner lifecycleOwner) {
        List<s<String, Boolean>> list = bVar.pendingOps;
        boolean z11 = false;
        if (list == null || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (kotlin.jvm.internal.s.e(((s) it.next()).c(), fragment.getTag())) {
                    z11 = true;
                    break;
                }
            }
        }
        if (lifecycleOwner != null && !z11) {
            Lifecycle lifecycle = fragment.getViewLifecycleOwner().getLifecycle();
            if (lifecycle.getState().b(Lifecycle.State.CREATED)) {
                lifecycle.a(bVar.fragmentViewObserver.invoke(c1815d0));
            }
        }
        return j0.f45804a;
    }

    private final p0 I(C1815d0 entry, C1886v1 navOptions) {
        C1840j1 destination = entry.getDestination();
        kotlin.jvm.internal.s.g(destination, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
        Bundle bundleB = entry.b();
        String strI = ((c) destination).I();
        if (strI.charAt(0) == '.') {
            strI = this.context.getPackageName() + strI;
        }
        Fragment fragmentA = this.fragmentManager.w0().a(this.context.getClassLoader(), strI);
        kotlin.jvm.internal.s.h(fragmentA, "instantiate(...)");
        fragmentA.setArguments(bundleB);
        p0 p0VarQ = this.fragmentManager.q();
        kotlin.jvm.internal.s.h(p0VarQ, "beginTransaction(...)");
        int enterAnim = navOptions != null ? navOptions.getEnterAnim() : -1;
        int exitAnim = navOptions != null ? navOptions.getExitAnim() : -1;
        int popEnterAnim = navOptions != null ? navOptions.getPopEnterAnim() : -1;
        int popExitAnim = navOptions != null ? navOptions.getPopExitAnim() : -1;
        if (enterAnim != -1 || exitAnim != -1 || popEnterAnim != -1 || popExitAnim != -1) {
            if (enterAnim == -1) {
                enterAnim = 0;
            }
            if (exitAnim == -1) {
                exitAnim = 0;
            }
            if (popEnterAnim == -1) {
                popEnterAnim = 0;
            }
            p0VarQ.r(enterAnim, exitAnim, popEnterAnim, popExitAnim != -1 ? popExitAnim : 0);
        }
        p0VarQ.p(this.containerId, fragmentA, entry.getId());
        p0VarQ.s(fragmentA);
        p0VarQ.t(true);
        return p0VarQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(b bVar, LifecycleOwner source, Lifecycle.a event) {
        kotlin.jvm.internal.s.i(source, "source");
        kotlin.jvm.internal.s.i(event, "event");
        if (event == Lifecycle.a.ON_DESTROY) {
            Fragment fragment = (Fragment) source;
            Object obj = null;
            for (Object obj2 : bVar.d().d().getValue()) {
                if (kotlin.jvm.internal.s.e(((C1815d0) obj2).getId(), fragment.getTag())) {
                    obj = obj2;
                }
            }
            C1815d0 c1815d0 = (C1815d0) obj;
            if (c1815d0 != null) {
                if (bVar.N(2)) {
                    Log.v("FragmentNavigator", "Marking transition complete for entry " + c1815d0 + " due to fragment " + source + " lifecycle reaching DESTROYED");
                }
                bVar.d().f(c1815d0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1415v K(final b bVar, final C1815d0 entry) {
        kotlin.jvm.internal.s.i(entry, "entry");
        return new InterfaceC1415v() { // from class: i9.e
            @Override // androidx.view.InterfaceC1415v
            public final void g(LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
                androidx.navigation.fragment.b.L(this.f37183a, entry, lifecycleOwner, aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(b bVar, C1815d0 c1815d0, LifecycleOwner owner, Lifecycle.a event) {
        kotlin.jvm.internal.s.i(owner, "owner");
        kotlin.jvm.internal.s.i(event, "event");
        if (event == Lifecycle.a.ON_RESUME && bVar.d().c().getValue().contains(c1815d0)) {
            if (bVar.N(2)) {
                Log.v("FragmentNavigator", "Marking transition complete for entry " + c1815d0 + " due to fragment " + owner + " view lifecycle reaching RESUMED");
            }
            bVar.d().f(c1815d0);
        }
        if (event == Lifecycle.a.ON_DESTROY) {
            if (bVar.N(2)) {
                Log.v("FragmentNavigator", "Marking transition complete for entry " + c1815d0 + " due to fragment " + owner + " view lifecycle reaching DESTROYED");
            }
            bVar.d().f(c1815d0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean N(int level) {
        return Log.isLoggable("FragmentManager", level) || Log.isLoggable("FragmentNavigator", level);
    }

    private final void O(C1815d0 entry, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras) {
        boolean zIsEmpty = d().c().getValue().isEmpty();
        if (navOptions != null && !zIsEmpty && navOptions.getRestoreState() && this.savedIds.remove(entry.getId())) {
            this.fragmentManager.p1(entry.getId());
            d().m(entry);
            return;
        }
        p0 p0VarI = I(entry, navOptions);
        if (!zIsEmpty) {
            C1815d0 c1815d0 = (C1815d0) u.G0(d().c().getValue());
            if (c1815d0 != null) {
                A(this, c1815d0.getId(), false, false, 6, null);
            }
            A(this, entry.getId(), false, false, 6, null);
            p0VarI.g(entry.getId());
        }
        if (navigatorExtras instanceof d) {
            for (Map.Entry<View, String> entry2 : ((d) navigatorExtras).a().entrySet()) {
                p0VarI.f(entry2.getKey(), entry2.getValue());
            }
        }
        p0VarI.h();
        if (N(2)) {
            Log.v("FragmentNavigator", "Calling pushWithTransition via navigate() on entry " + entry);
        }
        d().m(entry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(AbstractC1845k2 abstractC1845k2, b bVar, FragmentManager fragmentManager, Fragment fragment) {
        C1815d0 c1815d0Previous;
        kotlin.jvm.internal.s.i(fragmentManager, "<unused var>");
        kotlin.jvm.internal.s.i(fragment, "fragment");
        List<C1815d0> value = abstractC1845k2.c().getValue();
        ListIterator<C1815d0> listIterator = value.listIterator(value.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                c1815d0Previous = null;
                break;
            } else {
                c1815d0Previous = listIterator.previous();
                if (kotlin.jvm.internal.s.e(c1815d0Previous.getId(), fragment.getTag())) {
                    break;
                }
            }
        }
        C1815d0 c1815d0 = c1815d0Previous;
        if (bVar.N(2)) {
            Log.v("FragmentNavigator", "Attaching fragment " + fragment + " associated with entry " + c1815d0 + " to FragmentManager " + bVar.fragmentManager);
        }
        if (c1815d0 != null) {
            bVar.F(c1815d0, fragment);
            bVar.E(fragment, c1815d0, abstractC1845k2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Q(s it) {
        kotlin.jvm.internal.s.i(it, "it");
        return (String) it.c();
    }

    private final void z(final String id2, boolean isPop, boolean deduplicate) {
        if (deduplicate) {
            u.K(this.pendingOps, new l() { // from class: i9.i
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(androidx.navigation.fragment.b.B(id2, (s) obj));
                }
            });
        }
        this.pendingOps.add(z.a(id2, Boolean.valueOf(isPop)));
    }

    public final void E(final Fragment fragment, final C1815d0 entry, final AbstractC1845k2 state) {
        kotlin.jvm.internal.s.i(fragment, "fragment");
        kotlin.jvm.internal.s.i(entry, "entry");
        kotlin.jvm.internal.s.i(state, "state");
        ViewModelStore viewModelStore = fragment.getViewModelStore();
        kotlin.jvm.internal.s.h(viewModelStore, "<get-viewModelStore>(...)");
        y8.b bVar = new y8.b();
        bVar.a(o0.c(a.class), new l() { // from class: i9.j
            @Override // z30.l
            public final Object invoke(Object obj) {
                return androidx.navigation.fragment.b.D((CreationExtras) obj);
            }
        });
        ((a) new ViewModelProvider(viewModelStore, bVar.b(), CreationExtras.b.f7773c).b(a.class)).u(new WeakReference<>(new z30.a() { // from class: i9.k
            @Override // z30.a
            public final Object invoke() {
                return androidx.navigation.fragment.b.C(entry, state, this, fragment);
            }
        }));
    }

    @Override // kotlin.AbstractC1837i2
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public c c() {
        return new c(this);
    }

    public final List<s<String, Boolean>> M() {
        return this.pendingOps;
    }

    @Override // kotlin.AbstractC1837i2
    public void g(List<C1815d0> entries, C1886v1 navOptions, AbstractC1837i2.a navigatorExtras) {
        kotlin.jvm.internal.s.i(entries, "entries");
        if (this.fragmentManager.T0()) {
            Log.i("FragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator<C1815d0> it = entries.iterator();
        while (it.hasNext()) {
            O(it.next(), navOptions, navigatorExtras);
        }
    }

    @Override // kotlin.AbstractC1837i2
    public void i(final AbstractC1845k2 state) {
        kotlin.jvm.internal.s.i(state, "state");
        super.i(state);
        if (N(2)) {
            Log.v("FragmentNavigator", "onAttach");
        }
        this.fragmentManager.k(new androidx.fragment.app.l0() { // from class: i9.f
            @Override // androidx.fragment.app.l0
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                androidx.navigation.fragment.b.P(state, this, fragmentManager, fragment);
            }
        });
        this.fragmentManager.l(new e(state, this));
    }

    @Override // kotlin.AbstractC1837i2
    public void j(C1815d0 backStackEntry) {
        kotlin.jvm.internal.s.i(backStackEntry, "backStackEntry");
        if (this.fragmentManager.T0()) {
            Log.i("FragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        p0 p0VarI = I(backStackEntry, null);
        List<C1815d0> value = d().c().getValue();
        if (value.size() > 1) {
            C1815d0 c1815d0 = (C1815d0) u.v0(value, u.p(value) - 1);
            if (c1815d0 != null) {
                A(this, c1815d0.getId(), false, false, 6, null);
            }
            A(this, backStackEntry.getId(), true, false, 4, null);
            this.fragmentManager.d1(backStackEntry.getId(), 1);
            A(this, backStackEntry.getId(), false, false, 2, null);
            p0VarI.g(backStackEntry.getId());
        }
        p0VarI.h();
        d().g(backStackEntry);
    }

    @Override // kotlin.AbstractC1837i2
    public void l(Bundle savedState) {
        kotlin.jvm.internal.s.i(savedState, "savedState");
        ArrayList<String> stringArrayList = savedState.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            this.savedIds.clear();
            u.D(this.savedIds, stringArrayList);
        }
    }

    @Override // kotlin.AbstractC1837i2
    public Bundle m() {
        if (this.savedIds.isEmpty()) {
            return null;
        }
        return j7.c.b(z.a("androidx-nav-fragment:navigator:savedIds", new ArrayList(this.savedIds)));
    }

    @Override // kotlin.AbstractC1837i2
    public void n(C1815d0 popUpTo, boolean savedState) {
        kotlin.jvm.internal.s.i(popUpTo, "popUpTo");
        if (this.fragmentManager.T0()) {
            Log.i("FragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List<C1815d0> value = d().c().getValue();
        int iIndexOf = value.indexOf(popUpTo);
        List<C1815d0> listSubList = value.subList(iIndexOf, value.size());
        C1815d0 c1815d0 = (C1815d0) u.s0(value);
        C1815d0 c1815d02 = (C1815d0) u.v0(value, iIndexOf - 1);
        if (c1815d02 != null) {
            A(this, c1815d02.getId(), false, false, 6, null);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSubList) {
            C1815d0 c1815d03 = (C1815d0) obj;
            if (k.A(k.R(u.e0(this.pendingOps), new l() { // from class: i9.h
                @Override // z30.l
                public final Object invoke(Object obj2) {
                    return androidx.navigation.fragment.b.Q((s) obj2);
                }
            }), c1815d03.getId()) || !kotlin.jvm.internal.s.e(c1815d03.getId(), c1815d0.getId())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            A(this, ((C1815d0) it.next()).getId(), true, false, 4, null);
        }
        if (savedState) {
            for (C1815d0 c1815d04 : u.R0(listSubList)) {
                if (kotlin.jvm.internal.s.e(c1815d04, c1815d0)) {
                    Log.i("FragmentNavigator", "FragmentManager cannot save the state of the initial destination " + c1815d04);
                } else {
                    this.fragmentManager.u1(c1815d04.getId());
                    this.savedIds.add(c1815d04.getId());
                }
            }
        } else {
            this.fragmentManager.d1(popUpTo.getId(), 1);
        }
        if (N(2)) {
            Log.v("FragmentNavigator", "Calling popWithTransition via popBackStack() on entry " + popUpTo + " with savedState " + savedState);
        }
        d().j(popUpTo, savedState);
    }

    /* JADX INFO: compiled from: FragmentNavigator.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"androidx/navigation/fragment/b$e", "Landroidx/fragment/app/FragmentManager$m;", "Ll30/j0;", "onBackStackChanged", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "", "pop", "c", "(Landroidx/fragment/app/Fragment;Z)V", "b", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e implements FragmentManager.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC1845k2 f7838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f7839b;

        e(AbstractC1845k2 abstractC1845k2, b bVar) {
            this.f7838a = abstractC1845k2;
            this.f7839b = bVar;
        }

        @Override // androidx.fragment.app.FragmentManager.m
        public void b(Fragment fragment, boolean pop) {
            Object obj;
            Object objPrevious;
            kotlin.jvm.internal.s.i(fragment, "fragment");
            List listP0 = u.P0(this.f7838a.c().getValue(), this.f7838a.d().getValue());
            ListIterator listIterator = listP0.listIterator(listP0.size());
            while (true) {
                obj = null;
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    if (kotlin.jvm.internal.s.e(((C1815d0) objPrevious).getId(), fragment.getTag())) {
                        break;
                    }
                }
            }
            C1815d0 c1815d0 = (C1815d0) objPrevious;
            boolean z11 = pop && this.f7839b.M().isEmpty() && fragment.isRemoving();
            Iterator<T> it = this.f7839b.M().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (kotlin.jvm.internal.s.e(((s) next).c(), fragment.getTag())) {
                    obj = next;
                    break;
                }
            }
            s sVar = (s) obj;
            if (sVar != null) {
                this.f7839b.M().remove(sVar);
            }
            if (!z11 && this.f7839b.N(2)) {
                Log.v("FragmentNavigator", "OnBackStackChangedCommitted for fragment " + fragment + " associated with entry " + c1815d0);
            }
            boolean z12 = sVar != null && ((Boolean) sVar.d()).booleanValue();
            if (!pop && !z12 && c1815d0 == null) {
                throw new IllegalArgumentException(("The fragment " + fragment + " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager.").toString());
            }
            if (c1815d0 != null) {
                this.f7839b.E(fragment, c1815d0, this.f7838a);
                if (z11) {
                    if (this.f7839b.N(2)) {
                        Log.v("FragmentNavigator", "OnBackStackChangedCommitted for fragment " + fragment + " popping associated entry " + c1815d0 + " via system back");
                    }
                    this.f7838a.j(c1815d0, false);
                }
            }
        }

        @Override // androidx.fragment.app.FragmentManager.m
        public void c(Fragment fragment, boolean pop) {
            C1815d0 c1815d0Previous;
            kotlin.jvm.internal.s.i(fragment, "fragment");
            if (pop) {
                List<C1815d0> value = this.f7838a.c().getValue();
                ListIterator<C1815d0> listIterator = value.listIterator(value.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        c1815d0Previous = null;
                        break;
                    } else {
                        c1815d0Previous = listIterator.previous();
                        if (kotlin.jvm.internal.s.e(c1815d0Previous.getId(), fragment.getTag())) {
                            break;
                        }
                    }
                }
                C1815d0 c1815d0 = c1815d0Previous;
                if (this.f7839b.N(2)) {
                    Log.v("FragmentNavigator", "OnBackStackChangedStarted for fragment " + fragment + " associated with entry " + c1815d0);
                }
                if (c1815d0 != null) {
                    this.f7838a.k(c1815d0);
                }
            }
        }

        @Override // androidx.fragment.app.FragmentManager.m
        public void onBackStackChanged() {
        }
    }
}
