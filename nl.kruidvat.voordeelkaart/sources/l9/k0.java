package l9;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l9.f0;
import l9.l1;
import l9.q0;

/* JADX INFO: compiled from: PageStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0010\b\u0000\u0018\u0000 C*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u00015B+\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bB\u0017\b\u0016\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\n\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u0007*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010%J!\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*¢\u0006\u0004\b,\u0010-J\r\u0010/\u001a\u00020.¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u0002012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b2\u00103R \u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R$\u0010;\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00078\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b8\u0010:R$\u0010\b\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00078\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b<\u00109\u001a\u0004\b<\u0010:R$\u0010\t\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00078\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b=\u0010:R\u0014\u0010?\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010:R\u0014\u0010A\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010:R\u0014\u0010B\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010:¨\u0006D"}, d2 = {"Ll9/k0;", "", "T", "Ll9/z0;", "", "Ll9/i1;", "pages", "", "placeholdersBefore", "placeholdersAfter", "<init>", "(Ljava/util/List;II)V", "Ll9/f0$b;", "insertEvent", "(Ll9/f0$b;)V", "index", "Ll30/j0;", "g", "(I)V", "j", "(Ljava/util/List;)I", "insert", "Ll9/q0;", "p", "(Ll9/f0$b;)Ll9/q0;", "Lf40/g;", "pageOffsetsToDrop", "i", "(Lf40/g;)I", "Ll9/f0$a;", "drop", "h", "(Ll9/f0$a;)Ll9/q0;", "", "toString", "()Ljava/lang/String;", "k", "(I)Ljava/lang/Object;", "Ll9/v;", "r", "()Ll9/v;", "l", "Ll9/f0;", "pageEvent", "q", "(Ll9/f0;)Ll9/q0;", "Ll9/l1$b;", "o", "()Ll9/l1$b;", "Ll9/l1$a;", "f", "(I)Ll9/l1$a;", "", "a", "Ljava/util/List;", "value", "b", "I", "()I", "dataCount", "c", "d", "m", "originalPageOffsetFirst", "n", "originalPageOffsetLast", "size", "e", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k0<T> implements z0<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final k0<Object> f46805f = new k0<>(f0.b.INSTANCE.e());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<TransformablePage<T>> pages;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int dataCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int placeholdersBefore;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int placeholdersAfter;

    /* JADX INFO: renamed from: l9.k0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PageStore.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0001\u0010\u0004*\u00020\u00012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ll9/k0$a;", "", "<init>", "()V", "T", "Ll9/f0$b;", "event", "Ll9/k0;", "a", "(Ll9/f0$b;)Ll9/k0;", "INITIAL", "Ll9/k0;", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T> k0<T> a(f0.b<T> event) {
            if (event != null) {
                return new k0<>(event);
            }
            k0<T> k0Var = k0.f46805f;
            kotlin.jvm.internal.s.g(k0Var, "null cannot be cast to non-null type androidx.paging.PageStore<T of androidx.paging.PageStore.Companion.initial>");
            return k0Var;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PageStore.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46810a;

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
            f46810a = iArr;
        }
    }

    public k0(List<TransformablePage<T>> pages, int i11, int i12) {
        kotlin.jvm.internal.s.i(pages, "pages");
        this.pages = kotlin.collections.u.n1(pages);
        this.dataCount = j(pages);
        this.placeholdersBefore = i11;
        this.placeholdersAfter = i12;
    }

    private final void g(int index) {
        if (index < 0 || index >= a()) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + a());
        }
    }

    private final q0<T> h(f0.a<T> drop) {
        int i11 = i(new f40.g(drop.getMinPageOffset(), drop.getMaxPageOffset()));
        this.dataCount = getDataCount() - i11;
        if (drop.getLoadType() == y.PREPEND) {
            int placeholdersBefore = getPlaceholdersBefore();
            this.placeholdersBefore = drop.getPlaceholdersRemaining();
            return new q0.c(i11, getPlaceholdersBefore(), placeholdersBefore);
        }
        int placeholdersAfter = getPlaceholdersAfter();
        this.placeholdersAfter = drop.getPlaceholdersRemaining();
        return new q0.b(getPlaceholdersBefore() + getDataCount(), i11, drop.getPlaceholdersRemaining(), placeholdersAfter);
    }

    private final int i(f40.g pageOffsetsToDrop) {
        Iterator<TransformablePage<T>> it = this.pages.iterator();
        int size = 0;
        while (it.hasNext()) {
            TransformablePage<T> next = it.next();
            int[] originalPageOffsets = next.getOriginalPageOffsets();
            int length = originalPageOffsets.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                if (pageOffsetsToDrop.m(originalPageOffsets[i11])) {
                    size += next.b().size();
                    it.remove();
                    break;
                }
                i11++;
            }
        }
        return size;
    }

    private final int j(List<TransformablePage<T>> list) {
        Iterator<T> it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((TransformablePage) it.next()).b().size();
        }
        return size;
    }

    private final int m() {
        Integer numQ0 = kotlin.collections.n.Q0(((TransformablePage) kotlin.collections.u.s0(this.pages)).getOriginalPageOffsets());
        kotlin.jvm.internal.s.f(numQ0);
        return numQ0.intValue();
    }

    private final int n() {
        Integer numP0 = kotlin.collections.n.P0(((TransformablePage) kotlin.collections.u.E0(this.pages)).getOriginalPageOffsets());
        kotlin.jvm.internal.s.f(numP0);
        return numP0.intValue();
    }

    private final q0<T> p(f0.b<T> insert) {
        int iJ = j(insert.h());
        int i11 = b.f46810a[insert.getLoadType().ordinal()];
        if (i11 == 1) {
            throw new IllegalStateException("Paging received a refresh event in the middle of an actively loading generation\nof PagingData. If you see this exception, it is most likely a bug in the library.\nPlease file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
        }
        if (i11 == 2) {
            int placeholdersBefore = getPlaceholdersBefore();
            this.pages.addAll(0, insert.h());
            this.dataCount = getDataCount() + iJ;
            this.placeholdersBefore = insert.getPlaceholdersBefore();
            List<TransformablePage<T>> listH = insert.h();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listH.iterator();
            while (it.hasNext()) {
                kotlin.collections.u.D(arrayList, ((TransformablePage) it.next()).b());
            }
            return new q0.d(arrayList, getPlaceholdersBefore(), placeholdersBefore);
        }
        if (i11 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int placeholdersAfter = getPlaceholdersAfter();
        int dataCount = getDataCount();
        List<TransformablePage<T>> list = this.pages;
        list.addAll(list.size(), insert.h());
        this.dataCount = getDataCount() + iJ;
        this.placeholdersAfter = insert.getPlaceholdersAfter();
        int placeholdersBefore2 = getPlaceholdersBefore() + dataCount;
        List<TransformablePage<T>> listH2 = insert.h();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = listH2.iterator();
        while (it2.hasNext()) {
            kotlin.collections.u.D(arrayList2, ((TransformablePage) it2.next()).b());
        }
        return new q0.a(placeholdersBefore2, arrayList2, getPlaceholdersAfter(), placeholdersAfter);
    }

    @Override // l9.z0
    public int a() {
        return getPlaceholdersBefore() + getDataCount() + getPlaceholdersAfter();
    }

    @Override // l9.z0
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getDataCount() {
        return this.dataCount;
    }

    @Override // l9.z0
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getPlaceholdersBefore() {
        return this.placeholdersBefore;
    }

    @Override // l9.z0
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getPlaceholdersAfter() {
        return this.placeholdersAfter;
    }

    public final l1.a f(int index) {
        int i11 = 0;
        int placeholdersBefore = index - getPlaceholdersBefore();
        while (placeholdersBefore >= this.pages.get(i11).b().size() && i11 < kotlin.collections.u.p(this.pages)) {
            placeholdersBefore -= this.pages.get(i11).b().size();
            i11++;
        }
        return this.pages.get(i11).f(placeholdersBefore, index - getPlaceholdersBefore(), ((a() - index) - getPlaceholdersAfter()) - 1, m(), n());
    }

    public final T k(int index) {
        g(index);
        int placeholdersBefore = index - getPlaceholdersBefore();
        if (placeholdersBefore < 0 || placeholdersBefore >= getDataCount()) {
            return null;
        }
        return l(placeholdersBefore);
    }

    public T l(int index) {
        int size = this.pages.size();
        int i11 = 0;
        while (i11 < size) {
            int size2 = this.pages.get(i11).b().size();
            if (size2 > index) {
                break;
            }
            index -= size2;
            i11++;
        }
        return this.pages.get(i11).b().get(index);
    }

    public final l1.b o() {
        int dataCount = getDataCount() / 2;
        return new l1.b(dataCount, dataCount, m(), n());
    }

    public final q0<T> q(f0<T> pageEvent) {
        kotlin.jvm.internal.s.i(pageEvent, "pageEvent");
        if (pageEvent instanceof f0.b) {
            return p((f0.b) pageEvent);
        }
        if (pageEvent instanceof f0.a) {
            return h((f0.a) pageEvent);
        }
        throw new IllegalStateException("Paging received an event to process StaticList or LoadStateUpdate while\nprocessing Inserts and Drops. If you see this exception, it is most\nlikely a bug in the library. Please file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
    }

    public final v<T> r() {
        int placeholdersBefore = getPlaceholdersBefore();
        int placeholdersAfter = getPlaceholdersAfter();
        List<TransformablePage<T>> list = this.pages;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            kotlin.collections.u.D(arrayList, ((TransformablePage) it.next()).b());
        }
        return new v<>(placeholdersBefore, placeholdersAfter, arrayList);
    }

    public String toString() {
        int dataCount = getDataCount();
        ArrayList arrayList = new ArrayList(dataCount);
        for (int i11 = 0; i11 < dataCount; i11++) {
            arrayList.add(l(i11));
        }
        return "[(" + getPlaceholdersBefore() + " placeholders), " + kotlin.collections.u.C0(arrayList, null, null, null, 0, null, null, 63, null) + ", (" + getPlaceholdersAfter() + " placeholders)]";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k0(f0.b<T> insertEvent) {
        this(insertEvent.h(), insertEvent.getPlaceholdersBefore(), insertEvent.getPlaceholdersAfter());
        kotlin.jvm.internal.s.i(insertEvent, "insertEvent");
    }
}
