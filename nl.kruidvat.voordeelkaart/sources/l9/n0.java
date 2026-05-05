package l9;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l9.f0;
import l9.n0;

/* JADX INFO: compiled from: PagingData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 \u001a*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u0013BE\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010R&\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001c¨\u0006\u001d"}, d2 = {"Ll9/n0;", "", "T", "Li70/g;", "Ll9/f0;", "flow", "Ll9/j1;", "uiReceiver", "Ll9/t;", "hintReceiver", "Lkotlin/Function0;", "Ll9/f0$b;", "cachedPageEvent", "<init>", "(Li70/g;Ll9/j1;Ll9/t;Lz30/a;)V", "c", "()Ll9/f0$b;", "a", "Li70/g;", "d", "()Li70/g;", "b", "Ll9/j1;", "f", "()Ll9/j1;", "Ll9/t;", "e", "()Ll9/t;", "Lz30/a;", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n0<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final j1 f46892f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final t f46893g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i70.g<f0<T>> flow;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final j1 uiReceiver;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final t hintReceiver;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final z30.a<f0.b<T>> cachedPageEvent;

    /* JADX INFO: compiled from: PagingData.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f46898a = new a();

        a() {
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: PagingData.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"l9/n0$b", "Ll9/t;", "Ll9/l1;", "viewportHint", "Ll30/j0;", "a", "(Ll9/l1;)V", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements t {
        b() {
        }

        @Override // l9.t
        public void a(l1 viewportHint) {
            kotlin.jvm.internal.s.i(viewportHint, "viewportHint");
        }
    }

    /* JADX INFO: renamed from: l9.n0$d, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PagingData.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b\"\b\b\u0001\u0010\u0004*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\t\u0010\nJU\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\b\"\b\b\u0001\u0010\u0004*\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Ll9/n0$d;", "", "<init>", "()V", "T", "Ll9/x;", "sourceLoadStates", "mediatorLoadStates", "Ll9/n0;", "c", "(Ll9/x;Ll9/x;)Ll9/n0;", "", "data", "", "placeholdersBefore", "placeholdersAfter", "f", "(Ljava/util/List;Ll9/x;Ll9/x;II)Ll9/n0;", "Ll9/j1;", "NOOP_UI_RECEIVER", "Ll9/j1;", "j", "()Ll9/j1;", "Ll9/t;", "NOOP_HINT_RECEIVER", "Ll9/t;", "i", "()Ll9/t;", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ n0 d(Companion companion, LoadStates loadStates, LoadStates loadStates2, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                loadStates2 = null;
            }
            return companion.c(loadStates, loadStates2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final f0.b e(LoadStates loadStates, LoadStates loadStates2) {
            return f0.b.INSTANCE.c(kotlin.collections.u.e(new TransformablePage(0, kotlin.collections.u.n())), 0, 0, loadStates, loadStates2);
        }

        public static /* synthetic */ n0 g(Companion companion, List list, LoadStates loadStates, LoadStates loadStates2, int i11, int i12, int i13, Object obj) {
            if ((i13 & 4) != 0) {
                loadStates2 = null;
            }
            return companion.f(list, loadStates, loadStates2, (i13 & 8) != 0 ? 0 : i11, (i13 & 16) != 0 ? 0 : i12);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final f0.b h(List list, int i11, int i12, LoadStates loadStates, LoadStates loadStates2) {
            return f0.b.INSTANCE.c(kotlin.collections.u.e(new TransformablePage(0, list)), i11, i12, loadStates, loadStates2);
        }

        public final <T> n0<T> c(final LoadStates sourceLoadStates, final LoadStates mediatorLoadStates) {
            kotlin.jvm.internal.s.i(sourceLoadStates, "sourceLoadStates");
            return new n0<>(i70.i.H(new f0.d(kotlin.collections.u.n(), sourceLoadStates, mediatorLoadStates, 0, 0, 24, null)), j(), i(), new z30.a() { // from class: l9.o0
                @Override // z30.a
                public final Object invoke() {
                    return n0.Companion.e(sourceLoadStates, mediatorLoadStates);
                }
            });
        }

        public final <T> n0<T> f(final List<? extends T> data, final LoadStates sourceLoadStates, final LoadStates mediatorLoadStates, final int placeholdersBefore, final int placeholdersAfter) {
            kotlin.jvm.internal.s.i(data, "data");
            kotlin.jvm.internal.s.i(sourceLoadStates, "sourceLoadStates");
            return new n0<>(i70.i.H(new f0.d(data, sourceLoadStates, mediatorLoadStates, placeholdersBefore, placeholdersAfter)), j(), i(), new z30.a() { // from class: l9.p0
                @Override // z30.a
                public final Object invoke() {
                    return n0.Companion.h(data, placeholdersBefore, placeholdersAfter, sourceLoadStates, mediatorLoadStates);
                }
            });
        }

        public final t i() {
            return n0.f46893g;
        }

        public final j1 j() {
            return n0.f46892f;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n0(i70.g<? extends f0<T>> flow, j1 uiReceiver, t hintReceiver, z30.a<f0.b<T>> cachedPageEvent) {
        kotlin.jvm.internal.s.i(flow, "flow");
        kotlin.jvm.internal.s.i(uiReceiver, "uiReceiver");
        kotlin.jvm.internal.s.i(hintReceiver, "hintReceiver");
        kotlin.jvm.internal.s.i(cachedPageEvent, "cachedPageEvent");
        this.flow = flow;
        this.uiReceiver = uiReceiver;
        this.hintReceiver = hintReceiver;
        this.cachedPageEvent = cachedPageEvent;
    }

    public final f0.b<T> c() {
        return this.cachedPageEvent.invoke();
    }

    public final i70.g<f0<T>> d() {
        return this.flow;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final t getHintReceiver() {
        return this.hintReceiver;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final j1 getUiReceiver() {
        return this.uiReceiver;
    }

    public /* synthetic */ n0(i70.g gVar, j1 j1Var, t tVar, z30.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, j1Var, tVar, (i11 & 8) != 0 ? a.f46898a : aVar);
    }

    /* JADX INFO: compiled from: PagingData.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"l9/n0$c", "Ll9/j1;", "Ll30/j0;", "a", "()V", "b", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements j1 {
        c() {
        }

        @Override // l9.j1
        public void a() {
        }

        @Override // l9.j1
        public void b() {
        }
    }
}
