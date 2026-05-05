package kotlin;

import b40.a;
import com.adyen.threeds2.R;
import f2.j0;
import f2.k0;
import f2.r;
import f2.t;
import f40.k;
import java.util.List;
import kotlin.C3660k1;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l6.e;
import z30.p;

/* JADX INFO: renamed from: x2.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CacheWindowLogic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b!\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\b*\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\b*\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015JK\u0010\u001e\u001a\u00020\b*\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJG\u0010\"\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010&\u001a\u00020\u0016*\u00020\u000b2\u0006\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u0016H\u0002¢\u0006\u0004\b)\u0010*J'\u0010-\u001a\u00020,2\u0006\u0010$\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u0001H\u0002¢\u0006\u0004\b-\u0010.J'\u0010/\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\u0016H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\b2\u0006\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0016H\u0002¢\u0006\u0004\b3\u0010*J#\u00105\u001a\u00020\b*\u00020\u000b2\u0006\u0010$\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u0016H\u0002¢\u0006\u0004\b5\u00106J\u0013\u00107\u001a\u00020\b*\u00020\u000bH\u0002¢\u0006\u0004\b7\u0010\u0015J\u0019\u00108\u001a\u00020\b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b8\u0010\u000fJ\u0011\u00109\u001a\u00020\b*\u00020\u000b¢\u0006\u0004\b9\u0010\u0015J\r\u0010:\u001a\u00020\u0004¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\b¢\u0006\u0004\b<\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R \u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0B0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010DR\u0014\u0010H\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010GR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020,0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010DR\u0016\u0010K\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010JR\u0016\u0010M\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010LR\u0016\u0010O\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010@R$\u0010T\u001a\u00020\u00162\u0006\u0010P\u001a\u00020\u00168\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bQ\u0010L\u001a\u0004\bR\u0010SR$\u0010U\u001a\u00020\u00162\u0006\u0010P\u001a\u00020\u00168\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bR\u0010L\u001a\u0004\bQ\u0010SR\u0016\u0010V\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010LR\u0016\u0010W\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010LR\u0016\u0010X\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010@R\u0016\u0010!\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010L¨\u0006Y"}, d2 = {"Lx2/h;", "", "Lx2/x;", "cacheWindow", "", "enableInitialPrefetch", "<init>", "(Lx2/x;Z)V", "Ll30/j0;", "w", "()V", "Lx2/i;", "", "delta", "e", "(Lx2/i;F)V", "f", "refillForward", "r", "(Lx2/i;Z)V", "l", "(Lx2/i;)V", "", "visibleWindowStart", "visibleWindowEnd", "prefetchForwardWindow", "mainAxisExtraSpaceEnd", "mainAxisExtraSpaceStart", "scrollDelta", "applyForwardPrefetch", "o", "(Lx2/i;IIIIIFZ)V", "keepAroundWindow", "itemsCount", "n", "(IIIIIFI)V", "index", "isUrgent", "g", "(Lx2/i;IZ)I", "size", "c", "(II)V", "key", "Lx2/j;", "x", "(IILjava/lang/Object;)Lx2/j;", "d", "(ILjava/lang/Object;I)V", "startLine", "endLine", "s", "itemSize", "m", "(Lx2/i;II)V", "u", "p", "q", "k", "()Z", "t", "a", "Lx2/x;", "b", "Z", "Lf2/j0;", "", "Lx2/k1$b;", "Lf2/j0;", "prefetchWindowHandles", "Lf2/k0;", "Lf2/k0;", "indicesToRemove", "windowCache", "F", "previousPassDelta", "I", "previousPassItemCount", "h", "hasUpdatedVisibleItemsOnce", "value", "i", "j", "()I", "prefetchWindowStartLine", "prefetchWindowEndLine", "prefetchWindowStartExtraSpace", "prefetchWindowEndExtraSpace", "shouldRefillWindow", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC3646h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3710x cacheWindow;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean enableInitialPrefetch;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float previousPassDelta;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean hasUpdatedVisibleItemsOnce;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int prefetchWindowStartExtraSpace;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int prefetchWindowEndExtraSpace;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private boolean shouldRefillWindow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int itemsCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final j0<List<C3660k1.b>> prefetchWindowHandles = r.c();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final k0 indicesToRemove = t.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final j0<C3654j> windowCache = r.c();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int previousPassItemCount = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int prefetchWindowStartLine = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int prefetchWindowEndLine = Integer.MIN_VALUE;

    public AbstractC3646h(InterfaceC3710x interfaceC3710x, boolean z11) {
        this.cacheWindow = interfaceC3710x;
        this.enableInitialPrefetch = z11;
    }

    private final void c(int index, int size) {
        this.windowCache.r(index, x(index, size, C3654j.INSTANCE));
        if (index > this.prefetchWindowEndLine) {
            this.prefetchWindowEndLine = index;
            this.prefetchWindowEndExtraSpace -= size;
        } else if (index < this.prefetchWindowStartLine) {
            this.prefetchWindowStartLine = index;
            this.prefetchWindowStartExtraSpace -= size;
        }
    }

    private final void d(int index, Object key, int size) {
        if (this.windowCache.a(index)) {
            C3654j c3654jB = this.windowCache.b(index);
            s.f(c3654jB);
            int mainAxisSize = c3654jB.getMainAxisSize();
            C3654j c3654jB2 = this.windowCache.b(index);
            s.f(c3654jB2);
            Object key2 = c3654jB2.getKey();
            if (mainAxisSize != size || !s.e(key2, key)) {
                this.shouldRefillWindow = true;
            }
        }
        this.windowCache.r(index, x(index, size, key));
        this.prefetchWindowStartLine = Math.min(this.prefetchWindowStartLine, index);
        this.prefetchWindowEndLine = Math.max(this.prefetchWindowEndLine, index);
        List<C3660k1.b> listO = this.prefetchWindowHandles.o(index);
        if (listO != null) {
            int size2 = listO.size();
            for (int i11 = 0; i11 < size2; i11++) {
                listO.get(i11).cancel();
            }
        }
    }

    private final void e(InterfaceC3650i interfaceC3650i, float f11) {
        if (interfaceC3650i.b()) {
            int iK = interfaceC3650i.k();
            InterfaceC3710x interfaceC3710x = this.cacheWindow;
            e density = interfaceC3650i.getDensity();
            int iB = density != null ? interfaceC3710x.b(density, iK) : 0;
            this.itemsCount = interfaceC3650i.g();
            n(interfaceC3650i.c(), interfaceC3650i.h(), interfaceC3650i.l(), interfaceC3650i.i(), iB, f11, interfaceC3650i.g());
        }
    }

    private final void f(InterfaceC3650i interfaceC3650i, float f11) {
        if (interfaceC3650i.b()) {
            int iK = interfaceC3650i.k();
            InterfaceC3710x interfaceC3710x = this.cacheWindow;
            e density = interfaceC3650i.getDensity();
            int iA = density != null ? interfaceC3710x.a(density, iK) : 0;
            o(interfaceC3650i, interfaceC3650i.c(), interfaceC3650i.h(), iA, interfaceC3650i.l(), interfaceC3650i.i(), f11, f11 <= 0.0f);
        }
    }

    private final int g(final InterfaceC3650i interfaceC3650i, int i11, boolean z11) {
        List<C3660k1.b> listB;
        List<C3660k1.b> listB2;
        if (this.windowCache.a(i11)) {
            C3654j c3654jB = this.windowCache.b(i11);
            s.f(c3654jB);
            return c3654jB.getMainAxisSize();
        }
        int i12 = 0;
        if (this.prefetchWindowHandles.a(i11)) {
            if (z11 && (listB2 = this.prefetchWindowHandles.b(i11)) != null) {
                int size = listB2.size();
                while (i12 < size) {
                    listB2.get(i12).a();
                    i12++;
                }
            }
            return -1;
        }
        this.prefetchWindowHandles.r(i11, interfaceC3650i.m(i11, new p() { // from class: x2.f
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return AbstractC3646h.h(this.f85390a, interfaceC3650i, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }));
        if (z11 && (listB = this.prefetchWindowHandles.b(i11)) != null) {
            int size2 = listB.size();
            while (i12 < size2) {
                listB.get(i12).a();
                i12++;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(AbstractC3646h abstractC3646h, InterfaceC3650i interfaceC3650i, int i11, int i12) {
        abstractC3646h.m(interfaceC3650i, i11, i12);
        return l30.j0.f45804a;
    }

    private final void l(InterfaceC3650i interfaceC3650i) {
        this.shouldRefillWindow = true;
        this.prefetchWindowStartLine = k.f(this.prefetchWindowStartLine, 0);
        int iN = interfaceC3650i.n();
        if (iN != -1) {
            this.prefetchWindowEndLine = k.j(this.prefetchWindowEndLine, iN);
        }
        if (this.previousPassDelta <= 0.0f) {
            s(interfaceC3650i.h(), this.itemsCount - 1);
        } else {
            s(0, interfaceC3650i.c());
        }
    }

    private final void m(InterfaceC3650i interfaceC3650i, int i11, int i12) {
        c(i11, i12);
        u(interfaceC3650i);
        w();
    }

    private final void n(int visibleWindowStart, int visibleWindowEnd, int mainAxisExtraSpaceEnd, int mainAxisExtraSpaceStart, int keepAroundWindow, float scrollDelta, int itemsCount) {
        int i11;
        int i12;
        if (scrollDelta <= 0.0f) {
            this.prefetchWindowStartExtraSpace = keepAroundWindow - mainAxisExtraSpaceStart;
            this.prefetchWindowStartLine = visibleWindowStart;
            while (this.prefetchWindowStartExtraSpace > 0 && (i12 = this.prefetchWindowStartLine) > 0 && this.windowCache.a(i12 - 1)) {
                C3654j c3654jB = this.windowCache.b(this.prefetchWindowStartLine - 1);
                s.f(c3654jB);
                this.prefetchWindowStartLine--;
                this.prefetchWindowStartExtraSpace -= c3654jB.getMainAxisSize();
            }
            s(0, this.prefetchWindowStartLine - 1);
            return;
        }
        this.prefetchWindowEndExtraSpace = keepAroundWindow - mainAxisExtraSpaceEnd;
        this.prefetchWindowEndLine = visibleWindowEnd;
        while (this.prefetchWindowEndExtraSpace > 0 && (i11 = this.prefetchWindowEndLine) < itemsCount - 1 && this.windowCache.a(i11 + 1)) {
            C3654j c3654jB2 = this.windowCache.b(this.prefetchWindowEndLine + 1);
            s.f(c3654jB2);
            int mainAxisSize = c3654jB2.getMainAxisSize();
            this.prefetchWindowEndLine++;
            this.prefetchWindowEndExtraSpace -= mainAxisSize;
        }
        s(this.prefetchWindowEndLine + 1, itemsCount - 1);
    }

    private final void o(InterfaceC3650i interfaceC3650i, int i11, int i12, int i13, int i14, int i15, float f11, boolean z11) {
        int i16;
        boolean z12 = Math.signum(f11) == Math.signum(this.previousPassDelta);
        if (!z11) {
            if (!z12 || this.shouldRefillWindow) {
                this.prefetchWindowStartExtraSpace = i13 - i15;
                this.prefetchWindowStartLine = i11;
            } else {
                this.prefetchWindowStartExtraSpace = k.j(this.prefetchWindowStartExtraSpace + a.e(Math.abs(f11)), i13 - i15);
            }
            while (this.prefetchWindowStartExtraSpace > 0 && (i16 = this.prefetchWindowStartLine) > 0) {
                int iG = g(interfaceC3650i, this.prefetchWindowStartLine - 1, i16 + (-1) == i11 + (-1) && f11 != 0.0f && Math.abs(f11) >= ((float) i15));
                if (iG == -1) {
                    return;
                }
                this.prefetchWindowStartLine--;
                this.prefetchWindowStartExtraSpace -= iG;
            }
            return;
        }
        if (!z12 || this.shouldRefillWindow) {
            this.prefetchWindowEndExtraSpace = i13 - i14;
            this.prefetchWindowEndLine = i12;
        } else {
            this.prefetchWindowEndExtraSpace = k.j(this.prefetchWindowEndExtraSpace + a.e(Math.abs(f11)), i13 - i14);
        }
        while (this.prefetchWindowEndExtraSpace > 0 && interfaceC3650i.f(this.prefetchWindowEndLine) != -1 && interfaceC3650i.f(this.prefetchWindowEndLine) < this.itemsCount - 1) {
            int iG2 = g(interfaceC3650i, this.prefetchWindowEndLine + 1, this.prefetchWindowEndLine + 1 == i12 + 1 && f11 != 0.0f && Math.abs(f11) >= ((float) i14));
            if (iG2 == -1) {
                return;
            }
            this.prefetchWindowEndLine++;
            this.prefetchWindowEndExtraSpace -= iG2;
        }
    }

    private final void r(InterfaceC3650i interfaceC3650i, boolean z11) {
        if (interfaceC3650i.b()) {
            int iK = interfaceC3650i.k();
            InterfaceC3710x interfaceC3710x = this.cacheWindow;
            e density = interfaceC3650i.getDensity();
            o(interfaceC3650i, interfaceC3650i.c(), interfaceC3650i.h(), density != null ? interfaceC3710x.a(density, iK) : 0, interfaceC3650i.l(), interfaceC3650i.i(), 0.0f, z11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void s(int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.AbstractC3646h.s(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void u(final kotlin.InterfaceC3650i r4) {
        /*
            r3 = this;
            float r0 = r3.previousPassDelta
            float r0 = java.lang.Math.signum(r0)
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = -1
            if (r0 > 0) goto L15
            int r0 = r3.prefetchWindowEndExtraSpace
            if (r0 <= 0) goto L28
            int r0 = r3.prefetchWindowEndLine
            int r0 = r0 + 1
            goto L29
        L15:
            float r0 = r3.previousPassDelta
            float r0 = java.lang.Math.signum(r0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L28
            int r0 = r3.prefetchWindowStartExtraSpace
            if (r0 <= 0) goto L28
            int r0 = r3.prefetchWindowStartLine
            int r0 = r0 + (-1)
            goto L29
        L28:
            r0 = r2
        L29:
            if (r0 <= 0) goto L47
            int r1 = r4.f(r0)
            if (r1 == r2) goto L47
            int r1 = r4.f(r0)
            int r2 = r3.itemsCount
            if (r1 >= r2) goto L47
            f2.j0<java.util.List<x2.k1$b>> r1 = r3.prefetchWindowHandles
            x2.g r2 = new x2.g
            r2.<init>()
            java.util.List r4 = r4.m(r0, r2)
            r1.r(r0, r4)
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.AbstractC3646h.u(x2.i):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(AbstractC3646h abstractC3646h, InterfaceC3650i interfaceC3650i, int i11, int i12) {
        abstractC3646h.m(interfaceC3650i, i11, i12);
        return l30.j0.f45804a;
    }

    private final void w() {
        n6.a.a("prefetchWindowStartExtraSpace", this.prefetchWindowStartExtraSpace);
        n6.a.a("prefetchWindowEndExtraSpace", this.prefetchWindowEndExtraSpace);
        n6.a.a("prefetchWindowStartIndex", this.prefetchWindowStartLine);
        n6.a.a("prefetchWindowEndIndex", this.prefetchWindowEndLine);
    }

    private final C3654j x(int index, int size, Object key) {
        C3654j c3654jB = this.windowCache.b(index);
        if (c3654jB == null) {
            return new C3654j(C3654j.INSTANCE, size);
        }
        c3654jB.d(size);
        c3654jB.c(key);
        return c3654jB;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getPrefetchWindowEndLine() {
        return this.prefetchWindowEndLine;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getPrefetchWindowStartLine() {
        return this.prefetchWindowStartLine;
    }

    public final boolean k() {
        return (this.prefetchWindowStartLine == Integer.MAX_VALUE || this.prefetchWindowEndLine == Integer.MIN_VALUE) ? false : true;
    }

    public final void p(InterfaceC3650i interfaceC3650i, float f11) {
        w();
        e(interfaceC3650i, f11);
        f(interfaceC3650i, f11);
        this.previousPassDelta = f11;
        w();
    }

    public final void q(InterfaceC3650i interfaceC3650i) {
        if (!this.hasUpdatedVisibleItemsOnce && this.enableInitialPrefetch) {
            InterfaceC3710x interfaceC3710x = this.cacheWindow;
            e density = interfaceC3650i.getDensity();
            if ((density != null ? interfaceC3710x.a(density, interfaceC3650i.k()) : 0) != 0) {
                this.shouldRefillWindow = true;
            }
            this.hasUpdatedVisibleItemsOnce = true;
        }
        int i11 = this.previousPassItemCount;
        if (i11 != -1 && i11 != interfaceC3650i.g()) {
            l(interfaceC3650i);
        }
        this.itemsCount = interfaceC3650i.g();
        if (interfaceC3650i.b()) {
            int iE = interfaceC3650i.e();
            for (int i12 = 0; i12 < iE; i12++) {
                int iD = interfaceC3650i.d(i12);
                Object objO = interfaceC3650i.o(i12);
                int iJ = interfaceC3650i.j(i12);
                if (iD != -1) {
                    d(iD, objO, iJ);
                }
            }
            if (this.shouldRefillWindow) {
                r(interfaceC3650i, this.previousPassDelta <= 0.0f);
                this.shouldRefillWindow = false;
            }
        } else {
            t();
        }
        this.previousPassItemCount = interfaceC3650i.g();
    }

    public final void t() {
        this.prefetchWindowStartLine = Integer.MAX_VALUE;
        this.prefetchWindowEndLine = Integer.MIN_VALUE;
        this.prefetchWindowStartExtraSpace = 0;
        this.prefetchWindowEndExtraSpace = 0;
        this.shouldRefillWindow = false;
        this.windowCache.g();
        j0<List<C3660k1.b>> j0Var = this.prefetchWindowHandles;
        long[] jArr = j0Var.metadata;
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
                        int i15 = j0Var.keys[i14];
                        List list = (List) j0Var.values[i14];
                        int size = list.size();
                        for (int i16 = 0; i16 < size; i16++) {
                            ((C3660k1.b) list.get(i16)).cancel();
                        }
                        j0Var.p(i14);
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
}
