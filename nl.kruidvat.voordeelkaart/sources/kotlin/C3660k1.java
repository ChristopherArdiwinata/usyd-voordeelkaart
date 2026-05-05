package kotlin;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import l30.e;
import l30.j0;
import z30.l;

/* JADX INFO: renamed from: x2.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001:\u0003\u001a&\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B-\b\u0017\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\nJ7\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013J?\u0010\u0016\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001bR*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u001a\u0010#\u0012\u0004\b$\u0010\u0003R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R*\u00101\u001a\u0004\u0018\u00010)8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b0\u0010\u0003\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00107\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00109\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u00102\u001a\u0004\b&\u00104\"\u0004\b8\u00106R\"\u0010;\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u00102\u001a\u0004\b*\u00104\"\u0004\b:\u00106¨\u0006<"}, d2 = {"Lx2/k1;", "", "<init>", "()V", "Lx2/y2;", "prefetchScheduler", "Lkotlin/Function1;", "Lx2/q2;", "Ll30/j0;", "onNestedPrefetch", "(Lx2/y2;Lz30/l;)V", "", "index", "Ll6/c;", "constraints", "Lx2/k1$c;", "onItemPremeasured", "Lx2/k1$b;", "g", "(IJLz30/l;)Lx2/k1$b;", "", "isHighPriority", "i", "(IJZLz30/l;)Lx2/k1$b;", "", "Lx2/w2;", "b", "()Ljava/util/List;", "a", "Lx2/y2;", "f", "()Lx2/y2;", "setPrefetchScheduler$foundation", "(Lx2/y2;)V", "getPrefetchScheduler$foundation$annotations", "Lz30/l;", "getOnNestedPrefetch$annotations", "Lx2/v2;", "c", "Lx2/v2;", "prefetchMetrics", "Lx2/u2;", "d", "Lx2/u2;", "e", "()Lx2/u2;", "k", "(Lx2/u2;)V", "getPrefetchHandleProvider$foundation$annotations", "prefetchHandleProvider", "I", "getRealizedNestedPrefetchCount$foundation", "()I", "l", "(I)V", "realizedNestedPrefetchCount", "j", "idealNestedPrefetchCount", "setLastNumberOfNestedPrefetchItems$foundation", "lastNumberOfNestedPrefetchItems", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3660k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3717y2 prefetchScheduler;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private l<? super InterfaceC3685q2, j0> onNestedPrefetch;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C3705v2 prefetchMetrics;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private C3701u2 prefetchHandleProvider;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int realizedNestedPrefetchCount;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int idealNestedPrefetchCount;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int lastNumberOfNestedPrefetchItems;

    /* JADX INFO: renamed from: x2.k1$a */
    /* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lx2/k1$a;", "Lx2/q2;", "", "nestedPrefetchItemCount", "<init>", "(Lx2/k1;I)V", "index", "Ll30/j0;", "a", "(I)V", "I", "b", "()I", "", "Lx2/w2;", "Ljava/util/List;", "_requests", "", "c", "()Ljava/util/List;", "requests", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class a implements InterfaceC3685q2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int nestedPrefetchItemCount;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final List<InterfaceC3709w2> _requests = new ArrayList();

        public a(int i11) {
            this.nestedPrefetchItemCount = i11;
        }

        @Override // kotlin.InterfaceC3685q2
        public void a(int index) {
            C3701u2 prefetchHandleProvider = C3660k1.this.getPrefetchHandleProvider();
            if (prefetchHandleProvider == null) {
                return;
            }
            this._requests.add(prefetchHandleProvider.d(index, C3660k1.this.prefetchMetrics));
        }

        @Override // kotlin.InterfaceC3685q2
        /* JADX INFO: renamed from: b, reason: from getter */
        public int getNestedPrefetchItemCount() {
            return this.nestedPrefetchItemCount;
        }

        public final List<InterfaceC3709w2> c() {
            return this._requests;
        }
    }

    /* JADX INFO: renamed from: x2.k1$b */
    /* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004\u0082\u0001\u0002\u0006\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lx2/k1$b;", "", "Ll30/j0;", "cancel", "()V", "a", "Lx2/l;", "Lx2/u2$a;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface b {
        void a();

        void cancel();
    }

    /* JADX INFO: renamed from: x2.k1$c */
    /* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\b\u0082\u0001\u0001\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lx2/k1$c;", "", "", "placeableIndex", "Ll6/s;", "e", "(I)J", "c", "()I", "placeablesCount", "getIndex", "index", "Lx2/u2$a;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface c {
        int c();

        long e(int placeableIndex);

        int getIndex();
    }

    public C3660k1() {
        this.prefetchMetrics = new C3705v2();
        this.realizedNestedPrefetchCount = -1;
        this.idealNestedPrefetchCount = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ b h(C3660k1 c3660k1, int i11, long j11, l lVar, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            lVar = null;
        }
        return c3660k1.g(i11, j11, lVar);
    }

    public final List<InterfaceC3709w2> b() {
        l<? super InterfaceC3685q2, j0> lVar = this.onNestedPrefetch;
        if (lVar == null) {
            return u.n();
        }
        a aVar = new a(this.realizedNestedPrefetchCount);
        lVar.invoke(aVar);
        List<InterfaceC3709w2> listC = aVar.c();
        this.lastNumberOfNestedPrefetchItems = listC.size();
        return listC;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getIdealNestedPrefetchCount() {
        return this.idealNestedPrefetchCount;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getLastNumberOfNestedPrefetchItems() {
        return this.lastNumberOfNestedPrefetchItems;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final C3701u2 getPrefetchHandleProvider() {
        return this.prefetchHandleProvider;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final InterfaceC3717y2 getPrefetchScheduler() {
        return this.prefetchScheduler;
    }

    public final b g(int index, long constraints, l<? super c, j0> onItemPremeasured) {
        return i(index, constraints, true, onItemPremeasured);
    }

    public final b i(int index, long constraints, boolean isHighPriority, l<? super c, j0> onItemPremeasured) {
        b bVarH;
        C3701u2 c3701u2 = this.prefetchHandleProvider;
        return (c3701u2 == null || (bVarH = c3701u2.h(index, constraints, this.prefetchMetrics, isHighPriority, onItemPremeasured)) == null) ? C3662l.f85472a : bVarH;
    }

    public final void j(int i11) {
        this.idealNestedPrefetchCount = i11;
    }

    public final void k(C3701u2 c3701u2) {
        this.prefetchHandleProvider = c3701u2;
    }

    public final void l(int i11) {
        this.realizedNestedPrefetchCount = i11;
    }

    @e
    public C3660k1(InterfaceC3717y2 interfaceC3717y2, l<? super InterfaceC3685q2, j0> lVar) {
        this();
        this.prefetchScheduler = interfaceC3717y2;
        this.onNestedPrefetch = lVar;
    }
}
