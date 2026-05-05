package androidx.compose.runtime.snapshots;

import com.adyen.threeds2.R;
import f2.p0;
import f2.t0;
import f2.u0;
import f2.y0;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C3804c0;
import kotlin.InterfaceC3790a1;
import kotlin.InterfaceC3965z0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;
import l4.i0;
import z30.p;

/* JADX INFO: compiled from: SnapshotStateObserver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001'B!\u0012\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0019\u001a\u00020\u0018\"\b\b\u0000\u0010\u0016*\u00020\u00012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJA\u0010\u001e\u001a\u00020\u0004\"\b\b\u0000\u0010\u0016*\u00020\u00012\u0006\u0010\u001b\u001a\u00028\u00002\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0001¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00042\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0\u0002¢\u0006\u0004\b#\u0010\u0007J\r\u0010$\u001a\u00020\u0004¢\u0006\u0004\b$\u0010\fJ\r\u0010%\u001a\u00020\u0004¢\u0006\u0004\b%\u0010\fJ\r\u0010&\u001a\u00020\u0004¢\u0006\u0004\b&\u0010\fR&\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R(\u0010-\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00010)j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R,\u00104\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\r\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u0004018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00103R \u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010(R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0018078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00108R\u0018\u0010<\u001a\u00060\u0001j\u0002`:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010>R\u0016\u0010@\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010/R\u0018\u0010B\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010AR\u0016\u0010E\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010D¨\u0006F"}, d2 = {"Landroidx/compose/runtime/snapshots/k;", "", "Lkotlin/Function1;", "Lkotlin/Function0;", "Ll30/j0;", "onChangedExecutor", "<init>", "(Lz30/l;)V", "", "i", "()Z", "o", "()V", "", "set", "d", "(Ljava/util/Set;)V", "m", "()Ljava/util/Set;", "", "n", "()Ljava/lang/Void;", "T", "onChanged", "Landroidx/compose/runtime/snapshots/k$a;", "j", "(Lz30/l;)Landroidx/compose/runtime/snapshots/k$a;", "scope", "onValueChangedForScope", "block", "k", "(Ljava/lang/Object;Lz30/l;Lz30/a;)V", "g", "(Ljava/lang/Object;)V", "predicate", "h", "q", "r", "f", "a", "Lz30/l;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/internal/AtomicReference;", "b", "Ljava/util/concurrent/atomic/AtomicReference;", "pendingChanges", "c", "Z", "sendingNotifications", "Lkotlin/Function2;", "Landroidx/compose/runtime/snapshots/g;", "Lz30/p;", "applyObserver", "e", "readObserver", "Lb4/c;", "Lb4/c;", "observedScopeMaps", "Landroidx/compose/runtime/platform/SynchronizedObject;", "Ljava/lang/Object;", "observedScopeMapsLock", "Ll4/c;", "Ll4/c;", "applyUnsubscribe", "isPaused", "Landroidx/compose/runtime/snapshots/k$a;", "currentMap", "", "J", "currentMapThreadId", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f4362l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.l<z30.a<j0>, j0> onChangedExecutor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean sendingNotifications;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private l4.c applyUnsubscribe;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isPaused;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private a currentMap;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference<Object> pendingChanges = new AtomicReference<>(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final p<Set<? extends Object>, g, j0> applyObserver = new p() { // from class: l4.y
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return androidx.compose.runtime.snapshots.k.e(this.f45888a, (Set) obj, (androidx.compose.runtime.snapshots.g) obj2);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Object, j0> readObserver = new z30.l() { // from class: l4.z
        @Override // z30.l
        public final Object invoke(Object obj) {
            return androidx.compose.runtime.snapshots.k.l(this.f45889a, obj);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final b4.c<a> observedScopeMaps = new b4.c<>(new a[16], 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Object observedScopeMapsLock = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private long currentMapThreadId = -1;

    /* JADX INFO: compiled from: SnapshotStateObserver.kt */
    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0011J!\u0010\u0018\u001a\u00020\u00032\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u00020\u00162\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00032\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0003¢\u0006\u0004\b%\u0010\u001cR#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R&\u00107\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000b058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00103R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0001088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001e\u0010?\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030!0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0017\u0010E\u001a\u00020@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\"\u0010K\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010\u001a\"\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00100R$\u0010M\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030!018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00103R<\u0010Q\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030!\u0012\u0006\u0012\u0004\u0018\u00010\u00010Nj\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030!\u0012\u0006\u0012\u0004\u0018\u00010\u0001`O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010P¨\u0006R"}, d2 = {"Landroidx/compose/runtime/snapshots/k$a;", "", "Lkotlin/Function1;", "Ll30/j0;", "onChanged", "<init>", "(Lz30/l;)V", "value", "", "currentToken", "currentScope", "Lf2/p0;", "recordedValues", "t", "(Ljava/lang/Object;ILjava/lang/Object;Lf2/p0;)V", "scope", "l", "(Ljava/lang/Object;)V", "u", "(Ljava/lang/Object;Ljava/lang/Object;)V", "s", "m", "", "predicate", "v", "p", "()Z", "k", "()V", "", "changes", "r", "(Ljava/util/Set;)Z", "Lz3/z0;", "derivedState", "w", "(Lz3/z0;)V", "q", "a", "Lz30/l;", "o", "()Lz30/l;", "b", "Ljava/lang/Object;", "c", "Lf2/p0;", "currentScopeReads", "d", "I", "Lb4/g;", "e", "Lf2/t0;", "valueToScopes", "Lf2/t0;", "f", "scopeToValues", "Lf2/u0;", "g", "Lf2/u0;", "invalidated", "Lb4/c;", "h", "Lb4/c;", "statesToReread", "Lz3/a1;", "i", "Lz3/a1;", "n", "()Lz3/a1;", "derivedStateObserver", "j", "Z", "getReadingDerivedStates", "setReadingDerivedStates", "(Z)V", "readingDerivedStates", "deriveStateScopeCount", "dependencyToDerivedStates", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "recordedDerivedStateValues", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final z30.l<Object, j0> onChanged;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private Object currentScope;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private p0<Object> currentScopeReads;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private boolean readingDerivedStates;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private int deriveStateScopeCount;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private int currentToken = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final t0<Object, Object> valueToScopes = b4.g.d(null, 1, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final t0<Object, p0<Object>> scopeToValues = new t0<>(0, 1, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final u0<Object> invalidated = new u0<>(0, 1, null);

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final b4.c<InterfaceC3965z0<?>> statesToReread = new b4.c<>(new InterfaceC3965z0[16], 0);

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3790a1 derivedStateObserver = new C0037a();

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private final t0<Object, Object> dependencyToDerivedStates = b4.g.d(null, 1, null);

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private final HashMap<InterfaceC3965z0<?>, Object> recordedDerivedStateValues = new HashMap<>();

        /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SnapshotStateObserver.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/runtime/snapshots/k$a$a", "Lz3/a1;", "Lz3/z0;", "derivedState", "Ll30/j0;", "a", "(Lz3/z0;)V", "b", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0037a implements InterfaceC3790a1 {
            C0037a() {
            }

            @Override // kotlin.InterfaceC3790a1
            public void a(InterfaceC3965z0<?> derivedState) {
                a.this.deriveStateScopeCount++;
            }

            @Override // kotlin.InterfaceC3790a1
            public void b(InterfaceC3965z0<?> derivedState) {
                a.this.deriveStateScopeCount--;
            }
        }

        public a(z30.l<Object, j0> lVar) {
            this.onChanged = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void l(Object scope) {
            int i11 = this.currentToken;
            p0<Object> p0Var = this.currentScopeReads;
            if (p0Var == null) {
                return;
            }
            long[] jArr = p0Var.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i12 = 0;
            while (true) {
                long j11 = jArr[i12];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((255 & j11) < 128) {
                            int i15 = (i12 << 3) + i14;
                            Object obj = p0Var.keys[i15];
                            boolean z11 = p0Var.values[i15] != i11;
                            if (z11) {
                                u(scope, obj);
                            }
                            if (z11) {
                                p0Var.s(i15);
                            }
                        }
                        j11 >>= 8;
                    }
                    if (i13 != 8) {
                        return;
                    }
                }
                if (i12 == length) {
                    return;
                } else {
                    i12++;
                }
            }
        }

        private final void t(Object value, int currentToken, Object currentScope, p0<Object> recordedValues) {
            int i11;
            int i12;
            int i13;
            if (this.deriveStateScopeCount > 0) {
                return;
            }
            int iQ = recordedValues.q(value, currentToken, -1);
            int i14 = 2;
            if (!(value instanceof InterfaceC3965z0) || iQ == currentToken) {
                i11 = 2;
                i12 = -1;
            } else {
                InterfaceC3965z0.a aVarA0 = ((InterfaceC3965z0) value).a0();
                this.recordedDerivedStateValues.put(value, aVarA0.a());
                y0<i0> y0VarB = aVarA0.b();
                t0<Object, Object> t0Var = this.dependencyToDerivedStates;
                b4.g.h(t0Var, value);
                Object[] objArr = y0VarB.keys;
                long[] jArr = y0VarB.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j11 = jArr[i15];
                        if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i16 = 8 - ((~(i15 - length)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j11 & 255) < 128) {
                                    i13 = i14;
                                    i0 i0Var = (i0) objArr[(i15 << 3) + i17];
                                    if (i0Var instanceof l4.j0) {
                                        ((l4.j0) i0Var).b0(e.a(i13));
                                    }
                                    b4.g.a(t0Var, i0Var, value);
                                } else {
                                    i13 = i14;
                                }
                                j11 >>= 8;
                                i17++;
                                i14 = i13;
                            }
                            i11 = i14;
                            if (i16 != 8) {
                                break;
                            }
                        } else {
                            i11 = i14;
                        }
                        if (i15 == length) {
                            break;
                        }
                        i15++;
                        i14 = i11;
                    }
                } else {
                    i11 = 2;
                }
                i12 = -1;
            }
            if (iQ == i12) {
                if (value instanceof l4.j0) {
                    ((l4.j0) value).b0(e.a(i11));
                }
                b4.g.a(this.valueToScopes, value, currentScope);
            }
        }

        private final void u(Object scope, Object value) {
            b4.g.g(this.valueToScopes, value, scope);
            if (!(value instanceof InterfaceC3965z0) || b4.g.e(this.valueToScopes, value)) {
                return;
            }
            b4.g.h(this.dependencyToDerivedStates, value);
            this.recordedDerivedStateValues.remove(value);
        }

        public final void k() {
            b4.g.b(this.valueToScopes);
            this.scopeToValues.k();
            b4.g.b(this.dependencyToDerivedStates);
            this.recordedDerivedStateValues.clear();
        }

        public final void m(Object scope) {
            p0<Object> p0VarU = this.scopeToValues.u(scope);
            if (p0VarU == null) {
                return;
            }
            Object[] objArr = p0VarU.keys;
            int[] iArr = p0VarU.values;
            long[] jArr = p0VarU.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                long j11 = jArr[i11];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j11) < 128) {
                            int i14 = (i11 << 3) + i13;
                            Object obj = objArr[i14];
                            int i15 = iArr[i14];
                            u(scope, obj);
                        }
                        j11 >>= 8;
                    }
                    if (i12 != 8) {
                        return;
                    }
                }
                if (i11 == length) {
                    return;
                } else {
                    i11++;
                }
            }
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final InterfaceC3790a1 getDerivedStateObserver() {
            return this.derivedStateObserver;
        }

        public final z30.l<Object, j0> o() {
            return this.onChanged;
        }

        public final boolean p() {
            return this.scopeToValues.i();
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void q() {
            /*
                r17 = this;
                r0 = r17
                f2.u0<java.lang.Object> r1 = r0.invalidated
                z30.l<java.lang.Object, l30.j0> r2 = r0.onChanged
                java.lang.Object[] r3 = r1.elements
                long[] r4 = r1.metadata
                int r5 = r4.length
                int r5 = r5 + (-2)
                if (r5 < 0) goto L49
                r6 = 0
                r7 = r6
            L11:
                r8 = r4[r7]
                long r10 = ~r8
                r12 = 7
                long r10 = r10 << r12
                long r10 = r10 & r8
                r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r10 = r10 & r12
                int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r10 == 0) goto L44
                int r10 = r7 - r5
                int r10 = ~r10
                int r10 = r10 >>> 31
                r11 = 8
                int r10 = 8 - r10
                r12 = r6
            L2b:
                if (r12 >= r10) goto L42
                r13 = 255(0xff, double:1.26E-321)
                long r13 = r13 & r8
                r15 = 128(0x80, double:6.3E-322)
                int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                if (r13 >= 0) goto L3e
                int r13 = r7 << 3
                int r13 = r13 + r12
                r13 = r3[r13]
                r2.invoke(r13)
            L3e:
                long r8 = r8 >> r11
                int r12 = r12 + 1
                goto L2b
            L42:
                if (r10 != r11) goto L49
            L44:
                if (r7 == r5) goto L49
                int r7 = r7 + 1
                goto L11
            L49:
                r1.m()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.k.a.q():void");
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x0223 A[PHI: r21
          0x0223: PHI (r21v20 boolean) = (r21v19 boolean), (r21v21 boolean) binds: [B:91:0x01fb, B:99:0x0221] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:129:0x02a0 A[PHI: r21
          0x02a0: PHI (r21v12 boolean) = (r21v11 boolean), (r21v13 boolean) binds: [B:120:0x0278, B:128:0x029e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:202:0x0413  */
        /* JADX WARN: Removed duplicated region for block: B:237:0x04db A[PHI: r26
          0x04db: PHI (r26v14 boolean) = (r26v13 boolean), (r26v15 boolean) binds: [B:228:0x04b3, B:236:0x04d9] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:243:0x04ef  */
        /* JADX WARN: Removed duplicated region for block: B:270:0x055b  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x014a A[PHI: r21
          0x014a: PHI (r21v31 boolean) = (r21v30 boolean), (r21v32 boolean) binds: [B:52:0x011f, B:61:0x0148] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:65:0x015f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean r(java.util.Set<? extends java.lang.Object> r44) {
            /*
                Method dump skipped, instruction units count: 1428
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.k.a.r(java.util.Set):boolean");
        }

        public final void s(Object value) {
            Object obj = this.currentScope;
            s.f(obj);
            int i11 = this.currentToken;
            p0<Object> p0Var = this.currentScopeReads;
            if (p0Var == null) {
                p0Var = new p0<>(0, 1, null);
                this.currentScopeReads = p0Var;
                this.scopeToValues.x(obj, p0Var);
                j0 j0Var = j0.f45804a;
            }
            t(value, i11, obj, p0Var);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void v(z30.l<java.lang.Object, java.lang.Boolean> r34) {
            /*
                Method dump skipped, instruction units count: 225
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.k.a.v(z30.l):void");
        }

        public final void w(InterfaceC3965z0<?> derivedState) {
            long[] jArr;
            long[] jArr2;
            int i11;
            p0<Object> p0Var;
            t0<Object, p0<Object>> t0Var = this.scopeToValues;
            int iHashCode = Long.hashCode(j.K().getSnapshotId());
            Object objE = this.valueToScopes.e(derivedState);
            if (objE == null) {
                return;
            }
            if (!(objE instanceof u0)) {
                p0<Object> p0VarE = t0Var.e(objE);
                if (p0VarE == null) {
                    p0VarE = new p0<>(0, 1, null);
                    t0Var.x(objE, p0VarE);
                    j0 j0Var = j0.f45804a;
                }
                t(derivedState, iHashCode, objE, p0VarE);
                return;
            }
            u0 u0Var = (u0) objE;
            Object[] objArr = u0Var.elements;
            long[] jArr3 = u0Var.metadata;
            int length = jArr3.length - 2;
            if (length < 0) {
                return;
            }
            int i12 = 0;
            while (true) {
                long j11 = jArr3[i12];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8;
                    int i14 = 8 - ((~(i12 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j11 & 255) < 128) {
                            i11 = i13;
                            Object obj = objArr[(i12 << 3) + i15];
                            p0<Object> p0VarE2 = t0Var.e(obj);
                            jArr2 = jArr3;
                            if (p0VarE2 == null) {
                                p0Var = new p0<>(0, 1, null);
                                t0Var.x(obj, p0Var);
                                j0 j0Var2 = j0.f45804a;
                            } else {
                                p0Var = p0VarE2;
                            }
                            t(derivedState, iHashCode, obj, p0Var);
                        } else {
                            jArr2 = jArr3;
                            i11 = i13;
                        }
                        j11 >>= i11;
                        i15++;
                        i13 = i11;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i14 != i13) {
                        return;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i12 == length) {
                    return;
                }
                i12++;
                jArr3 = jArr;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(z30.l<? super z30.a<j0>, j0> lVar) {
        this.onChangedExecutor = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void d(Set<? extends Object> set) {
        Object obj;
        Set<? extends Object> setP0;
        do {
            obj = this.pendingChanges.get();
            if (obj == null) {
                setP0 = set;
            } else if (obj instanceof Set) {
                setP0 = u.q(obj, set);
            } else {
                if (!(obj instanceof List)) {
                    n();
                    throw new KotlinNothingValueException();
                }
                setP0 = u.P0((Collection) obj, u.e(set));
            }
        } while (!androidx.camera.view.i.a(this.pendingChanges, obj, setP0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(k kVar, Set set, g gVar) {
        kVar.d(set);
        if (kVar.i()) {
            kVar.o();
        }
        return j0.f45804a;
    }

    private final boolean i() {
        boolean z11;
        synchronized (this.observedScopeMapsLock) {
            z11 = this.sendingNotifications;
        }
        if (z11) {
            return false;
        }
        boolean z12 = false;
        while (true) {
            Set<? extends Object> setM = m();
            if (setM == null) {
                return z12;
            }
            synchronized (this.observedScopeMapsLock) {
                try {
                    b4.c<a> cVar = this.observedScopeMaps;
                    a[] aVarArr = cVar.content;
                    int size = cVar.getSize();
                    for (int i11 = 0; i11 < size; i11++) {
                        z12 = aVarArr[i11].r(setM) || z12;
                    }
                    j0 j0Var = j0.f45804a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private final <T> a j(z30.l<? super T, j0> onChanged) {
        a aVar;
        b4.c<a> cVar = this.observedScopeMaps;
        a[] aVarArr = cVar.content;
        int size = cVar.getSize();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                aVar = null;
                break;
            }
            aVar = aVarArr[i11];
            if (aVar.o() == onChanged) {
                break;
            }
            i11++;
        }
        a aVar2 = aVar;
        if (aVar2 != null) {
            return aVar2;
        }
        s.g(onChanged, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
        a aVar3 = new a((z30.l) kotlin.jvm.internal.u0.f(onChanged, 1));
        this.observedScopeMaps.b(aVar3);
        return aVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(k kVar, Object obj) {
        if (!kVar.isPaused) {
            synchronized (kVar.observedScopeMapsLock) {
                a aVar = kVar.currentMap;
                s.f(aVar);
                aVar.s(obj);
                j0 j0Var = j0.f45804a;
            }
        }
        return j0.f45804a;
    }

    private final Set<Object> m() {
        Object obj;
        Object objSubList;
        Set<Object> set;
        do {
            obj = this.pendingChanges.get();
            objSubList = null;
            if (obj == null) {
                return null;
            }
            if (obj instanceof Set) {
                set = (Set) obj;
            } else {
                if (!(obj instanceof List)) {
                    n();
                    throw new KotlinNothingValueException();
                }
                List list = (List) obj;
                Set<Object> set2 = (Set) list.get(0);
                if (list.size() == 2) {
                    objSubList = list.get(1);
                } else if (list.size() > 2) {
                    objSubList = list.subList(1, list.size());
                }
                set = set2;
            }
        } while (!androidx.camera.view.i.a(this.pendingChanges, obj, objSubList));
        return set;
    }

    private final Void n() {
        C3804c0.d("Unexpected notification");
        throw new KotlinNothingValueException();
    }

    private final void o() {
        this.onChangedExecutor.invoke(new z30.a() { // from class: l4.a0
            @Override // z30.a
            public final Object invoke() {
                return androidx.compose.runtime.snapshots.k.p(this.f45831a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(k kVar) {
        do {
            synchronized (kVar.observedScopeMapsLock) {
                try {
                    if (!kVar.sendingNotifications) {
                        kVar.sendingNotifications = true;
                        try {
                            b4.c<a> cVar = kVar.observedScopeMaps;
                            a[] aVarArr = cVar.content;
                            int size = cVar.getSize();
                            for (int i11 = 0; i11 < size; i11++) {
                                aVarArr[i11].q();
                            }
                            kVar.sendingNotifications = false;
                        } finally {
                        }
                    }
                    j0 j0Var = j0.f45804a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (kVar.i());
        return j0.f45804a;
    }

    public final void f() {
        synchronized (this.observedScopeMapsLock) {
            try {
                b4.c<a> cVar = this.observedScopeMaps;
                a[] aVarArr = cVar.content;
                int size = cVar.getSize();
                for (int i11 = 0; i11 < size; i11++) {
                    aVarArr[i11].k();
                }
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void g(Object scope) {
        synchronized (this.observedScopeMapsLock) {
            try {
                b4.c<a> cVar = this.observedScopeMaps;
                int size = cVar.getSize();
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    a aVar = cVar.content[i12];
                    aVar.m(scope);
                    if (!aVar.p()) {
                        i11++;
                    } else if (i11 > 0) {
                        a[] aVarArr = cVar.content;
                        aVarArr[i12 - i11] = aVarArr[i12];
                    }
                }
                int i13 = size - i11;
                n.y(cVar.content, null, i13, size);
                cVar.y(i13);
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h(z30.l<Object, Boolean> predicate) {
        synchronized (this.observedScopeMapsLock) {
            try {
                b4.c<a> cVar = this.observedScopeMaps;
                int size = cVar.getSize();
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    a aVar = cVar.content[i12];
                    aVar.v(predicate);
                    if (!aVar.p()) {
                        i11++;
                    } else if (i11 > 0) {
                        a[] aVarArr = cVar.content;
                        aVarArr[i12 - i11] = aVarArr[i12];
                    }
                }
                int i13 = size - i11;
                n.y(cVar.content, null, i13, size);
                cVar.y(i13);
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> void k(T r21, z30.l<? super T, l30.j0> r22, z30.a<l30.j0> r23) {
        /*
            Method dump skipped, instruction units count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.k.k(java.lang.Object, z30.l, z30.a):void");
    }

    public final void q() {
        this.applyUnsubscribe = g.INSTANCE.h(this.applyObserver);
    }

    public final void r() {
        l4.c cVar = this.applyUnsubscribe;
        if (cVar != null) {
            cVar.d();
        }
    }
}
