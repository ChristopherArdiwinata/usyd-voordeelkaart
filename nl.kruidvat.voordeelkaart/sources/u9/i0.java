package u9;

import com.adyen.threeds2.R;
import f70.CoroutineName;
import f70.o0;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import l30.j0;
import u9.k;

/* JADX INFO: compiled from: InvalidationTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 !2\u00020\u0001:\u00018Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0004\u0012\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u001b\u0010\u001aJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J9\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070'2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u000bH\u0000¢\u0006\u0004\b(\u0010)J1\u0010+\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00020$0*2\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\tH\u0000¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b/\u0010.J\u0010\u00100\u001a\u00020\u000fH\u0080@¢\u0006\u0004\b0\u0010\u001dJ/\u00104\u001a\u00020\u000f2\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f012\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f01H\u0000¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000fH\u0000¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R&\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\u0004\u0012\u00020\u000f0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R \u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010;R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u00060Nj\u0002`O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010PR(\u0010X\u001a\b\u0012\u0004\u0012\u00020\u000b018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010W¨\u0006Y"}, d2 = {"Lu9/i0;", "", "Lu9/t;", "database", "", "", "shadowTablesMap", "", "viewTables", "", "tableNames", "", "useTempTable", "Lkotlin/Function1;", "", "Ll30/j0;", "onInvalidatedTablesIds", "<init>", "(Lu9/t;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;ZLz30/l;)V", "names", "t", "([Ljava/lang/String;)[Ljava/lang/String;", "Lu9/m;", "connection", "tableId", "v", "(Lu9/m;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", "n", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "(Lu9/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lfa/b;", "l", "(Lfa/b;)V", "resolvedTableNames", "", "tableIds", "emitInitialState", "Li70/g;", "m", "([Ljava/lang/String;[IZ)Li70/g;", "Ll30/s;", "y", "([Ljava/lang/String;)Ll30/s;", "p", "([I)Z", "q", "x", "Lkotlin/Function0;", "onRefreshScheduled", "onRefreshCompleted", "r", "(Lz30/a;Lz30/a;)V", "s", "()V", "a", "Lu9/t;", "b", "Ljava/util/Map;", "c", "d", "Z", "e", "Lz30/l;", "f", "tableIdLookup", "g", "[Ljava/lang/String;", "tablesNames", "Lu9/k;", "h", "Lu9/k;", "observedTableStates", "Lu9/l;", "i", "Lu9/l;", "observedTableVersions", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/room/concurrent/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pendingRefresh", "k", "Lz30/a;", "getOnAllowRefresh$room_runtime_release", "()Lz30/a;", "u", "(Lz30/a;)V", "onAllowRefresh", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String[] f75431m = {"INSERT", "UPDATE", "DELETE"};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final t database;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Map<String, String> shadowTablesMap;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Map<String, Set<String>> viewTables;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean useTempTable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Set<Integer>, j0> onInvalidatedTablesIds;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Map<String, Integer> tableIdLookup;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String[] tablesNames;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final k observedTableStates;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final l observedTableVersions;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean pendingRefresh;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private z30.a<Boolean> onAllowRefresh;

    /* JADX INFO: renamed from: u9.i0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"Lu9/i0$a;", "", "<init>", "()V", "", "tableName", "triggerType", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "TRIGGERS", "[Ljava/lang/String;", "UPDATE_TABLE_NAME", "Ljava/lang/String;", "TABLE_ID_COLUMN_NAME", "INVALIDATED_COLUMN_NAME", "CREATE_TRACKING_TABLE_SQL", "DROP_TRACKING_TABLE_SQL", "SELECT_UPDATED_TABLES_SQL", "RESET_UPDATED_TABLES_SQL", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String tableName, String triggerType) {
            return "room_table_modification_trigger_" + tableName + '_' + triggerType;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {440, 448}, m = "checkInvalidatedTables")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f75443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f75444b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f75446d;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f75444b = obj;
            this.f75446d |= Integer.MIN_VALUE;
            return i0.this.j(null, this);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1", f = "InvalidationTracker.kt", l = {233, 233, 237}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Li70/h;", "", "", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<i70.h<? super Set<? extends String>>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f75448b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int[] f75450d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f75451e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String[] f75452f;

        /* JADX INFO: compiled from: InvalidationTracker.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1", f = "InvalidationTracker.kt", l = {233}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f75453a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i0 f75454b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(i0 i0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f75454b = i0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f75454b, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f75453a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i0 i0Var = this.f75454b;
                    this.f75453a = 1;
                    if (i0Var.x(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                return j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: InvalidationTracker.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n0<int[]> f75455a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f75456b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i70.h<Set<String>> f75457c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String[] f75458d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int[] f75459e;

            /* JADX INFO: compiled from: InvalidationTracker.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2", f = "InvalidationTracker.kt", l = {241, 250}, m = "emit")
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f75460a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f75461b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                /* synthetic */ Object f75462c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ b<T> f75463d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                int f75464e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                a(b<? super T> bVar, Continuation<? super a> continuation) {
                    super(continuation);
                    this.f75463d = bVar;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f75462c = obj;
                    this.f75464e |= Integer.MIN_VALUE;
                    return this.f75463d.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            b(n0<int[]> n0Var, boolean z11, i70.h<? super Set<String>> hVar, String[] strArr, int[] iArr) {
                this.f75455a = n0Var;
                this.f75456b = z11;
                this.f75457c = hVar;
                this.f75458d = strArr;
                this.f75459e = iArr;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
            
                if (r14.emit(r2, r0) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x00a5, code lost:
            
                if (r14.emit(r2, r0) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x00a7, code lost:
            
                return r1;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(int[] r13, kotlin.coroutines.Continuation<? super l30.j0> r14) {
                /*
                    r12 = this;
                    boolean r0 = r14 instanceof u9.i0.c.b.a
                    if (r0 == 0) goto L13
                    r0 = r14
                    u9.i0$c$b$a r0 = (u9.i0.c.b.a) r0
                    int r1 = r0.f75464e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f75464e = r1
                    goto L18
                L13:
                    u9.i0$c$b$a r0 = new u9.i0$c$b$a
                    r0.<init>(r12, r14)
                L18:
                    java.lang.Object r14 = r0.f75462c
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f75464e
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3e
                    if (r2 == r4) goto L31
                    if (r2 != r3) goto L29
                    goto L31
                L29:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r14)
                    throw r13
                L31:
                    java.lang.Object r13 = r0.f75461b
                    int[] r13 = (int[]) r13
                    java.lang.Object r0 = r0.f75460a
                    u9.i0$c$b r0 = (u9.i0.c.b) r0
                    l30.v.b(r14)
                    goto La9
                L3e:
                    l30.v.b(r14)
                    kotlin.jvm.internal.n0<int[]> r14 = r12.f75455a
                    T r2 = r14.f45123a
                    if (r2 != 0) goto L60
                    boolean r14 = r12.f75456b
                    if (r14 == 0) goto La8
                    i70.h<java.util.Set<java.lang.String>> r14 = r12.f75457c
                    java.lang.String[] r2 = r12.f75458d
                    java.util.Set r2 = kotlin.collections.n.u1(r2)
                    r0.f75460a = r12
                    r0.f75461b = r13
                    r0.f75464e = r4
                    java.lang.Object r14 = r14.emit(r2, r0)
                    if (r14 != r1) goto La8
                    goto La7
                L60:
                    java.lang.String[] r2 = r12.f75458d
                    int[] r4 = r12.f75459e
                    java.util.ArrayList r5 = new java.util.ArrayList
                    r5.<init>()
                    int r6 = r2.length
                    r7 = 0
                    r8 = r7
                L6c:
                    if (r7 >= r6) goto L8f
                    r9 = r2[r7]
                    int r10 = r8 + 1
                    T r11 = r14.f45123a
                    if (r11 == 0) goto L87
                    int[] r11 = (int[]) r11
                    r8 = r4[r8]
                    r11 = r11[r8]
                    r8 = r13[r8]
                    if (r11 == r8) goto L83
                    r5.add(r9)
                L83:
                    int r7 = r7 + 1
                    r8 = r10
                    goto L6c
                L87:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r14 = "Required value was null."
                    r13.<init>(r14)
                    throw r13
                L8f:
                    boolean r14 = r5.isEmpty()
                    if (r14 != 0) goto La8
                    i70.h<java.util.Set<java.lang.String>> r14 = r12.f75457c
                    java.util.Set r2 = kotlin.collections.u.p1(r5)
                    r0.f75460a = r12
                    r0.f75461b = r13
                    r0.f75464e = r3
                    java.lang.Object r14 = r14.emit(r2, r0)
                    if (r14 != r1) goto La8
                La7:
                    return r1
                La8:
                    r0 = r12
                La9:
                    kotlin.jvm.internal.n0<int[]> r14 = r0.f75455a
                    r14.f45123a = r13
                    l30.j0 r13 = l30.j0.f45804a
                    return r13
                */
                throw new UnsupportedOperationException("Method not decompiled: u9.i0.c.b.emit(int[], kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int[] iArr, boolean z11, String[] strArr, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f75450d = iArr;
            this.f75451e = z11;
            this.f75452f = strArr;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = i0.this.new c(this.f75450d, this.f75451e, this.f75452f, continuation);
            cVar.f75448b = obj;
            return cVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(i70.h<? super Set<String>> hVar, Continuation<? super j0> continuation) {
            return ((c) create(hVar, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
        
            if (f70.i.g((p30.h) r12, r5, r11) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
        
            if (r12.a(r4, r11) != r0) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r11.f75447a
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L33
                if (r1 == r5) goto L2b
                if (r1 == r4) goto L23
                if (r1 == r3) goto L1a
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1a:
                l30.v.b(r12)     // Catch: java.lang.Throwable -> L1f
                goto L95
            L1f:
                r0 = move-exception
                r12 = r0
                goto L9b
            L23:
                java.lang.Object r1 = r11.f75448b
                i70.h r1 = (i70.h) r1
                l30.v.b(r12)
                goto L71
            L2b:
                java.lang.Object r1 = r11.f75448b
                i70.h r1 = (i70.h) r1
                l30.v.b(r12)
                goto L5d
            L33:
                l30.v.b(r12)
                java.lang.Object r12 = r11.f75448b
                i70.h r12 = (i70.h) r12
                u9.i0 r1 = u9.i0.this
                u9.k r1 = u9.i0.e(r1)
                int[] r6 = r11.f75450d
                boolean r1 = r1.c(r6)
                if (r1 == 0) goto L73
                u9.i0 r1 = u9.i0.this
                u9.t r1 = u9.i0.d(r1)
                r11.f75448b = r12
                r11.f75447a = r5
                r5 = 0
                java.lang.Object r1 = aa.a.b(r1, r5, r11)
                if (r1 != r0) goto L5a
                goto L94
            L5a:
                r10 = r1
                r1 = r12
                r12 = r10
            L5d:
                p30.h r12 = (p30.h) r12
                u9.i0$c$a r5 = new u9.i0$c$a
                u9.i0 r6 = u9.i0.this
                r5.<init>(r6, r2)
                r11.f75448b = r1
                r11.f75447a = r4
                java.lang.Object r12 = f70.i.g(r12, r5, r11)
                if (r12 != r0) goto L71
                goto L94
            L71:
                r7 = r1
                goto L74
            L73:
                r7 = r12
            L74:
                kotlin.jvm.internal.n0 r5 = new kotlin.jvm.internal.n0     // Catch: java.lang.Throwable -> L1f
                r5.<init>()     // Catch: java.lang.Throwable -> L1f
                u9.i0 r12 = u9.i0.this     // Catch: java.lang.Throwable -> L1f
                u9.l r12 = u9.i0.f(r12)     // Catch: java.lang.Throwable -> L1f
                u9.i0$c$b r4 = new u9.i0$c$b     // Catch: java.lang.Throwable -> L1f
                boolean r6 = r11.f75451e     // Catch: java.lang.Throwable -> L1f
                java.lang.String[] r8 = r11.f75452f     // Catch: java.lang.Throwable -> L1f
                int[] r9 = r11.f75450d     // Catch: java.lang.Throwable -> L1f
                r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L1f
                r11.f75448b = r2     // Catch: java.lang.Throwable -> L1f
                r11.f75447a = r3     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r12 = r12.a(r4, r11)     // Catch: java.lang.Throwable -> L1f
                if (r12 != r0) goto L95
            L94:
                return r0
            L95:
                kotlin.KotlinNothingValueException r12 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L1f
                r12.<init>()     // Catch: java.lang.Throwable -> L1f
                throw r12     // Catch: java.lang.Throwable -> L1f
            L9b:
                u9.i0 r0 = u9.i0.this
                u9.k r0 = u9.i0.e(r0)
                int[] r1 = r11.f75450d
                r0.d(r1)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: u9.i0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(i70.h<? super Set<? extends String>> hVar, Continuation<? super j0> continuation) {
            return invoke2((i70.h<? super Set<String>>) hVar, continuation);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {412}, m = "notifyInvalidation")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f75465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f75466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f75467c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f75469e;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f75467c = obj;
            this.f75469e |= Integer.MIN_VALUE;
            return i0.this.n(this);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1", f = "InvalidationTracker.kt", l = {413, 420}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lu9/d0;", "connection", "", "", "<anonymous>", "(Lu9/d0;)Ljava/util/Set;"}, k = 3, mv = {2, 0, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<d0, Continuation<? super Set<? extends Integer>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f75471b;

        /* JADX INFO: compiled from: InvalidationTracker.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$1", f = "InvalidationTracker.kt", l = {421}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu9/c0;", "", "", "<anonymous>", "(Lu9/c0;)Ljava/util/Set;"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<c0<Set<? extends Integer>>, Continuation<? super Set<? extends Integer>>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f75473a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f75474b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i0 f75475c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(i0 i0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f75475c = i0Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(c0<Set<Integer>> c0Var, Continuation<? super Set<Integer>> continuation) {
                return ((a) create(c0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f75475c, continuation);
                aVar.f75474b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f75473a;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                    return obj;
                }
                l30.v.b(obj);
                c0 c0Var = (c0) this.f75474b;
                i0 i0Var = this.f75475c;
                this.f75473a = 1;
                Object objJ = i0Var.j(c0Var, this);
                return objJ == objF ? objF : objJ;
            }
        }

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(d0 d0Var, Continuation<? super Set<Integer>> continuation) {
            return ((e) create(d0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = i0.this.new e(continuation);
            eVar.f75471b = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
        
            if (r7 == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r6.f75470a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r7)     // Catch: android.database.SQLException -> L5a
                goto L57
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.f75471b
                u9.d0 r1 = (u9.d0) r1
                l30.v.b(r7)
                goto L35
            L22:
                l30.v.b(r7)
                java.lang.Object r7 = r6.f75471b
                r1 = r7
                u9.d0 r1 = (u9.d0) r1
                r6.f75471b = r1
                r6.f75470a = r3
                java.lang.Object r7 = r1.c(r6)
                if (r7 != r0) goto L35
                goto L56
            L35:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L42
                java.util.Set r7 = kotlin.collections.a1.d()
                return r7
            L42:
                u9.d0$a r7 = u9.d0.a.IMMEDIATE     // Catch: android.database.SQLException -> L5a
                u9.i0$e$a r3 = new u9.i0$e$a     // Catch: android.database.SQLException -> L5a
                u9.i0 r4 = u9.i0.this     // Catch: android.database.SQLException -> L5a
                r5 = 0
                r3.<init>(r4, r5)     // Catch: android.database.SQLException -> L5a
                r6.f75471b = r5     // Catch: android.database.SQLException -> L5a
                r6.f75470a = r2     // Catch: android.database.SQLException -> L5a
                java.lang.Object r7 = r1.a(r7, r3, r6)     // Catch: android.database.SQLException -> L5a
                if (r7 != r0) goto L57
            L56:
                return r0
            L57:
                java.util.Set r7 = (java.util.Set) r7     // Catch: android.database.SQLException -> L5a
                return r7
            L5a:
                java.util.Set r7 = kotlin.collections.a1.d()
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: u9.i0.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.TriggerBasedInvalidationTracker$refreshInvalidationAsync$3", f = "InvalidationTracker.kt", l = {389}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75476a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f75478c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(z30.a<j0> aVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f75478c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return i0.this.new f(this.f75478c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f75476a;
            try {
                if (i11 == 0) {
                    l30.v.b(obj);
                    i0 i0Var = i0.this;
                    this.f75476a = 1;
                    obj = i0Var.n(this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l30.v.b(obj);
                }
                this.f75478c.invoke();
                return j0.f45804a;
            } catch (Throwable th2) {
                this.f75478c.invoke();
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {323, 328}, m = "startTrackingTable")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f75479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f75480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f75481c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f75482d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f75483e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f75484f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f75485g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f75486h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f75488j;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f75486h = obj;
            this.f75488j |= Integer.MIN_VALUE;
            return i0.this.v(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {342}, m = "stopTrackingTable")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f75489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f75490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f75491c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f75492d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f75493e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f75494f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f75496h;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f75494f = obj;
            this.f75496h |= Integer.MIN_VALUE;
            return i0.this.w(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {300}, m = "syncTriggers$room_runtime_release")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f75497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f75498b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f75500d;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f75498b = obj;
            this.f75500d |= Integer.MIN_VALUE;
            return i0.this.x(this);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1", f = "InvalidationTracker.kt", l = {301, 309}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu9/d0;", "connection", "Ll30/j0;", "<anonymous>", "(Lu9/d0;)V"}, k = 3, mv = {2, 0, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<d0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f75502b;

        /* JADX INFO: compiled from: InvalidationTracker.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1", f = "InvalidationTracker.kt", l = {313, 314}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu9/c0;", "Ll30/j0;", "<anonymous>", "(Lu9/c0;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<c0<j0>, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f75504a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f75505b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f75506c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f75507d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f75508e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f75509f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int f75510g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ k.a[] f75511h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ i0 f75512i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ d0 f75513j;

            /* JADX INFO: renamed from: u9.i0$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: InvalidationTracker.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public /* synthetic */ class C1131a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f75514a;

                static {
                    int[] iArr = new int[k.a.values().length];
                    try {
                        iArr[k.a.NO_OP.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[k.a.ADD.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[k.a.REMOVE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f75514a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k.a[] aVarArr, i0 i0Var, d0 d0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f75511h = aVarArr;
                this.f75512i = i0Var;
                this.f75513j = d0Var;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(c0<j0> c0Var, Continuation<? super j0> continuation) {
                return ((a) create(c0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f75511h, this.f75512i, this.f75513j, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:24:0x0083, code lost:
            
                if (r7.v(r12, r6, r11) == r0) goto L25;
             */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
            
                r6 = r12;
                r5 = r9;
             */
            /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0086 -> B:27:0x0087). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r11.f75510g
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L2c
                    if (r1 == r3) goto Le
                    if (r1 != r2) goto L24
                Le:
                    int r1 = r11.f75509f
                    int r4 = r11.f75508e
                    int r5 = r11.f75507d
                    java.lang.Object r6 = r11.f75506c
                    u9.d0 r6 = (u9.d0) r6
                    java.lang.Object r7 = r11.f75505b
                    u9.i0 r7 = (u9.i0) r7
                    java.lang.Object r8 = r11.f75504a
                    u9.k$a[] r8 = (u9.k.a[]) r8
                    l30.v.b(r12)
                    goto L68
                L24:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r0)
                    throw r12
                L2c:
                    l30.v.b(r12)
                    u9.k$a[] r12 = r11.f75511h
                    u9.i0 r1 = r11.f75512i
                    u9.d0 r4 = r11.f75513j
                    int r5 = r12.length
                    r6 = 0
                    r8 = r12
                    r7 = r1
                    r12 = r4
                    r1 = r5
                    r4 = r6
                L3c:
                    if (r4 >= r1) goto L89
                    r5 = r8[r4]
                    int r9 = r6 + 1
                    int[] r10 = u9.i0.j.a.C1131a.f75514a
                    int r5 = r5.ordinal()
                    r5 = r10[r5]
                    if (r5 == r3) goto L86
                    if (r5 == r2) goto L71
                    r10 = 3
                    if (r5 != r10) goto L6b
                    r11.f75504a = r8
                    r11.f75505b = r7
                    r11.f75506c = r12
                    r11.f75507d = r9
                    r11.f75508e = r4
                    r11.f75509f = r1
                    r11.f75510g = r2
                    java.lang.Object r5 = u9.i0.i(r7, r12, r6, r11)
                    if (r5 != r0) goto L66
                    goto L85
                L66:
                    r6 = r12
                    r5 = r9
                L68:
                    r12 = r6
                    r6 = r5
                    goto L87
                L6b:
                    kotlin.NoWhenBranchMatchedException r12 = new kotlin.NoWhenBranchMatchedException
                    r12.<init>()
                    throw r12
                L71:
                    r11.f75504a = r8
                    r11.f75505b = r7
                    r11.f75506c = r12
                    r11.f75507d = r9
                    r11.f75508e = r4
                    r11.f75509f = r1
                    r11.f75510g = r3
                    java.lang.Object r5 = u9.i0.h(r7, r12, r6, r11)
                    if (r5 != r0) goto L66
                L85:
                    return r0
                L86:
                    r6 = r9
                L87:
                    int r4 = r4 + r3
                    goto L3c
                L89:
                    l30.j0 r12 = l30.j0.f45804a
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: u9.i0.j.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(d0 d0Var, Continuation<? super j0> continuation) {
            return ((j) create(d0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            j jVar = i0.this.new j(continuation);
            jVar.f75502b = obj;
            return jVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
        
            if (r1.a(r3, r4, r7) == r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r7.f75501a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r8)
                goto L61
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                java.lang.Object r1 = r7.f75502b
                u9.d0 r1 = (u9.d0) r1
                l30.v.b(r8)
                goto L35
            L22:
                l30.v.b(r8)
                java.lang.Object r8 = r7.f75502b
                r1 = r8
                u9.d0 r1 = (u9.d0) r1
                r7.f75502b = r1
                r7.f75501a = r3
                java.lang.Object r8 = r1.c(r7)
                if (r8 != r0) goto L35
                goto L60
            L35:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 == 0) goto L40
                l30.j0 r8 = l30.j0.f45804a
                return r8
            L40:
                u9.i0 r8 = u9.i0.this
                u9.k r8 = u9.i0.e(r8)
                u9.k$a[] r8 = r8.b()
                if (r8 == 0) goto L61
                u9.d0$a r3 = u9.d0.a.IMMEDIATE
                u9.i0$j$a r4 = new u9.i0$j$a
                u9.i0 r5 = u9.i0.this
                r6 = 0
                r4.<init>(r8, r5, r1, r6)
                r7.f75502b = r6
                r7.f75501a = r2
                java.lang.Object r8 = r1.a(r3, r4, r7)
                if (r8 != r0) goto L61
            L60:
                return r0
            L61:
                l30.j0 r8 = l30.j0.f45804a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: u9.i0.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i0(t database, Map<String, String> shadowTablesMap, Map<String, ? extends Set<String>> viewTables, String[] tableNames, boolean z11, z30.l<? super Set<Integer>, j0> onInvalidatedTablesIds) {
        String lowerCase;
        kotlin.jvm.internal.s.i(database, "database");
        kotlin.jvm.internal.s.i(shadowTablesMap, "shadowTablesMap");
        kotlin.jvm.internal.s.i(viewTables, "viewTables");
        kotlin.jvm.internal.s.i(tableNames, "tableNames");
        kotlin.jvm.internal.s.i(onInvalidatedTablesIds, "onInvalidatedTablesIds");
        this.database = database;
        this.shadowTablesMap = shadowTablesMap;
        this.viewTables = viewTables;
        this.useTempTable = z11;
        this.onInvalidatedTablesIds = onInvalidatedTablesIds;
        this.pendingRefresh = new AtomicBoolean(false);
        this.onAllowRefresh = new z30.a() { // from class: u9.h0
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(i0.o());
            }
        };
        this.tableIdLookup = new LinkedHashMap();
        int length = tableNames.length;
        String[] strArr = new String[length];
        for (int i11 = 0; i11 < length; i11++) {
            String str = tableNames[i11];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            kotlin.jvm.internal.s.h(lowerCase2, "toLowerCase(...)");
            this.tableIdLookup.put(lowerCase2, Integer.valueOf(i11));
            String str2 = this.shadowTablesMap.get(tableNames[i11]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                kotlin.jvm.internal.s.h(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr[i11] = lowerCase2;
        }
        this.tablesNames = strArr;
        for (Map.Entry<String, String> entry : this.shadowTablesMap.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = value.toLowerCase(locale2);
            kotlin.jvm.internal.s.h(lowerCase3, "toLowerCase(...)");
            if (this.tableIdLookup.containsKey(lowerCase3)) {
                String lowerCase4 = entry.getKey().toLowerCase(locale2);
                kotlin.jvm.internal.s.h(lowerCase4, "toLowerCase(...)");
                Map<String, Integer> map = this.tableIdLookup;
                map.put(lowerCase4, (Integer) r0.j(map, lowerCase3));
            }
        }
        this.observedTableStates = new k(this.tablesNames.length);
        this.observedTableVersions = new l(this.tablesNames.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(u9.m r6, kotlin.coroutines.Continuation<? super java.util.Set<java.lang.Integer>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof u9.i0.b
            if (r0 == 0) goto L13
            r0 = r7
            u9.i0$b r0 = (u9.i0.b) r0
            int r1 = r0.f75446d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f75446d = r1
            goto L18
        L13:
            u9.i0$b r0 = new u9.i0$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f75444b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f75446d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.f75443a
            java.util.Set r6 = (java.util.Set) r6
            l30.v.b(r7)
            return r6
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            java.lang.Object r6 = r0.f75443a
            u9.m r6 = (u9.m) r6
            l30.v.b(r7)
            goto L55
        L40:
            l30.v.b(r7)
            u9.g0 r7 = new u9.g0
            r7.<init>()
            r0.f75443a = r6
            r0.f75446d = r4
            java.lang.String r2 = "SELECT * FROM room_table_modification_log WHERE invalidated = 1"
            java.lang.Object r7 = r6.b(r2, r7, r0)
            if (r7 != r1) goto L55
            goto L6c
        L55:
            java.util.Set r7 = (java.util.Set) r7
            r2 = r7
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L6d
            r0.f75443a = r7
            r0.f75446d = r3
            java.lang.String r2 = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1"
            java.lang.Object r6 = u9.f0.b(r6, r2, r0)
            if (r6 != r1) goto L6d
        L6c:
            return r1
        L6d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: u9.i0.j(u9.m, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set k(fa.d statement) {
        kotlin.jvm.internal.s.i(statement, "statement");
        Set setB = a1.b();
        while (statement.K1()) {
            setB.add(Integer.valueOf((int) statement.getLong(0)));
        }
        return a1.a(setB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(kotlin.coroutines.Continuation<? super java.util.Set<java.lang.Integer>> r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof u9.i0.d
            if (r0 == 0) goto L13
            r0 = r8
            u9.i0$d r0 = (u9.i0.d) r0
            int r1 = r0.f75469e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f75469e = r1
            goto L18
        L13:
            u9.i0$d r0 = new u9.i0$d
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f75467c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f75469e
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r1 = r0.f75466b
            v9.a r1 = (v9.a) r1
            java.lang.Object r0 = r0.f75465a
            u9.i0 r0 = (u9.i0) r0
            l30.v.b(r8)     // Catch: java.lang.Throwable -> L31
            goto L8e
        L31:
            r8 = move-exception
            goto La7
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3c:
            l30.v.b(r8)
            u9.t r8 = r7.database
            v9.a r8 = r8.getCloseBarrier()
            boolean r2 = r8.a()
            if (r2 == 0) goto Lab
            java.util.concurrent.atomic.AtomicBoolean r2 = r7.pendingRefresh     // Catch: java.lang.Throwable -> L5c
            r4 = 0
            boolean r2 = r2.compareAndSet(r3, r4)     // Catch: java.lang.Throwable -> L5c
            if (r2 != 0) goto L60
            java.util.Set r0 = kotlin.collections.a1.d()     // Catch: java.lang.Throwable -> L5c
            r8.c()
            return r0
        L5c:
            r0 = move-exception
            r1 = r8
            r8 = r0
            goto La7
        L60:
            z30.a<java.lang.Boolean> r2 = r7.onAllowRefresh     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r2 = r2.invoke()     // Catch: java.lang.Throwable -> L5c
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L5c
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> L5c
            if (r2 != 0) goto L76
            java.util.Set r0 = kotlin.collections.a1.d()     // Catch: java.lang.Throwable -> L5c
            r8.c()
            return r0
        L76:
            u9.t r2 = r7.database     // Catch: java.lang.Throwable -> L5c
            u9.i0$e r5 = new u9.i0$e     // Catch: java.lang.Throwable -> L5c
            r6 = 0
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L5c
            r0.f75465a = r7     // Catch: java.lang.Throwable -> L5c
            r0.f75466b = r8     // Catch: java.lang.Throwable -> L5c
            r0.f75469e = r3     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r0 = r2.Q(r4, r5, r0)     // Catch: java.lang.Throwable -> L5c
            if (r0 != r1) goto L8b
            return r1
        L8b:
            r1 = r8
            r8 = r0
            r0 = r7
        L8e:
            java.util.Set r8 = (java.util.Set) r8     // Catch: java.lang.Throwable -> L31
            r2 = r8
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L31
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L31
            if (r2 != 0) goto La3
            u9.l r2 = r0.observedTableVersions     // Catch: java.lang.Throwable -> L31
            r2.b(r8)     // Catch: java.lang.Throwable -> L31
            z30.l<java.util.Set<java.lang.Integer>, l30.j0> r0 = r0.onInvalidatedTablesIds     // Catch: java.lang.Throwable -> L31
            r0.invoke(r8)     // Catch: java.lang.Throwable -> L31
        La3:
            r1.c()
            return r8
        La7:
            r1.c()
            throw r8
        Lab:
            java.util.Set r8 = kotlin.collections.a1.d()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: u9.i0.n(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o() {
        return true;
    }

    private final String[] t(String[] names) {
        Set setB = a1.b();
        for (String str : names) {
            Map<String, Set<String>> map = this.viewTables;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.s.h(lowerCase, "toLowerCase(...)");
            Set<String> set = map.get(lowerCase);
            if (set != null) {
                setB.addAll(set);
            } else {
                setB.add(str);
            }
        }
        return (String[]) a1.a(setB).toArray(new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ff, code lost:
    
        if (u9.f0.b(r11, r3, r4) == r5) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00ff -> B:29:0x0102). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(u9.m r18, int r19, kotlin.coroutines.Continuation<? super l30.j0> r20) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u9.i0.v(u9.m, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0085 -> B:20:0x0087). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object w(u9.m r10, int r11, kotlin.coroutines.Continuation<? super l30.j0> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof u9.i0.h
            if (r0 == 0) goto L13
            r0 = r12
            u9.i0$h r0 = (u9.i0.h) r0
            int r1 = r0.f75496h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f75496h = r1
            goto L18
        L13:
            u9.i0$h r0 = new u9.i0$h
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f75494f
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f75496h
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            int r10 = r0.f75493e
            int r11 = r0.f75492d
            java.lang.Object r2 = r0.f75491c
            java.lang.String[] r2 = (java.lang.String[]) r2
            java.lang.Object r4 = r0.f75490b
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r0.f75489a
            u9.m r5 = (u9.m) r5
            l30.v.b(r12)
            r12 = r4
            goto L87
        L3a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L42:
            l30.v.b(r12)
            java.lang.String[] r12 = r9.tablesNames
            r11 = r12[r11]
            java.lang.String[] r12 = u9.i0.f75431m
            int r2 = r12.length
            r4 = 0
            r8 = r11
            r11 = r10
            r10 = r2
            r2 = r12
            r12 = r8
        L52:
            if (r4 >= r10) goto L8b
            r5 = r2[r4]
            u9.i0$a r6 = u9.i0.INSTANCE
            java.lang.String r5 = u9.i0.Companion.a(r6, r12, r5)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "DROP TRIGGER IF EXISTS `"
            r6.append(r7)
            r6.append(r5)
            r5 = 96
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r0.f75489a = r11
            r0.f75490b = r12
            r0.f75491c = r2
            r0.f75492d = r4
            r0.f75493e = r10
            r0.f75496h = r3
            java.lang.Object r5 = u9.f0.b(r11, r5, r0)
            if (r5 != r1) goto L85
            return r1
        L85:
            r5 = r11
            r11 = r4
        L87:
            int r4 = r11 + 1
            r11 = r5
            goto L52
        L8b:
            l30.j0 r10 = l30.j0.f45804a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: u9.i0.w(u9.m, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void l(fa.b connection) throws Exception {
        kotlin.jvm.internal.s.i(connection, "connection");
        fa.d dVarP1 = connection.P1("PRAGMA query_only");
        try {
            dVarP1.K1();
            boolean z11 = dVarP1.getBoolean(0);
            x30.a.a(dVarP1, null);
            if (z11) {
                return;
            }
            fa.a.a(connection, "PRAGMA temp_store = MEMORY");
            fa.a.a(connection, "PRAGMA recursive_triggers = 1");
            fa.a.a(connection, "DROP TABLE IF EXISTS room_table_modification_log");
            if (this.useTempTable) {
                fa.a.a(connection, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            } else {
                fa.a.a(connection, x60.r.P("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", "", false, 4, null));
            }
            this.observedTableStates.a();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                x30.a.a(dVarP1, th2);
                throw th3;
            }
        }
    }

    public final i70.g<Set<String>> m(String[] resolvedTableNames, int[] tableIds, boolean emitInitialState) {
        kotlin.jvm.internal.s.i(resolvedTableNames, "resolvedTableNames");
        kotlin.jvm.internal.s.i(tableIds, "tableIds");
        return i70.i.F(new c(tableIds, emitInitialState, resolvedTableNames, null));
    }

    public final boolean p(int[] tableIds) {
        kotlin.jvm.internal.s.i(tableIds, "tableIds");
        return this.observedTableStates.c(tableIds);
    }

    public final boolean q(int[] tableIds) {
        kotlin.jvm.internal.s.i(tableIds, "tableIds");
        return this.observedTableStates.d(tableIds);
    }

    public final void r(z30.a<j0> onRefreshScheduled, z30.a<j0> onRefreshCompleted) {
        kotlin.jvm.internal.s.i(onRefreshScheduled, "onRefreshScheduled");
        kotlin.jvm.internal.s.i(onRefreshCompleted, "onRefreshCompleted");
        if (this.pendingRefresh.compareAndSet(false, true)) {
            onRefreshScheduled.invoke();
            f70.k.d(this.database.t(), new CoroutineName("Room Invalidation Tracker Refresh"), null, new f(onRefreshCompleted, null), 2, null);
        }
    }

    public final void s() {
        this.observedTableStates.e();
    }

    public final void u(z30.a<Boolean> aVar) {
        kotlin.jvm.internal.s.i(aVar, "<set-?>");
        this.onAllowRefresh = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(kotlin.coroutines.Continuation<? super l30.j0> r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof u9.i0.i
            if (r0 == 0) goto L13
            r0 = r8
            u9.i0$i r0 = (u9.i0.i) r0
            int r1 = r0.f75500d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f75500d = r1
            goto L18
        L13:
            u9.i0$i r0 = new u9.i0$i
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f75498b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f75500d
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r0 = r0.f75497a
            v9.a r0 = (v9.a) r0
            l30.v.b(r8)     // Catch: java.lang.Throwable -> L2d
            goto L5b
        L2d:
            r8 = move-exception
            goto L63
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L37:
            l30.v.b(r8)
            u9.t r8 = r7.database
            v9.a r8 = r8.getCloseBarrier()
            boolean r2 = r8.a()
            if (r2 == 0) goto L67
            u9.t r2 = r7.database     // Catch: java.lang.Throwable -> L5f
            u9.i0$j r4 = new u9.i0$j     // Catch: java.lang.Throwable -> L5f
            r5 = 0
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L5f
            r0.f75497a = r8     // Catch: java.lang.Throwable -> L5f
            r0.f75500d = r3     // Catch: java.lang.Throwable -> L5f
            r3 = 0
            java.lang.Object r0 = r2.Q(r3, r4, r0)     // Catch: java.lang.Throwable -> L5f
            if (r0 != r1) goto L5a
            return r1
        L5a:
            r0 = r8
        L5b:
            r0.c()
            goto L67
        L5f:
            r0 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
        L63:
            r0.c()
            throw r8
        L67:
            l30.j0 r8 = l30.j0.f45804a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: u9.i0.x(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final l30.s<String[], int[]> y(String[] names) {
        kotlin.jvm.internal.s.i(names, "names");
        String[] strArrT = t(names);
        int length = strArrT.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            String str = strArrT[i11];
            Map<String, Integer> map = this.tableIdLookup;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.s.h(lowerCase, "toLowerCase(...)");
            Integer num = map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
            iArr[i11] = num.intValue();
        }
        return l30.z.a(strArrT, iArr);
    }
}
