package l9;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l9.f0;
import l9.l1;
import l9.w;
import l9.x0;

/* JADX INFO: compiled from: PageFetcherSnapshotState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0001(B\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0010\u0010\u000fJ-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00112\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0011H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010!\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001a2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J%\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010%2\b\u0010$\u001a\u0004\u0018\u00010#H\u0000¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R&\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00110*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R,\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00110.8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u00101R$\u00108\u001a\u00020\n2\u0006\u00103\u001a\u00020\n8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0016\u00109\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00105R\u0016\u0010:\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00105R\u0016\u0010;\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00105R\u0016\u0010<\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00105R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010>R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\n0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010>R&\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001f0A8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bB\u0010DR$\u0010J\u001a\u00020F2\u0006\u00103\u001a\u00020F8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b6\u0010G\u001a\u0004\bH\u0010IR\u0014\u0010L\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bK\u00107R$\u0010P\u001a\u00020\n2\u0006\u00103\u001a\u00020\n8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bM\u00107\"\u0004\bN\u0010OR$\u0010S\u001a\u00020\n2\u0006\u00103\u001a\u00020\n8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bQ\u00107\"\u0004\bR\u0010O¨\u0006T"}, d2 = {"Ll9/j0;", "", "Key", "Value", "Ll9/m0;", "config", "<init>", "(Ll9/m0;)V", "Ll9/y;", "loadType", "", "j", "(Ll9/y;)I", "Li70/g;", "f", "()Li70/g;", "e", "Ll9/x0$b$b;", "Ll9/f0;", "u", "(Ll9/x0$b$b;Ll9/y;)Ll9/f0;", "loadId", "page", "", "r", "(ILl9/y;Ll9/x0$b$b;)Z", "Ll9/f0$a;", "event", "Ll30/j0;", "h", "(Ll9/f0$a;)V", "Ll9/l1;", "hint", "i", "(Ll9/y;Ll9/l1;)Ll9/f0$a;", "Ll9/l1$a;", "viewportHint", "Ll9/y0;", "g", "(Ll9/l1$a;)Ll9/y0;", "a", "Ll9/m0;", "", "b", "Ljava/util/List;", "_pages", "", "c", "m", "()Ljava/util/List;", "pages", "value", "d", "I", "l", "()I", "initialPageIndex", "_placeholdersBefore", "_placeholdersAfter", "prependGenerationId", "appendGenerationId", "Lh70/g;", "Lh70/g;", "prependGenerationIdCh", "appendGenerationIdCh", "", "k", "Ljava/util/Map;", "()Ljava/util/Map;", "failedHintsByLoadType", "Ll9/e0;", "Ll9/e0;", "p", "()Ll9/e0;", "sourceLoadStates", "q", "storageCount", "o", "t", "(I)V", "placeholdersBefore", "n", "s", "placeholdersAfter", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j0<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final m0 config;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<x0.b.C0692b<Key, Value>> _pages;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<x0.b.C0692b<Key, Value>> pages;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int initialPageIndex;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int _placeholdersBefore;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int _placeholdersAfter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int prependGenerationId;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int appendGenerationId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final h70.g<Integer> prependGenerationIdCh;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final h70.g<Integer> appendGenerationIdCh;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Map<y, l1> failedHintsByLoadType;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private e0 sourceLoadStates;

    /* JADX INFO: compiled from: PageFetcherSnapshotState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Ll9/j0$a;", "", "Key", "Value", "Ll9/m0;", "config", "<init>", "(Ll9/m0;)V", "a", "Ll9/m0;", "Lo70/a;", "b", "Lo70/a;", "lock", "Ll9/j0;", "c", "Ll9/j0;", "state", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<Key, Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final m0 config;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final o70.a lock;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final j0<Key, Value> state;

        public a(m0 config) {
            kotlin.jvm.internal.s.i(config, "config");
            this.config = config;
            this.lock = o70.g.b(false, 1, null);
            this.state = new j0<>(config, null);
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshotState.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46792a;

        static {
            int[] iArr = new int[y.values().length];
            try {
                iArr[y.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f46792a = iArr;
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshotState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshotState$consumeAppendGenerationIdAsFlow$1", f = "PageFetcherSnapshotState.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Li70/h;", "", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<i70.h<? super Integer>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46793a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j0<Key, Value> f46794b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(j0<Key, Value> j0Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f46794b = j0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f46794b, continuation);
        }

        @Override // z30.p
        public final Object invoke(i70.h<? super Integer> hVar, Continuation<? super l30.j0> continuation) {
            return ((c) create(hVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f46793a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            ((j0) this.f46794b).appendGenerationIdCh.a(kotlin.coroutines.jvm.internal.b.d(((j0) this.f46794b).appendGenerationId));
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshotState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageFetcherSnapshotState$consumePrependGenerationIdAsFlow$1", f = "PageFetcherSnapshotState.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Li70/h;", "", "Ll30/j0;", "<anonymous>", "(Li70/h;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<i70.h<? super Integer>, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j0<Key, Value> f46796b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(j0<Key, Value> j0Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f46796b = j0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f46796b, continuation);
        }

        @Override // z30.p
        public final Object invoke(i70.h<? super Integer> hVar, Continuation<? super l30.j0> continuation) {
            return ((d) create(hVar, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f46795a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            ((j0) this.f46796b).prependGenerationIdCh.a(kotlin.coroutines.jvm.internal.b.d(((j0) this.f46796b).prependGenerationId));
            return l30.j0.f45804a;
        }
    }

    public /* synthetic */ j0(m0 m0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(m0Var);
    }

    public final i70.g<Integer> e() {
        return i70.i.Q(i70.i.o(this.appendGenerationIdCh), new c(this, null));
    }

    public final i70.g<Integer> f() {
        return i70.i.Q(i70.i.o(this.prependGenerationIdCh), new d(this, null));
    }

    public final PagingState<Key, Value> g(l1.a viewportHint) {
        Integer numValueOf;
        List listK1 = kotlin.collections.u.k1(this.pages);
        if (viewportHint != null) {
            int iO = o();
            int i11 = -this.initialPageIndex;
            int iP = kotlin.collections.u.p(this.pages) - this.initialPageIndex;
            int pageOffset = viewportHint.getPageOffset();
            int i12 = i11;
            while (i12 < pageOffset) {
                iO += i12 > iP ? this.config.pageSize : this.pages.get(this.initialPageIndex + i12).b().size();
                i12++;
            }
            int indexInPage = iO + viewportHint.getIndexInPage();
            if (viewportHint.getPageOffset() < i11) {
                indexInPage -= this.config.pageSize;
            }
            numValueOf = Integer.valueOf(indexInPage);
        } else {
            numValueOf = null;
        }
        return new PagingState<>(listK1, numValueOf, this.config, o());
    }

    public final void h(f0.a<Value> event) {
        kotlin.jvm.internal.s.i(event, "event");
        if (event.f() > this.pages.size()) {
            throw new IllegalStateException(("invalid drop count. have " + this.pages.size() + " but wanted to drop " + event.f()).toString());
        }
        this.failedHintsByLoadType.remove(event.getLoadType());
        this.sourceLoadStates.c(event.getLoadType(), w.NotLoading.INSTANCE.b());
        int i11 = b.f46792a[event.getLoadType().ordinal()];
        if (i11 == 2) {
            int iF = event.f();
            for (int i12 = 0; i12 < iF; i12++) {
                this._pages.remove(0);
            }
            this.initialPageIndex -= event.f();
            t(event.getPlaceholdersRemaining());
            int i13 = this.prependGenerationId + 1;
            this.prependGenerationId = i13;
            this.prependGenerationIdCh.a(Integer.valueOf(i13));
            return;
        }
        if (i11 != 3) {
            throw new IllegalArgumentException("cannot drop " + event.getLoadType());
        }
        int iF2 = event.f();
        for (int i14 = 0; i14 < iF2; i14++) {
            this._pages.remove(this.pages.size() - 1);
        }
        s(event.getPlaceholdersRemaining());
        int i15 = this.appendGenerationId + 1;
        this.appendGenerationId = i15;
        this.appendGenerationIdCh.a(Integer.valueOf(i15));
    }

    public final f0.a<Value> i(y loadType, l1 hint) {
        int size;
        kotlin.jvm.internal.s.i(loadType, "loadType");
        kotlin.jvm.internal.s.i(hint, "hint");
        if (this.config.maxSize == Integer.MAX_VALUE || this.pages.size() <= 2 || q() <= this.config.maxSize) {
            return null;
        }
        if (loadType == y.REFRESH) {
            throw new IllegalArgumentException(("Drop LoadType must be PREPEND or APPEND, but got " + loadType).toString());
        }
        int iO = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < this.pages.size() && q() - i12 > this.config.maxSize) {
            int[] iArr = b.f46792a;
            if (iArr[loadType.ordinal()] == 2) {
                size = this.pages.get(i11).b().size();
            } else {
                List<x0.b.C0692b<Key, Value>> list = this.pages;
                size = list.get(kotlin.collections.u.p(list) - i11).b().size();
            }
            if (((iArr[loadType.ordinal()] == 2 ? hint.getPresentedItemsBefore() : hint.getPresentedItemsAfter()) - i12) - size < this.config.prefetchDistance) {
                break;
            }
            i12 += size;
            i11++;
        }
        if (i11 == 0) {
            return null;
        }
        int[] iArr2 = b.f46792a;
        int iP = iArr2[loadType.ordinal()] == 2 ? -this.initialPageIndex : (kotlin.collections.u.p(this.pages) - this.initialPageIndex) - (i11 - 1);
        int iP2 = iArr2[loadType.ordinal()] == 2 ? (i11 - 1) - this.initialPageIndex : kotlin.collections.u.p(this.pages) - this.initialPageIndex;
        if (this.config.enablePlaceholders) {
            iO = (loadType == y.PREPEND ? o() : n()) + i12;
        }
        return new f0.a<>(loadType, iP, iP2, iO);
    }

    public final int j(y loadType) {
        kotlin.jvm.internal.s.i(loadType, "loadType");
        int i11 = b.f46792a[loadType.ordinal()];
        if (i11 == 1) {
            throw new IllegalArgumentException("Cannot get loadId for loadType: REFRESH");
        }
        if (i11 == 2) {
            return this.prependGenerationId;
        }
        if (i11 == 3) {
            return this.appendGenerationId;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Map<y, l1> k() {
        return this.failedHintsByLoadType;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getInitialPageIndex() {
        return this.initialPageIndex;
    }

    public final List<x0.b.C0692b<Key, Value>> m() {
        return this.pages;
    }

    public final int n() {
        if (this.config.enablePlaceholders) {
            return this._placeholdersAfter;
        }
        return 0;
    }

    public final int o() {
        if (this.config.enablePlaceholders) {
            return this._placeholdersBefore;
        }
        return 0;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final e0 getSourceLoadStates() {
        return this.sourceLoadStates;
    }

    public final int q() {
        Iterator<T> it = this.pages.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((x0.b.C0692b) it.next()).b().size();
        }
        return size;
    }

    public final boolean r(int loadId, y loadType, x0.b.C0692b<Key, Value> page) {
        kotlin.jvm.internal.s.i(loadType, "loadType");
        kotlin.jvm.internal.s.i(page, "page");
        int i11 = b.f46792a[loadType.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (this.pages.isEmpty()) {
                    throw new IllegalStateException("should've received an init before append");
                }
                if (loadId != this.appendGenerationId) {
                    return false;
                }
                this._pages.add(page);
                s(page.getItemsAfter() == Integer.MIN_VALUE ? f40.k.f(n() - page.b().size(), 0) : page.getItemsAfter());
                this.failedHintsByLoadType.remove(y.APPEND);
            } else {
                if (this.pages.isEmpty()) {
                    throw new IllegalStateException("should've received an init before prepend");
                }
                if (loadId != this.prependGenerationId) {
                    return false;
                }
                this._pages.add(0, page);
                this.initialPageIndex++;
                t(page.getItemsBefore() == Integer.MIN_VALUE ? f40.k.f(o() - page.b().size(), 0) : page.getItemsBefore());
                this.failedHintsByLoadType.remove(y.PREPEND);
            }
        } else {
            if (!this.pages.isEmpty()) {
                throw new IllegalStateException("cannot receive multiple init calls");
            }
            if (loadId != 0) {
                throw new IllegalStateException("init loadId must be the initial value, 0");
            }
            this._pages.add(page);
            this.initialPageIndex = 0;
            s(page.getItemsAfter());
            t(page.getItemsBefore());
            l30.j0 j0Var = l30.j0.f45804a;
        }
        return true;
    }

    public final void s(int i11) {
        if (i11 == Integer.MIN_VALUE) {
            i11 = 0;
        }
        this._placeholdersAfter = i11;
    }

    public final void t(int i11) {
        if (i11 == Integer.MIN_VALUE) {
            i11 = 0;
        }
        this._placeholdersBefore = i11;
    }

    public final f0<Value> u(x0.b.C0692b<Key, Value> c0692b, y loadType) {
        kotlin.jvm.internal.s.i(c0692b, "<this>");
        kotlin.jvm.internal.s.i(loadType, "loadType");
        int[] iArr = b.f46792a;
        int i11 = iArr[loadType.ordinal()];
        int size = 0;
        if (i11 != 1) {
            if (i11 == 2) {
                size = 0 - this.initialPageIndex;
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                size = (this.pages.size() - this.initialPageIndex) - 1;
            }
        }
        List listE = kotlin.collections.u.e(new TransformablePage(size, c0692b.b()));
        int i12 = iArr[loadType.ordinal()];
        if (i12 == 1) {
            return f0.b.INSTANCE.c(listE, o(), n(), this.sourceLoadStates.d(), null);
        }
        if (i12 == 2) {
            return f0.b.INSTANCE.b(listE, o(), this.sourceLoadStates.d(), null);
        }
        if (i12 == 3) {
            return f0.b.INSTANCE.a(listE, n(), this.sourceLoadStates.d(), null);
        }
        throw new NoWhenBranchMatchedException();
    }

    private j0(m0 m0Var) {
        this.config = m0Var;
        ArrayList arrayList = new ArrayList();
        this._pages = arrayList;
        this.pages = arrayList;
        this.prependGenerationIdCh = h70.j.b(-1, null, null, 6, null);
        this.appendGenerationIdCh = h70.j.b(-1, null, null, 6, null);
        this.failedHintsByLoadType = new LinkedHashMap();
        e0 e0Var = new e0();
        e0Var.c(y.REFRESH, w.Loading.f46993b);
        this.sourceLoadStates = e0Var;
    }
}
