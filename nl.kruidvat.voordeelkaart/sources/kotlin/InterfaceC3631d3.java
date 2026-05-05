package kotlin;

import com.adyen.threeds2.R;
import f2.o;
import f2.p;
import f40.g;
import f40.k;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: x2.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutStickyItems.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b`\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013J'\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJU\u0010\u0013\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Lx2/d3;", "", "", "firstVisibleItemIndex", "lastVisibleItemIndex", "Lf2/o;", "stickyItems", "b", "(IILf2/o;)Lf2/o;", "", "Lx2/a1;", "visibleStickyItems", "itemIndex", "itemSize", "itemOffset", "beforeContentPadding", "afterContentPadding", "layoutWidth", "layoutHeight", "a", "(Ljava/util/List;IIIIIII)I", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC3631d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f85352a;

    /* JADX INFO: renamed from: x2.d3$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LazyLayoutStickyItems.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lx2/d3$a;", "", "<init>", "()V", "Lx2/d3;", "b", "Lx2/d3;", "a", "()Lx2/d3;", "StickToTopPlacement", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f85352a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final InterfaceC3631d3 StickToTopPlacement = new C1265a();

        /* JADX INFO: renamed from: x2.d3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyLayoutStickyItems.kt */
        @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JU\u0010\r\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"x2/d3$a$a", "Lx2/d3;", "", "Lx2/a1;", "visibleStickyItems", "", "itemIndex", "itemSize", "itemOffset", "beforeContentPadding", "afterContentPadding", "layoutWidth", "layoutHeight", "a", "(Ljava/util/List;IIIIIII)I", "firstVisibleItemIndex", "lastVisibleItemIndex", "Lf2/o;", "stickyItems", "b", "(IILf2/o;)Lf2/o;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1265a implements InterfaceC3631d3 {
            C1265a() {
            }

            @Override // kotlin.InterfaceC3631d3
            public int a(List<? extends InterfaceC3614a1> visibleStickyItems, int itemIndex, int itemSize, int itemOffset, int beforeContentPadding, int afterContentPadding, int layoutWidth, int layoutHeight) {
                InterfaceC3614a1 interfaceC3614a1;
                int size = visibleStickyItems.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        interfaceC3614a1 = null;
                        break;
                    }
                    interfaceC3614a1 = visibleStickyItems.get(i11);
                    if (interfaceC3614a1.getIndex() != itemIndex) {
                        break;
                    }
                    i11++;
                }
                InterfaceC3614a1 interfaceC3614a12 = interfaceC3614a1;
                int iC = interfaceC3614a12 != null ? C3620b2.c(interfaceC3614a12) : Integer.MIN_VALUE;
                int iMax = itemOffset == Integer.MIN_VALUE ? -beforeContentPadding : Math.max(-beforeContentPadding, itemOffset);
                return iC != Integer.MIN_VALUE ? Math.min(iMax, iC - itemSize) : iMax;
            }

            @Override // kotlin.InterfaceC3631d3
            public o b(int firstVisibleItemIndex, int lastVisibleItemIndex, o stickyItems) {
                int i11;
                if (lastVisibleItemIndex - firstVisibleItemIndex < 0 || (i11 = stickyItems._size) == 0) {
                    return p.a();
                }
                g gVarW = k.w(0, i11);
                int first = gVarW.getFirst();
                int last = gVarW.getLast();
                int iE = -1;
                if (first <= last) {
                    while (stickyItems.e(first) <= firstVisibleItemIndex) {
                        iE = stickyItems.e(first);
                        if (first == last) {
                            break;
                        }
                        first++;
                    }
                }
                return iE == -1 ? p.a() : p.b(iE);
            }
        }

        private Companion() {
        }

        public final InterfaceC3631d3 a() {
            return StickToTopPlacement;
        }
    }

    int a(List<? extends InterfaceC3614a1> visibleStickyItems, int itemIndex, int itemSize, int itemOffset, int beforeContentPadding, int afterContentPadding, int layoutWidth, int layoutHeight);

    o b(int firstVisibleItemIndex, int lastVisibleItemIndex, o stickyItems);
}
