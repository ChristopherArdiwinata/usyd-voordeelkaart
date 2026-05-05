package w2;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.InterfaceC3666m;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import w2.d1;

/* JADX INFO: compiled from: LazyGridSpanLayoutProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001:\u0003\n\u0019\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010!R\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010!R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010!R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R*\u00101\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010!\u001a\u0004\b(\u0010.\"\u0004\b/\u00100R\u0014\u00102\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010.R\u0011\u00103\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b+\u0010.¨\u00064"}, d2 = {"Lw2/d1;", "", "Lw2/p;", "gridContent", "<init>", "(Lw2/p;)V", "", "currentSlotsPerLine", "", "Lw2/c;", "c", "(I)Ljava/util/List;", "Ll30/j0;", "i", "()V", "lineIndex", "Lw2/d1$c;", "d", "(I)Lw2/d1$c;", "itemIndex", "e", "(I)I", "maxSpan", "k", "(II)I", "a", "Lw2/p;", "Ljava/util/ArrayList;", "Lw2/d1$a;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "buckets", "I", "lastLineIndex", "lastLineStartItemIndex", "lastLineStartKnownSpan", "f", "cachedBucketIndex", "", "g", "Ljava/util/List;", "cachedBucket", "h", "previousDefaultSpans", "value", "()I", "j", "(I)V", "slotsPerLine", "bucketSize", "totalSize", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p gridContent;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<a> buckets;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int lastLineIndex;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int lastLineStartItemIndex;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int lastLineStartKnownSpan;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int cachedBucketIndex;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<Integer> cachedBucket;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private List<w2.c> previousDefaultSpans;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int slotsPerLine;

    /* JADX INFO: compiled from: LazyGridSpanLayoutProvider.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000e\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u0005\u0010\n¨\u0006\u000f"}, d2 = {"Lw2/d1$b;", "Lw2/b0;", "<init>", "()V", "", "b", "I", "getMaxCurrentLineSpan", "()I", "a", "(I)V", "maxCurrentLineSpan", "c", "getMaxLineSpan", "maxLineSpan", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f82242a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static int maxCurrentLineSpan;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private static int maxLineSpan;

        private b() {
        }

        public void a(int i11) {
            maxCurrentLineSpan = i11;
        }

        public void b(int i11) {
            maxLineSpan = i11;
        }
    }

    /* JADX INFO: compiled from: LazyGridSpanLayoutProvider.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Lw2/d1$c;", "", "", "firstItemIndex", "", "Lw2/c;", "spans", "<init>", "(ILjava/util/List;)V", "a", "I", "()I", "b", "Ljava/util/List;", "()Ljava/util/List;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int firstItemIndex;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final List<w2.c> spans;

        public c(int i11, List<w2.c> list) {
            this.firstItemIndex = i11;
            this.spans = list;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getFirstItemIndex() {
            return this.firstItemIndex;
        }

        public final List<w2.c> b() {
            return this.spans;
        }
    }

    public d1(p pVar) {
        this.gridContent = pVar;
        ArrayList<a> arrayList = new ArrayList<>();
        int i11 = 0;
        arrayList.add(new a(i11, i11, 2, null));
        this.buckets = arrayList;
        this.cachedBucketIndex = -1;
        this.cachedBucket = new ArrayList();
        this.previousDefaultSpans = kotlin.collections.u.n();
    }

    private final int b() {
        return ((int) Math.sqrt((((double) h()) * 1.0d) / ((double) this.slotsPerLine))) + 1;
    }

    private final List<w2.c> c(int currentSlotsPerLine) {
        if (currentSlotsPerLine == this.previousDefaultSpans.size()) {
            return this.previousDefaultSpans;
        }
        ArrayList arrayList = new ArrayList(currentSlotsPerLine);
        for (int i11 = 0; i11 < currentSlotsPerLine; i11++) {
            arrayList.add(w2.c.a(b1.a(1)));
        }
        this.previousDefaultSpans = arrayList;
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int f(int i11, a aVar) {
        return aVar.getFirstItemIndex() - i11;
    }

    private final void i() {
        this.buckets.clear();
        int i11 = 0;
        this.buckets.add(new a(i11, i11, 2, null));
        this.lastLineIndex = 0;
        this.lastLineStartItemIndex = 0;
        this.lastLineStartKnownSpan = 0;
        this.cachedBucketIndex = -1;
        this.cachedBucket.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final w2.d1.c d(int r11) {
        /*
            Method dump skipped, instruction units count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.d1.d(int):w2.d1$c");
    }

    public final int e(final int itemIndex) {
        int i11 = 0;
        if (h() <= 0) {
            return 0;
        }
        if (!(itemIndex < h())) {
            s2.e.a("ItemIndex > total count");
        }
        if (!this.gridContent.getHasCustomSpans()) {
            return itemIndex / this.slotsPerLine;
        }
        int iL = kotlin.collections.u.l(this.buckets, 0, 0, new z30.l() { // from class: w2.c1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(d1.f(itemIndex, (d1.a) obj));
            }
        }, 3, null);
        int i12 = 2;
        if (iL < 0) {
            iL = (-iL) - 2;
        }
        int iB = b() * iL;
        int firstItemIndex = this.buckets.get(iL).getFirstItemIndex();
        if (!(firstItemIndex <= itemIndex)) {
            s2.e.a("currentItemIndex > itemIndex");
        }
        int i13 = 0;
        while (firstItemIndex < itemIndex) {
            int i14 = firstItemIndex + 1;
            int iK = k(firstItemIndex, this.slotsPerLine - i13);
            i13 += iK;
            int i15 = this.slotsPerLine;
            if (i13 >= i15) {
                if (i13 == i15) {
                    iB++;
                    i13 = 0;
                } else {
                    iB++;
                    i13 = iK;
                }
            }
            if (iB % b() == 0 && iB / b() >= this.buckets.size()) {
                this.buckets.add(new a(i14 - (i13 > 0 ? 1 : 0), i11, i12, null));
            }
            firstItemIndex = i14;
        }
        return i13 + k(itemIndex, this.slotsPerLine - i13) > this.slotsPerLine ? iB + 1 : iB;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getSlotsPerLine() {
        return this.slotsPerLine;
    }

    public final int h() {
        return this.gridContent.m().getSize();
    }

    public final void j(int i11) {
        if (i11 != this.slotsPerLine) {
            this.slotsPerLine = i11;
            i();
        }
    }

    public final int k(int itemIndex, int maxSpan) {
        b bVar = b.f82242a;
        bVar.a(maxSpan);
        bVar.b(this.slotsPerLine);
        InterfaceC3666m.a<j> aVar = this.gridContent.m().get(itemIndex);
        return w2.c.d(aVar.c().b().invoke(bVar, Integer.valueOf(itemIndex - aVar.getStartIndex())).getPackedValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LazyGridSpanLayoutProvider.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lw2/d1$a;", "", "", "firstItemIndex", "firstItemKnownSpan", "<init>", "(II)V", "a", "I", "()I", "b", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int firstItemIndex;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int firstItemKnownSpan;

        public a(int i11, int i12) {
            this.firstItemIndex = i11;
            this.firstItemKnownSpan = i12;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getFirstItemIndex() {
            return this.firstItemIndex;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getFirstItemKnownSpan() {
            return this.firstItemKnownSpan;
        }

        public /* synthetic */ a(int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(i11, (i13 & 2) != 0 ? 0 : i12);
        }
    }
}
