package kotlin;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import f2.m1;
import f2.o1;
import j9.a0;
import j9.h;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C1840j1;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import m20.a;
import w60.k;
import x60.r;
import z30.l;

/* JADX INFO: renamed from: e9.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavDestination.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u000b\b\u0016\u0018\u0000 \u001e2\u00020\u0001:\u00024@B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010$\u001a\u00020#2\u0006\u0010\u0014\u001a\u00020\u00022\u000e\u0010\"\u001a\n\u0018\u00010 j\u0004\u0018\u0001`!H\u0007¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0017¢\u0006\u0004\b&\u0010'J\u0019\u0010+\u001a\u0004\u0018\u00010*2\b\b\u0001\u0010)\u001a\u00020(¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\r2\b\b\u0001\u0010-\u001a\u00020(2\u0006\u0010.\u001a\u00020*¢\u0006\u0004\b/\u00100J\u001d\u00104\u001a\u00020\r2\u0006\u00101\u001a\u00020\u00022\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J'\u00107\u001a\n\u0018\u00010 j\u0004\u0018\u0001`!2\u000e\u00106\u001a\n\u0018\u00010 j\u0004\u0018\u0001`!H\u0007¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0002H\u0016¢\u0006\u0004\b9\u0010:J\u001a\u0010<\u001a\u00020#2\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020(H\u0016¢\u0006\u0004\b>\u0010?R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010:R\u0014\u0010E\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010DR.\u0010M\u001a\u0004\u0018\u00010F2\b\u0010G\u001a\u0004\u0018\u00010F8\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010T\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020*0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR/\u0010^\u001a\u0004\u0018\u00010\u00022\b\u0010Y\u001a\u0004\u0018\u00010\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\bZ\u0010:\"\u0004\b[\u0010\u0005*\u0004\b\\\u0010]R!\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00100_8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b`\u0010a*\u0004\bb\u0010]R\u001d\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002020d8F¢\u0006\u0006\u001a\u0004\be\u0010fR&\u0010)\u001a\u00020(2\b\b\u0001\u0010G\u001a\u00020(8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bg\u0010?\"\u0004\bh\u0010iR/\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Y\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bj\u0010:\"\u0004\bk\u0010\u0005*\u0004\bl\u0010]R\u0014\u0010n\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u0010:¨\u0006o"}, d2 = {"Le9/j1;", "", "", "navigatorName", "<init>", "(Ljava/lang/String;)V", "Le9/i2;", "navigator", "(Le9/i2;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Ll30/j0;", "x", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Le9/d1;", "navDeepLink", "c", "(Le9/d1;)V", "route", "Le9/j1$b;", "w", "(Ljava/lang/String;)Le9/j1$b;", "Le9/h1;", "navDeepLinkRequest", "v", "(Le9/h1;)Le9/j1$b;", "previousDestination", "", "f", "(Le9/j1;)[I", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "", "t", "(Ljava/lang/String;Landroid/os/Bundle;)Z", i.f21753n, "()Z", "", "id", "Le9/v;", "h", "(I)Le9/v;", "actionId", "action", "A", "(ILe9/v;)V", "argumentName", "Le9/z;", "argument", "b", "(Ljava/lang/String;Le9/z;)V", "args", "d", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Ljava/lang/String;", "p", "Lj9/a0;", "Lj9/a0;", "impl", "Le9/n1;", "value", "Le9/n1;", "q", "()Le9/n1;", "F", "(Le9/n1;)V", "parent", "", "Ljava/lang/CharSequence;", "getLabel", "()Ljava/lang/CharSequence;", a.f49006c, "(Ljava/lang/CharSequence;)V", "label", "Lf2/m1;", "e", "Lf2/m1;", "actions", "<set-?>", "o", "C", "getIdName$delegate", "(Le9/j1;)Ljava/lang/Object;", "idName", "", "l", "()Ljava/util/List;", "getDeepLinks$delegate", "deepLinks", "", "j", "()Ljava/util/Map;", "n", "B", "(I)V", "r", "G", "getRoute$delegate", "m", "displayName", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class C1840j1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<String, Class<?>> f25144g = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String navigatorName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a0 impl;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private C1856n1 parent;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private CharSequence label;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final m1<C1884v> actions;

    /* JADX INFO: renamed from: e9.j1$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavDestination.android.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\f\u0010\rR$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000f*\u00020\u000e8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Le9/j1$a;", "", "<init>", "()V", "Lj9/h;", "context", "", "id", "", "d", "(Lj9/h;I)Ljava/lang/String;", "route", "c", "(Ljava/lang/String;)Ljava/lang/String;", "Le9/j1;", "Lw60/h;", "e", "(Le9/j1;)Lw60/h;", "getHierarchy$annotations", "(Le9/j1;)V", "hierarchy", "", "Ljava/lang/Class;", "classes", "Ljava/util/Map;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C1840j1 b(C1840j1 it) {
            s.i(it, "it");
            return it.getParent();
        }

        public final String c(String route) {
            if (route == null) {
                return "";
            }
            return "android-app://androidx.navigation/" + route;
        }

        public final String d(h context, int id2) {
            s.i(context, "context");
            return id2 <= 16777215 ? String.valueOf(id2) : context.c(id2);
        }

        public final w60.h<C1840j1> e(C1840j1 c1840j1) {
            s.i(c1840j1, "<this>");
            return k.n(c1840j1, new l() { // from class: e9.i1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C1840j1.Companion.b((C1840j1) obj);
                }
            });
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: e9.j1$b */
    /* JADX INFO: compiled from: NavDestination.android.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u00072\u000e\u0010\u0012\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006\u001f"}, d2 = {"Le9/j1$b;", "", "Le9/j1;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "matchingArgs", "", "isExactDeepLink", "", "matchingPathSegments", "hasMatchingAction", "mimeTypeMatchLevel", "<init>", "(Le9/j1;Landroid/os/Bundle;ZIZI)V", "other", "a", "(Le9/j1$b;)I", "arguments", "d", "(Landroid/os/Bundle;)Z", "Le9/j1;", "b", "()Le9/j1;", "Landroid/os/Bundle;", "c", "()Landroid/os/Bundle;", "Z", "I", "e", "f", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final C1840j1 destination;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Bundle matchingArgs;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean isExactDeepLink;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final int matchingPathSegments;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final boolean hasMatchingAction;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final int mimeTypeMatchLevel;

        public b(C1840j1 destination, Bundle bundle, boolean z11, int i11, boolean z12, int i12) {
            s.i(destination, "destination");
            this.destination = destination;
            this.matchingArgs = bundle;
            this.isExactDeepLink = z11;
            this.matchingPathSegments = i11;
            this.hasMatchingAction = z12;
            this.mimeTypeMatchLevel = i12;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b other) {
            s.i(other, "other");
            boolean z11 = this.isExactDeepLink;
            if (z11 && !other.isExactDeepLink) {
                return 1;
            }
            if (!z11 && other.isExactDeepLink) {
                return -1;
            }
            int i11 = this.matchingPathSegments - other.matchingPathSegments;
            if (i11 > 0) {
                return 1;
            }
            if (i11 < 0) {
                return -1;
            }
            Bundle bundle = this.matchingArgs;
            if (bundle != null && other.matchingArgs == null) {
                return 1;
            }
            if (bundle == null && other.matchingArgs != null) {
                return -1;
            }
            if (bundle != null) {
                int iZ = ba.b.z(ba.b.a(bundle));
                Bundle bundle2 = other.matchingArgs;
                s.f(bundle2);
                int iZ2 = iZ - ba.b.z(ba.b.a(bundle2));
                if (iZ2 > 0) {
                    return 1;
                }
                if (iZ2 < 0) {
                    return -1;
                }
            }
            boolean z12 = this.hasMatchingAction;
            if (z12 && !other.hasMatchingAction) {
                return 1;
            }
            if (z12 || !other.hasMatchingAction) {
                return this.mimeTypeMatchLevel - other.mimeTypeMatchLevel;
            }
            return -1;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final C1840j1 getDestination() {
            return this.destination;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Bundle getMatchingArgs() {
            return this.matchingArgs;
        }

        public final boolean d(Bundle arguments) {
            Bundle bundle;
            if (arguments == null || (bundle = this.matchingArgs) == null) {
                return false;
            }
            Set<String> setKeySet = bundle.keySet();
            s.h(setKeySet, "keySet(...)");
            for (String str : setKeySet) {
                Bundle bundleA = ba.b.a(arguments);
                s.f(str);
                if (!ba.b.b(bundleA, str)) {
                    return false;
                }
                C1896z c1896z = this.destination.j().get(str);
                AbstractC1895y1<Object> abstractC1895y1A = c1896z != null ? c1896z.a() : null;
                Object objA = abstractC1895y1A != null ? abstractC1895y1A.a(this.matchingArgs, str) : null;
                Object objA2 = abstractC1895y1A != null ? abstractC1895y1A.a(arguments, str) : null;
                if (abstractC1895y1A != null && !abstractC1895y1A.j(objA, objA2)) {
                    return false;
                }
            }
            return true;
        }
    }

    public C1840j1(String navigatorName) {
        s.i(navigatorName, "navigatorName");
        this.navigatorName = navigatorName;
        this.impl = new a0(this);
        this.actions = new m1<>(0, 1, null);
    }

    private final void C(String str) {
        this.impl.v(str);
    }

    public static /* synthetic */ int[] g(C1840j1 c1840j1, C1840j1 c1840j12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDeepLinkIds");
        }
        if ((i11 & 1) != 0) {
            c1840j12 = null;
        }
        return c1840j1.f(c1840j12);
    }

    private final List<C1816d1> l() {
        return this.impl.l();
    }

    private final String o() {
        return this.impl.getIdName();
    }

    public final void A(int actionId, C1884v action) {
        s.i(action, "action");
        if (H()) {
            if (actionId == 0) {
                throw new IllegalArgumentException("Cannot have an action with actionId 0");
            }
            this.actions.n(actionId, action);
        } else {
            throw new UnsupportedOperationException("Cannot add action " + actionId + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
        }
    }

    public final void B(int i11) {
        this.impl.u(i11);
    }

    public final void D(CharSequence charSequence) {
        this.label = charSequence;
    }

    public final void F(C1856n1 c1856n1) {
        this.parent = c1856n1;
    }

    public final void G(String str) {
        this.impl.w(str);
    }

    public boolean H() {
        return true;
    }

    public final void b(String argumentName, C1896z argument) {
        s.i(argumentName, "argumentName");
        s.i(argument, "argument");
        this.impl.g(argumentName, argument);
    }

    public final void c(C1816d1 navDeepLink) {
        s.i(navDeepLink, "navDeepLink");
        this.impl.i(navDeepLink);
    }

    public final Bundle d(Bundle args) {
        return this.impl.j(args);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae A[EDGE_INSN: B:31:0x00ae->B:32:0x00af BREAK  A[LOOP:1: B:23:0x007b->B:47:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1840j1.equals(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int[] f(kotlin.C1840j1 r6) {
        /*
            r5 = this;
            kotlin.collections.m r0 = new kotlin.collections.m
            r0.<init>()
            r1 = r5
        L6:
            kotlin.jvm.internal.s.f(r1)
            e9.n1 r2 = r1.parent
            if (r6 == 0) goto L10
            e9.n1 r3 = r6.parent
            goto L11
        L10:
            r3 = 0
        L11:
            if (r3 == 0) goto L26
            e9.n1 r3 = r6.parent
            kotlin.jvm.internal.s.f(r3)
            int r4 = r1.n()
            e9.j1 r3 = r3.K(r4)
            if (r3 != r1) goto L26
            r0.addFirst(r1)
            goto L3e
        L26:
            if (r2 == 0) goto L32
            int r3 = r2.Q()
            int r4 = r1.n()
            if (r3 == r4) goto L35
        L32:
            r0.addFirst(r1)
        L35:
            boolean r1 = kotlin.jvm.internal.s.e(r2, r6)
            if (r1 == 0) goto L3c
            goto L3e
        L3c:
            if (r2 != 0) goto L6e
        L3e:
            java.util.List r6 = kotlin.collections.u.k1(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.u.y(r6, r1)
            r0.<init>(r1)
            java.util.Iterator r6 = r6.iterator()
        L51:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L69
            java.lang.Object r1 = r6.next()
            e9.j1 r1 = (kotlin.C1840j1) r1
            int r1 = r1.n()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            goto L51
        L69:
            int[] r6 = kotlin.collections.u.j1(r0)
            return r6
        L6e:
            r1 = r2
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C1840j1.f(e9.j1):int[]");
    }

    public final C1884v h(int id2) {
        C1884v c1884vE = this.actions.i() ? null : this.actions.e(id2);
        if (c1884vE != null) {
            return c1884vE;
        }
        C1856n1 c1856n1 = this.parent;
        if (c1856n1 != null) {
            return c1856n1.h(id2);
        }
        return null;
    }

    public int hashCode() {
        int iN = n() * 31;
        String strR = r();
        int iHashCode = iN + (strR != null ? strR.hashCode() : 0);
        for (C1816d1 c1816d1 : l()) {
            int i11 = iHashCode * 31;
            String strG = c1816d1.getUriPattern();
            int iHashCode2 = (i11 + (strG != null ? strG.hashCode() : 0)) * 31;
            String strP = c1816d1.getAction();
            int iHashCode3 = (iHashCode2 + (strP != null ? strP.hashCode() : 0)) * 31;
            String strB = c1816d1.getMimeType();
            iHashCode = iHashCode3 + (strB != null ? strB.hashCode() : 0);
        }
        Iterator itB = o1.b(this.actions);
        while (itB.hasNext()) {
            C1884v c1884v = (C1884v) itB.next();
            int iB = ((iHashCode * 31) + c1884v.getDestinationId()) * 31;
            C1886v1 c1886v1C = c1884v.getNavOptions();
            iHashCode = iB + (c1886v1C != null ? c1886v1C.hashCode() : 0);
            Bundle bundleA = c1884v.getDefaultArguments();
            if (bundleA != null) {
                iHashCode = (iHashCode * 31) + ba.b.d(ba.b.a(bundleA));
            }
        }
        for (String str : j().keySet()) {
            int iHashCode4 = ((iHashCode * 31) + str.hashCode()) * 31;
            C1896z c1896z = j().get(str);
            iHashCode = iHashCode4 + (c1896z != null ? c1896z.hashCode() : 0);
        }
        return iHashCode;
    }

    public final Map<String, C1896z> j() {
        return r0.u(this.impl.k());
    }

    public String m() {
        String strO = o();
        return strO == null ? String.valueOf(n()) : strO;
    }

    public final int n() {
        return this.impl.getId();
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getNavigatorName() {
        return this.navigatorName;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final C1856n1 getParent() {
        return this.parent;
    }

    public final String r() {
        return this.impl.getRoute();
    }

    public final boolean t(String route, Bundle arguments) {
        s.i(route, "route");
        return this.impl.r(route, arguments);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("(");
        if (o() == null) {
            sb2.append("0x");
            sb2.append(Integer.toHexString(n()));
        } else {
            sb2.append(o());
        }
        sb2.append(")");
        String strR = r();
        if (strR != null && !r.q0(strR)) {
            sb2.append(" route=");
            sb2.append(r());
        }
        if (this.label != null) {
            sb2.append(" label=");
            sb2.append(this.label);
        }
        String string = sb2.toString();
        s.h(string, "toString(...)");
        return string;
    }

    public b v(C1832h1 navDeepLinkRequest) {
        s.i(navDeepLinkRequest, "navDeepLinkRequest");
        return this.impl.s(navDeepLinkRequest);
    }

    public final b w(String route) {
        s.i(route, "route");
        return this.impl.t(route);
    }

    public void x(Context context, AttributeSet attrs) {
        s.i(context, "context");
        s.i(attrs, "attrs");
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, f9.a.f28335x);
        s.h(typedArrayObtainAttributes, "obtainAttributes(...)");
        G(typedArrayObtainAttributes.getString(f9.a.A));
        int i11 = f9.a.f28337z;
        if (typedArrayObtainAttributes.hasValue(i11)) {
            B(typedArrayObtainAttributes.getResourceId(i11, 0));
            C(INSTANCE.d(new h(context), n()));
        }
        this.label = typedArrayObtainAttributes.getText(f9.a.f28336y);
        j0 j0Var = j0.f45804a;
        typedArrayObtainAttributes.recycle();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1840j1(AbstractC1837i2<? extends C1840j1> navigator) {
        this(C1841j2.INSTANCE.a(navigator.getClass()));
        s.i(navigator, "navigator");
    }
}
