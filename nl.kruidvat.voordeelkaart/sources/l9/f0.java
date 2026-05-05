package l9;

import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l9.w;

/* JADX INFO: compiled from: PageEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0004\u000b\f\t\rB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004JD\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000\"\b\b\u0001\u0010\u0005*\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0096@¢\u0006\u0004\b\t\u0010\n\u0082\u0001\u0004\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Ll9/f0;", "", "T", "<init>", "()V", "R", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "transform", "a", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "b", "c", "Ll9/f0$a;", "Ll9/f0$b;", "Ll9/f0$c;", "Ll9/f0$d;", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class f0<T> {

    /* JADX INFO: compiled from: PageEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0010R\u0011\u0010\u001f\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0010¨\u0006 "}, d2 = {"Ll9/f0$a;", "", "T", "Ll9/f0;", "Ll9/y;", "loadType", "", "minPageOffset", "maxPageOffset", "placeholdersRemaining", "<init>", "(Ll9/y;III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ll9/y;", "c", "()Ll9/y;", "b", "I", "e", "d", "g", "f", "pageCount", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class a<T> extends f0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final y loadType;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int minPageOffset;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int maxPageOffset;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final int placeholdersRemaining;

        /* JADX INFO: renamed from: l9.f0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PageEvent.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class C0673a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f46506a;

            static {
                int[] iArr = new int[y.values().length];
                try {
                    iArr[y.APPEND.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[y.PREPEND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f46506a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(y loadType, int i11, int i12, int i13) {
            super(null);
            kotlin.jvm.internal.s.i(loadType, "loadType");
            this.loadType = loadType;
            this.minPageOffset = i11;
            this.maxPageOffset = i12;
            this.placeholdersRemaining = i13;
            if (loadType == y.REFRESH) {
                throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND");
            }
            if (f() <= 0) {
                throw new IllegalArgumentException(("Drop count must be > 0, but was " + f()).toString());
            }
            if (i13 >= 0) {
                return;
            }
            throw new IllegalArgumentException(("Invalid placeholdersRemaining " + i13).toString());
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final y getLoadType() {
            return this.loadType;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getMaxPageOffset() {
            return this.maxPageOffset;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getMinPageOffset() {
            return this.minPageOffset;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return this.loadType == aVar.loadType && this.minPageOffset == aVar.minPageOffset && this.maxPageOffset == aVar.maxPageOffset && this.placeholdersRemaining == aVar.placeholdersRemaining;
        }

        public final int f() {
            return (this.maxPageOffset - this.minPageOffset) + 1;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getPlaceholdersRemaining() {
            return this.placeholdersRemaining;
        }

        public int hashCode() {
            return (((((this.loadType.hashCode() * 31) + Integer.hashCode(this.minPageOffset)) * 31) + Integer.hashCode(this.maxPageOffset)) * 31) + Integer.hashCode(this.placeholdersRemaining);
        }

        public String toString() {
            String str;
            int i11 = C0673a.f46506a[this.loadType.ordinal()];
            if (i11 == 1) {
                str = "end";
            } else {
                if (i11 != 2) {
                    throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND");
                }
                str = "front";
            }
            return x60.r.p("PageEvent.Drop from the " + str + " (\n                    |   minPageOffset: " + this.minPageOffset + "\n                    |   maxPageOffset: " + this.maxPageOffset + "\n                    |   placeholdersRemaining: " + this.placeholdersRemaining + "\n                    |)", null, 1, null);
        }
    }

    /* JADX INFO: compiled from: PageEvent.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u0000 1*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003:\u0001\u0015BI\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010JD\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\"\b\b\u0002\u0010\u0011*\u00020\u00012\"\u0010\u0014\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J`\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\"\u001a\u0004\b#\u0010$R#\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010*\u001a\u0004\b,\u0010\u001dR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b#\u0010.\u001a\u0004\b1\u00100¨\u00062"}, d2 = {"Ll9/f0$b;", "", "T", "Ll9/f0;", "Ll9/y;", "loadType", "", "Ll9/i1;", "pages", "", "placeholdersBefore", "placeholdersAfter", "Ll9/x;", "sourceLoadStates", "mediatorLoadStates", "<init>", "(Ll9/y;Ljava/util/List;IILl9/x;Ll9/x;)V", "R", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "transform", "a", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "d", "(Ll9/y;Ljava/util/List;IILl9/x;Ll9/x;)Ll9/f0$b;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ll9/y;", "f", "()Ll9/y;", "b", "Ljava/util/List;", "h", "()Ljava/util/List;", "c", "I", "j", "i", "e", "Ll9/x;", "k", "()Ll9/x;", "g", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class b<T> extends f0<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final b<Object> f46508h;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final y loadType;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final List<TransformablePage<T>> pages;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int placeholdersBefore;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final int placeholdersAfter;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final LoadStates sourceLoadStates;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final LoadStates mediatorLoadStates;

        /* JADX INFO: renamed from: l9.f0$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: PageEvent.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u000e\"\b\b\u0002\u0010\u0004*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010JM\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u000e\"\b\b\u0002\u0010\u0004*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012JM\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00020\u000e\"\b\b\u0002\u0010\u0004*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00060\u00052\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0013\u0010\u0012R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ll9/f0$b$a;", "", "<init>", "()V", "T", "", "Ll9/i1;", "pages", "", "placeholdersBefore", "placeholdersAfter", "Ll9/x;", "sourceLoadStates", "mediatorLoadStates", "Ll9/f0$b;", "c", "(Ljava/util/List;IILl9/x;Ll9/x;)Ll9/f0$b;", "b", "(Ljava/util/List;ILl9/x;Ll9/x;)Ll9/f0$b;", "a", "EMPTY_REFRESH_LOCAL", "Ll9/f0$b;", "e", "()Ll9/f0$b;", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ b d(Companion companion, List list, int i11, int i12, LoadStates loadStates, LoadStates loadStates2, int i13, Object obj) {
                if ((i13 & 16) != 0) {
                    loadStates2 = null;
                }
                return companion.c(list, i11, i12, loadStates, loadStates2);
            }

            public final <T> b<T> a(List<TransformablePage<T>> pages, int placeholdersAfter, LoadStates sourceLoadStates, LoadStates mediatorLoadStates) {
                kotlin.jvm.internal.s.i(pages, "pages");
                kotlin.jvm.internal.s.i(sourceLoadStates, "sourceLoadStates");
                return new b<>(y.APPEND, pages, -1, placeholdersAfter, sourceLoadStates, mediatorLoadStates, null);
            }

            public final <T> b<T> b(List<TransformablePage<T>> pages, int placeholdersBefore, LoadStates sourceLoadStates, LoadStates mediatorLoadStates) {
                kotlin.jvm.internal.s.i(pages, "pages");
                kotlin.jvm.internal.s.i(sourceLoadStates, "sourceLoadStates");
                return new b<>(y.PREPEND, pages, placeholdersBefore, -1, sourceLoadStates, mediatorLoadStates, null);
            }

            public final <T> b<T> c(List<TransformablePage<T>> pages, int placeholdersBefore, int placeholdersAfter, LoadStates sourceLoadStates, LoadStates mediatorLoadStates) {
                kotlin.jvm.internal.s.i(pages, "pages");
                kotlin.jvm.internal.s.i(sourceLoadStates, "sourceLoadStates");
                return new b<>(y.REFRESH, pages, placeholdersBefore, placeholdersAfter, sourceLoadStates, mediatorLoadStates, null);
            }

            public final b<Object> e() {
                return b.f46508h;
            }

            private Companion() {
            }
        }

        /* JADX INFO: renamed from: l9.f0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PageEvent.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageEvent$Insert", f = "PageEvent.kt", l = {140}, m = "map", v = 1)
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0674b<R> extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f46515a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f46516b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f46517c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f46518d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f46519e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f46520f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            Object f46521g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            Object f46522h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            Object f46523i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f46524j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f46525k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            /* synthetic */ Object f46526l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ b<T> f46527m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            int f46528n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0674b(b<T> bVar, Continuation<? super C0674b> continuation) {
                super(continuation);
                this.f46527m = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f46526l = obj;
                this.f46528n |= Integer.MIN_VALUE;
                return this.f46527m.a(null, this);
            }
        }

        static {
            Companion companion = new Companion(null);
            INSTANCE = companion;
            List listE = kotlin.collections.u.e(TransformablePage.INSTANCE.a());
            w.NotLoading.Companion companion2 = w.NotLoading.INSTANCE;
            f46508h = Companion.d(companion, listE, 0, 0, new LoadStates(companion2.b(), companion2.a(), companion2.a()), null, 16, null);
        }

        public /* synthetic */ b(y yVar, List list, int i11, int i12, LoadStates loadStates, LoadStates loadStates2, DefaultConstructorMarker defaultConstructorMarker) {
            this(yVar, list, i11, i12, loadStates, loadStates2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ b e(b bVar, y yVar, List list, int i11, int i12, LoadStates loadStates, LoadStates loadStates2, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                yVar = bVar.loadType;
            }
            if ((i13 & 2) != 0) {
                list = bVar.pages;
            }
            if ((i13 & 4) != 0) {
                i11 = bVar.placeholdersBefore;
            }
            if ((i13 & 8) != 0) {
                i12 = bVar.placeholdersAfter;
            }
            if ((i13 & 16) != 0) {
                loadStates = bVar.sourceLoadStates;
            }
            if ((i13 & 32) != 0) {
                loadStates2 = bVar.mediatorLoadStates;
            }
            LoadStates loadStates3 = loadStates;
            LoadStates loadStates4 = loadStates2;
            return bVar.d(yVar, list, i11, i12, loadStates3, loadStates4);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00ec  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0104  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x008f -> B:18:0x00b0). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00da -> B:24:0x00e2). Please report as a decompilation issue!!! */
        @Override // l9.f0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public <R> java.lang.Object a(z30.p<? super T, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r18, kotlin.coroutines.Continuation<? super l9.f0<R>> r19) {
            /*
                Method dump skipped, instruction units count: 286
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: l9.f0.b.a(z30.p, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final b<T> d(y loadType, List<TransformablePage<T>> pages, int placeholdersBefore, int placeholdersAfter, LoadStates sourceLoadStates, LoadStates mediatorLoadStates) {
            kotlin.jvm.internal.s.i(loadType, "loadType");
            kotlin.jvm.internal.s.i(pages, "pages");
            kotlin.jvm.internal.s.i(sourceLoadStates, "sourceLoadStates");
            return new b<>(loadType, pages, placeholdersBefore, placeholdersAfter, sourceLoadStates, mediatorLoadStates);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return this.loadType == bVar.loadType && kotlin.jvm.internal.s.e(this.pages, bVar.pages) && this.placeholdersBefore == bVar.placeholdersBefore && this.placeholdersAfter == bVar.placeholdersAfter && kotlin.jvm.internal.s.e(this.sourceLoadStates, bVar.sourceLoadStates) && kotlin.jvm.internal.s.e(this.mediatorLoadStates, bVar.mediatorLoadStates);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final y getLoadType() {
            return this.loadType;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final LoadStates getMediatorLoadStates() {
            return this.mediatorLoadStates;
        }

        public final List<TransformablePage<T>> h() {
            return this.pages;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.loadType.hashCode() * 31) + this.pages.hashCode()) * 31) + Integer.hashCode(this.placeholdersBefore)) * 31) + Integer.hashCode(this.placeholdersAfter)) * 31) + this.sourceLoadStates.hashCode()) * 31;
            LoadStates loadStates = this.mediatorLoadStates;
            return iHashCode + (loadStates == null ? 0 : loadStates.hashCode());
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getPlaceholdersAfter() {
            return this.placeholdersAfter;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getPlaceholdersBefore() {
            return this.placeholdersBefore;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final LoadStates getSourceLoadStates() {
            return this.sourceLoadStates;
        }

        public String toString() {
            List<T> listB;
            List<T> listB2;
            Iterator<T> it = this.pages.iterator();
            int size = 0;
            while (it.hasNext()) {
                size += ((TransformablePage) it.next()).b().size();
            }
            int i11 = this.placeholdersBefore;
            String strValueOf = i11 != -1 ? String.valueOf(i11) : "none";
            int i12 = this.placeholdersAfter;
            String strValueOf2 = i12 != -1 ? String.valueOf(i12) : "none";
            LoadStates loadStates = this.mediatorLoadStates;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("PageEvent.Insert for ");
            sb2.append(this.loadType);
            sb2.append(", with ");
            sb2.append(size);
            sb2.append(" items (\n                    |   first item: ");
            TransformablePage transformablePage = (TransformablePage) kotlin.collections.u.u0(this.pages);
            sb2.append((transformablePage == null || (listB2 = transformablePage.b()) == null) ? null : kotlin.collections.u.u0(listB2));
            sb2.append("\n                    |   last item: ");
            TransformablePage transformablePage2 = (TransformablePage) kotlin.collections.u.G0(this.pages);
            sb2.append((transformablePage2 == null || (listB = transformablePage2.b()) == null) ? null : kotlin.collections.u.G0(listB));
            sb2.append("\n                    |   placeholdersBefore: ");
            sb2.append(strValueOf);
            sb2.append("\n                    |   placeholdersAfter: ");
            sb2.append(strValueOf2);
            sb2.append("\n                    |   sourceLoadStates: ");
            sb2.append(this.sourceLoadStates);
            sb2.append("\n                    ");
            String string = sb2.toString();
            if (loadStates != null) {
                string = string + "|   mediatorLoadStates: " + loadStates + '\n';
            }
            return x60.r.p(string + "|)", null, 1, null);
        }

        private b(y yVar, List<TransformablePage<T>> list, int i11, int i12, LoadStates loadStates, LoadStates loadStates2) {
            super(null);
            this.loadType = yVar;
            this.pages = list;
            this.placeholdersBefore = i11;
            this.placeholdersAfter = i12;
            this.sourceLoadStates = loadStates;
            this.mediatorLoadStates = loadStates2;
            if (yVar != y.APPEND && i11 < 0) {
                throw new IllegalArgumentException(("Prepend insert defining placeholdersBefore must be > 0, but was " + i11).toString());
            }
            if (yVar == y.PREPEND || i12 >= 0) {
                if (yVar == y.REFRESH && list.isEmpty()) {
                    throw new IllegalArgumentException("Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself.");
                }
            } else {
                throw new IllegalArgumentException(("Append insert defining placeholdersAfter must be > 0, but was " + i12).toString());
            }
        }
    }

    /* JADX INFO: compiled from: PageEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Ll9/f0$c;", "", "T", "Ll9/f0;", "Ll9/x;", "source", "mediator", "<init>", "(Ll9/x;Ll9/x;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ll9/x;", "d", "()Ll9/x;", "b", "c", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class c<T> extends f0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LoadStates source;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final LoadStates mediator;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LoadStates source, LoadStates loadStates) {
            super(null);
            kotlin.jvm.internal.s.i(source, "source");
            this.source = source;
            this.mediator = loadStates;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final LoadStates getMediator() {
            return this.mediator;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final LoadStates getSource() {
            return this.source;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof c)) {
                return false;
            }
            c cVar = (c) other;
            return kotlin.jvm.internal.s.e(this.source, cVar.source) && kotlin.jvm.internal.s.e(this.mediator, cVar.mediator);
        }

        public int hashCode() {
            int iHashCode = this.source.hashCode() * 31;
            LoadStates loadStates = this.mediator;
            return iHashCode + (loadStates == null ? 0 : loadStates.hashCode());
        }

        public String toString() {
            LoadStates loadStates = this.mediator;
            String str = "PageEvent.LoadStateUpdate (\n                    |   sourceLoadStates: " + this.source + "\n                    ";
            if (loadStates != null) {
                str = str + "|   mediatorLoadStates: " + loadStates + '\n';
            }
            return x60.r.p(str + "|)", null, 1, null);
        }

        public /* synthetic */ c(LoadStates loadStates, LoadStates loadStates2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(loadStates, (i11 & 2) != 0 ? null : loadStates2);
        }
    }

    public /* synthetic */ f0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    static /* synthetic */ <T, R> Object b(f0<T> f0Var, z30.p<? super T, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super f0<R>> continuation) {
        kotlin.jvm.internal.s.g(f0Var, "null cannot be cast to non-null type androidx.paging.PageEvent<R of androidx.paging.PageEvent.map>");
        return f0Var;
    }

    public <R> Object a(z30.p<? super T, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super f0<R>> continuation) {
        return b(this, pVar, continuation);
    }

    private f0() {
    }

    /* JADX INFO: compiled from: PageEvent.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003BA\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJD\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\"\b\b\u0002\u0010\u000e*\u00020\u00012\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b$\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b'\u0010\u0018¨\u0006("}, d2 = {"Ll9/f0$d;", "", "T", "Ll9/f0;", "", "data", "Ll9/x;", "sourceLoadStates", "mediatorLoadStates", "", "placeholdersBefore", "placeholdersAfter", "<init>", "(Ljava/util/List;Ll9/x;Ll9/x;II)V", "R", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "transform", "a", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "Ll9/x;", "g", "()Ll9/x;", "d", "I", "f", "e", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class d<T> extends f0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final List<T> data;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final LoadStates sourceLoadStates;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final LoadStates mediatorLoadStates;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final int placeholdersBefore;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final int placeholdersAfter;

        /* JADX INFO: compiled from: PageEvent.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PageEvent$StaticList", f = "PageEvent.kt", l = {50}, m = "map", v = 1)
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a<R> extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f46536a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f46537b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f46538c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f46539d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            /* synthetic */ Object f46540e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ d<T> f46541f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int f46542g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d<T> dVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f46541f = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f46540e = obj;
                this.f46542g |= Integer.MIN_VALUE;
                return this.f46541f.a(null, this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(List<? extends T> data, LoadStates loadStates, LoadStates loadStates2, int i11, int i12) {
            super(null);
            kotlin.jvm.internal.s.i(data, "data");
            this.data = data;
            this.sourceLoadStates = loadStates;
            this.mediatorLoadStates = loadStates2;
            this.placeholdersBefore = i11;
            this.placeholdersAfter = i12;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0074 -> B:21:0x0077). Please report as a decompilation issue!!! */
        @Override // l9.f0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public <R> java.lang.Object a(z30.p<? super T, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r14, kotlin.coroutines.Continuation<? super l9.f0<R>> r15) {
            /*
                r13 = this;
                boolean r0 = r15 instanceof l9.f0.d.a
                if (r0 == 0) goto L13
                r0 = r15
                l9.f0$d$a r0 = (l9.f0.d.a) r0
                int r1 = r0.f46542g
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f46542g = r1
                goto L18
            L13:
                l9.f0$d$a r0 = new l9.f0$d$a
                r0.<init>(r13, r15)
            L18:
                java.lang.Object r15 = r0.f46540e
                java.lang.Object r1 = q30.b.f()
                int r2 = r0.f46542g
                r3 = 1
                if (r2 == 0) goto L41
                if (r2 != r3) goto L39
                java.lang.Object r14 = r0.f46539d
                java.util.Collection r14 = (java.util.Collection) r14
                java.lang.Object r2 = r0.f46538c
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r4 = r0.f46537b
                java.util.Collection r4 = (java.util.Collection) r4
                java.lang.Object r5 = r0.f46536a
                z30.p r5 = (z30.p) r5
                l30.v.b(r15)
                goto L77
            L39:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L41:
                l30.v.b(r15)
                java.util.List<T> r15 = r13.data
                java.util.ArrayList r2 = new java.util.ArrayList
                r4 = 10
                int r4 = kotlin.collections.u.y(r15, r4)
                r2.<init>(r4)
                java.util.Iterator r15 = r15.iterator()
                r12 = r15
                r15 = r14
                r14 = r2
                r2 = r12
            L59:
                boolean r4 = r2.hasNext()
                if (r4 == 0) goto L7d
                java.lang.Object r4 = r2.next()
                r0.f46536a = r15
                r0.f46537b = r14
                r0.f46538c = r2
                r0.f46539d = r14
                r0.f46542g = r3
                java.lang.Object r4 = r15.invoke(r4, r0)
                if (r4 != r1) goto L74
                return r1
            L74:
                r5 = r15
                r15 = r4
                r4 = r14
            L77:
                r14.add(r15)
                r14 = r4
                r15 = r5
                goto L59
            L7d:
                r7 = r14
                java.util.List r7 = (java.util.List) r7
                l9.x r8 = r13.sourceLoadStates
                l9.x r9 = r13.mediatorLoadStates
                int r10 = r13.placeholdersBefore
                int r11 = r13.placeholdersAfter
                l9.f0$d r6 = new l9.f0$d
                r6.<init>(r7, r8, r9, r10, r11)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: l9.f0.d.a(z30.p, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final List<T> c() {
            return this.data;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final LoadStates getMediatorLoadStates() {
            return this.mediatorLoadStates;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getPlaceholdersAfter() {
            return this.placeholdersAfter;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof d)) {
                return false;
            }
            d dVar = (d) other;
            return kotlin.jvm.internal.s.e(this.data, dVar.data) && kotlin.jvm.internal.s.e(this.sourceLoadStates, dVar.sourceLoadStates) && kotlin.jvm.internal.s.e(this.mediatorLoadStates, dVar.mediatorLoadStates) && this.placeholdersBefore == dVar.placeholdersBefore && this.placeholdersAfter == dVar.placeholdersAfter;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getPlaceholdersBefore() {
            return this.placeholdersBefore;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final LoadStates getSourceLoadStates() {
            return this.sourceLoadStates;
        }

        public int hashCode() {
            int iHashCode = this.data.hashCode() * 31;
            LoadStates loadStates = this.sourceLoadStates;
            int iHashCode2 = (iHashCode + (loadStates == null ? 0 : loadStates.hashCode())) * 31;
            LoadStates loadStates2 = this.mediatorLoadStates;
            return ((((iHashCode2 + (loadStates2 != null ? loadStates2.hashCode() : 0)) * 31) + Integer.hashCode(this.placeholdersBefore)) * 31) + Integer.hashCode(this.placeholdersAfter);
        }

        public String toString() {
            LoadStates loadStates = this.mediatorLoadStates;
            String str = "PageEvent.StaticList with " + this.data.size() + " items (\n                    |   first item: " + kotlin.collections.u.u0(this.data) + "\n                    |   last item: " + kotlin.collections.u.G0(this.data) + "\n                    |   sourceLoadStates: " + this.sourceLoadStates + ",\n                    |   placeholdersBefore: " + this.placeholdersBefore + ",\n                    |   placeholdersAfter: " + this.placeholdersAfter + ",\n                    ";
            if (loadStates != null) {
                str = str + "|   mediatorLoadStates: " + loadStates + '\n';
            }
            return x60.r.p(str + "|)", null, 1, null);
        }

        public /* synthetic */ d(List list, LoadStates loadStates, LoadStates loadStates2, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i13 & 2) != 0 ? null : loadStates, (i13 & 4) != 0 ? null : loadStates2, (i13 & 8) != 0 ? 0 : i11, (i13 & 16) != 0 ? 0 : i12);
        }
    }
}
