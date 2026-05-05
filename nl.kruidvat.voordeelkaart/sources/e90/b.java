package e90;

import com.adyen.threeds2.R;
import j90.r;
import j90.t;
import j90.v;
import j90.x;
import k90.d;
import kotlin.Metadata;
import l80.CheckoutAddedShippingInfoEvent;
import l80.i;
import l80.k;
import s90.f;
import s90.h;
import s90.j;
import s90.l;
import s90.n;
import s90.p;
import u80.FilterItemListEvent;
import u80.FilterItemListToggleEvent;
import u80.FilterItemSearchEvent;
import u80.SortItemListEvent;
import v80.g;
import w80.e;

/* JADX INFO: compiled from: FirebaseAnalyticsHandler.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lh80/a;", "event", "Lf90/a;", "b", "(Lh80/a;)Lf90/a;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    /* JADX INFO: Access modifiers changed from: private */
    public static final f90.a b(h80.a aVar) {
        if (aVar instanceof t80.b) {
            return d.a((t80.b) aVar);
        }
        if (aVar instanceof t80.a) {
            return k90.b.a((t80.a) aVar);
        }
        if (aVar instanceof p80.a) {
            return n90.b.a((p80.a) aVar);
        }
        if (aVar instanceof b90.a) {
            return y90.b.a((b90.a) aVar);
        }
        if (aVar instanceof y80.a) {
            return v90.b.a((y80.a) aVar);
        }
        if (aVar instanceof y80.b) {
            return v90.d.a((y80.b) aVar);
        }
        if (aVar instanceof r80.b) {
            return p90.c.a((r80.b) aVar);
        }
        if (aVar instanceof e) {
            return t90.d.a((e) aVar);
        }
        if (aVar instanceof w80.d) {
            return t90.b.a((w80.d) aVar);
        }
        if (aVar instanceof k80.a) {
            return i90.b.a((k80.a) aVar);
        }
        if (aVar instanceof v80.d) {
            return j.a((v80.d) aVar);
        }
        if (aVar instanceof v80.c) {
            return h.a((v80.c) aVar);
        }
        if (aVar instanceof g) {
            return p.a((g) aVar);
        }
        if (aVar instanceof v80.a) {
            return s90.d.a((v80.a) aVar);
        }
        if (aVar instanceof v80.e) {
            return l.a((v80.e) aVar);
        }
        if (aVar instanceof v80.b) {
            return f.a((v80.b) aVar);
        }
        if (aVar instanceof v80.f) {
            return n.a((v80.f) aVar);
        }
        if (aVar instanceof v80.h) {
            return s90.b.a((v80.h) aVar);
        }
        if (aVar instanceof SortItemListEvent) {
            return r90.h.a((SortItemListEvent) aVar);
        }
        if (aVar instanceof FilterItemListEvent) {
            return r90.b.a((FilterItemListEvent) aVar);
        }
        if (aVar instanceof FilterItemListToggleEvent) {
            return r90.d.a((FilterItemListToggleEvent) aVar);
        }
        if (aVar instanceof FilterItemSearchEvent) {
            return r90.f.a((FilterItemSearchEvent) aVar);
        }
        if (aVar instanceof l80.b) {
            return j90.d.a((l80.b) aVar);
        }
        if (aVar instanceof l80.e) {
            return j90.j.a((l80.e) aVar);
        }
        if (aVar instanceof CheckoutAddedShippingInfoEvent) {
            return j90.h.a((CheckoutAddedShippingInfoEvent) aVar);
        }
        if (aVar instanceof l80.c) {
            return j90.f.a((l80.c) aVar);
        }
        if (aVar instanceof i) {
            return r.a((i) aVar);
        }
        if (aVar instanceof l80.f) {
            return j90.l.a((l80.f) aVar);
        }
        if (aVar instanceof l80.a) {
            return j90.b.a((l80.a) aVar);
        }
        if (aVar instanceof l80.l) {
            return x.a((l80.l) aVar);
        }
        if (aVar instanceof l80.j) {
            return t.a((l80.j) aVar);
        }
        if (aVar instanceof k) {
            return v.a((k) aVar);
        }
        if (aVar instanceof l80.g) {
            return j90.n.a((l80.g) aVar);
        }
        if (aVar instanceof l80.h) {
            return j90.p.a((l80.h) aVar);
        }
        if (aVar instanceof s80.b) {
            return q90.d.a((s80.b) aVar);
        }
        if (aVar instanceof s80.f) {
            return q90.j.a((s80.f) aVar);
        }
        if (aVar instanceof s80.e) {
            return q90.h.a((s80.e) aVar);
        }
        if (aVar instanceof s80.a) {
            return q90.b.a((s80.a) aVar);
        }
        if (aVar instanceof s80.c) {
            return q90.f.a((s80.c) aVar);
        }
        if (aVar instanceof a90.a) {
            return x90.b.a((a90.a) aVar);
        }
        if (aVar instanceof a90.b) {
            return x90.d.a((a90.b) aVar);
        }
        if (aVar instanceof j80.a) {
            return h90.b.a((j80.a) aVar);
        }
        if (aVar instanceof x80.a) {
            return u90.b.a((x80.a) aVar);
        }
        if (aVar instanceof c90.e) {
            return z90.j.a((c90.e) aVar);
        }
        if (aVar instanceof c90.f) {
            return z90.l.a((c90.f) aVar);
        }
        if (aVar instanceof c90.c) {
            return z90.f.a((c90.c) aVar);
        }
        if (aVar instanceof c90.d) {
            return z90.h.a((c90.d) aVar);
        }
        if (aVar instanceof c90.b) {
            return z90.d.a((c90.b) aVar);
        }
        if (aVar instanceof c90.a) {
            return z90.b.a((c90.a) aVar);
        }
        if (aVar instanceof z80.a) {
            return w90.b.a((z80.a) aVar);
        }
        if (aVar instanceof z80.c) {
            return w90.d.a((z80.c) aVar);
        }
        if (aVar instanceof z80.e) {
            return w90.h.a((z80.e) aVar);
        }
        if (aVar instanceof z80.d) {
            return w90.f.a((z80.d) aVar);
        }
        if (aVar instanceof i80.g) {
            return g90.l.a((i80.g) aVar);
        }
        if (aVar instanceof i80.a) {
            return g90.b.a((i80.a) aVar);
        }
        if (aVar instanceof i80.d) {
            return g90.f.a((i80.d) aVar);
        }
        if (aVar instanceof i80.f) {
            return g90.j.a((i80.f) aVar);
        }
        if (aVar instanceof i80.i) {
            return g90.p.a((i80.i) aVar);
        }
        if (aVar instanceof i80.c) {
            return g90.r.a((i80.c) aVar);
        }
        if (aVar instanceof i80.b) {
            return g90.d.a((i80.b) aVar);
        }
        if (aVar instanceof i80.e) {
            return g90.h.a((i80.e) aVar);
        }
        if (aVar instanceof i80.h) {
            return g90.n.a((i80.h) aVar);
        }
        if (aVar instanceof q80.a) {
            return o90.b.a((q80.a) aVar);
        }
        if (aVar instanceof n80.a) {
            return l90.b.c((n80.a) aVar);
        }
        if (aVar instanceof n80.c) {
            return l90.f.a((n80.c) aVar);
        }
        if (aVar instanceof n80.b) {
            return l90.d.a((n80.b) aVar);
        }
        if (aVar instanceof o80.a) {
            return m90.b.a((o80.a) aVar);
        }
        if (aVar instanceof r80.a) {
            return p90.a.a((r80.a) aVar);
        }
        return null;
    }
}
