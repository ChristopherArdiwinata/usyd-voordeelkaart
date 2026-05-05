package v2;

import com.adyen.threeds2.R;
import kotlin.AbstractC3714y;
import kotlin.C3673n2;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyListIntervalContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ]\u0010\u0011\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00042\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00042\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0013\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J=\u0010\u0015\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0011\u0010$\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lv2/q;", "Lx2/y;", "Lv2/l;", "Lv2/r0;", "Lkotlin/Function1;", "Ll30/j0;", "content", "<init>", "(Lz30/l;)V", "", "count", "", "key", "contentType", "Lkotlin/Function2;", "Lv2/f;", "itemContent", "c", "(ILz30/l;Lz30/l;Lz30/r;)V", "d", "(Ljava/lang/Object;Ljava/lang/Object;Lz30/q;)V", "j", "(Ljava/lang/Object;Ljava/lang/Object;Lz30/r;)V", "Lx2/n2;", "a", "Lx2/n2;", "u", "()Lx2/n2;", "intervals", "Lf2/i0;", "b", "Lf2/i0;", "_headerIndexes", "Lf2/o;", "t", "()Lf2/o;", "headerIndexes", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q extends AbstractC3714y<l> implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C3673n2<l> intervals = new C3673n2<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private f2.i0 _headerIndexes;

    public q(z30.l<? super r0, l30.j0> lVar) {
        lVar.invoke(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(z30.q qVar, f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        if ((i12 & 6) == 0) {
            i12 |= interfaceC3901q.X(fVar) ? 4 : 2;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-857469575, i12, -1, "androidx.compose.foundation.lazy.LazyListIntervalContent.item.<anonymous> (LazyListIntervalContent.kt:56)");
            }
            qVar.invoke(fVar, interfaceC3901q, Integer.valueOf(i12 & 14));
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(z30.r rVar, int i11, f fVar, InterfaceC3901q interfaceC3901q, int i12) {
        if ((i12 & 6) == 0) {
            i12 |= interfaceC3901q.X(fVar) ? 4 : 2;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1588696110, i12, -1, "androidx.compose.foundation.lazy.LazyListIntervalContent.stickyHeader.<anonymous> (LazyListIntervalContent.kt:70)");
            }
            rVar.f(fVar, Integer.valueOf(i11), interfaceC3901q, Integer.valueOf(i12 & 14));
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    @Override // v2.r0
    public void c(int count, z30.l<? super Integer, ? extends Object> key, z30.l<? super Integer, ? extends Object> contentType, z30.r<? super f, ? super Integer, ? super InterfaceC3901q, ? super Integer, l30.j0> itemContent) {
        m().c(count, new l(key, contentType, itemContent));
    }

    @Override // v2.r0
    public void d(final Object key, final Object contentType, final z30.q<? super f, ? super InterfaceC3901q, ? super Integer, l30.j0> content) {
        m().c(1, new l(key != null ? new z30.l() { // from class: v2.m
            @Override // z30.l
            public final Object invoke(Object obj) {
                return q.v(key, ((Integer) obj).intValue());
            }
        } : null, new z30.l() { // from class: v2.n
            @Override // z30.l
            public final Object invoke(Object obj) {
                return q.w(contentType, ((Integer) obj).intValue());
            }
        }, h4.m.c(-857469575, true, new z30.r() { // from class: v2.o
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return q.x(content, (f) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        })));
    }

    @Override // v2.r0
    public void j(Object key, Object contentType, final z30.r<? super f, ? super Integer, ? super InterfaceC3901q, ? super Integer, l30.j0> content) {
        f2.i0 i0Var = this._headerIndexes;
        if (i0Var == null) {
            i0Var = new f2.i0(0, 1, null);
            this._headerIndexes = i0Var;
        }
        i0Var.k(m().getSize());
        final int size = m().getSize();
        d(key, contentType, h4.m.c(-1588696110, true, new z30.q() { // from class: v2.p
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return q.y(content, size, (f) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }));
    }

    public final f2.o t() {
        f2.i0 i0Var = this._headerIndexes;
        return i0Var != null ? i0Var : f2.p.a();
    }

    @Override // kotlin.AbstractC3714y
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public C3673n2<l> m() {
        return this.intervals;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object v(Object obj, int i11) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object w(Object obj, int i11) {
        return obj;
    }
}
