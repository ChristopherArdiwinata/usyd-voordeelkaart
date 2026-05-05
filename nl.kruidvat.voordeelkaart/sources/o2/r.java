package o2;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import l4.SnapshotStateList;
import v4.r1;

/* JADX INFO: compiled from: ContextMenuUi.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BO\b\u0000\u0012D\u0010\u000b\u001a@\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0011\u0010\u0012JU\u0010\u0018\u001a\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00052\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\n¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u0012RR\u0010\u000b\u001a@\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\n\u0012\u0004\u0012\u00020\t0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR&\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u00070\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lo2/r;", "", "Lkotlin/Function6;", "Lo4/m;", "", "", "Lo2/j;", "Lkotlin/Function1;", "Lv4/r1;", "Ll30/j0;", "Lkotlin/Function0;", "itemUi", "<init>", "(Lz30/v;)V", "colors", "c", "(Lo2/j;Lz3/q;I)V", "e", "()V", "label", "modifier", "enabled", "leadingIcon", "onClick", "f", "(Lz30/p;Lo4/m;ZLz30/q;Lz30/a;)V", "i", "a", "Lz30/v;", "Ll4/u;", "b", "Ll4/u;", "composables", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.v<o4.m, String, Boolean, ContextMenuColors, z30.q<? super r1, ? super InterfaceC3901q, ? super Integer, j0>, z30.a<j0>, InterfaceC3901q, Integer, j0> itemUi;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SnapshotStateList<z30.q<ContextMenuColors, InterfaceC3901q, Integer, j0>> composables = C3837g5.f();

    /* JADX WARN: Multi-variable type inference failed */
    public r(z30.v<? super o4.m, ? super String, ? super Boolean, ? super ContextMenuColors, ? super z30.q<? super r1, ? super InterfaceC3901q, ? super Integer, j0>, ? super z30.a<j0>, ? super InterfaceC3901q, ? super Integer, j0> vVar) {
        this.itemUi = vVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d(r rVar, ContextMenuColors contextMenuColors, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        rVar.c(contextMenuColors, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void g(r rVar, z30.p pVar, o4.m mVar, boolean z11, z30.q qVar, z30.a aVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            mVar = o4.m.INSTANCE;
        }
        o4.m mVar2 = mVar;
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        boolean z12 = z11;
        if ((i11 & 8) != 0) {
            qVar = null;
        }
        rVar.f(pVar, mVar2, z12, qVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(z30.p pVar, r rVar, o4.m mVar, boolean z11, z30.q qVar, z30.a aVar, ContextMenuColors contextMenuColors, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(contextMenuColors) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1789283891, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuScope.item.<anonymous> (ContextMenuUi.kt:297)");
            }
            String str = (String) pVar.invoke(interfaceC3901q, 0);
            if (x60.r.q0(str)) {
                s2.e.c("Label must not be blank");
            }
            rVar.itemUi.g(mVar, str, Boolean.valueOf(z11), contextMenuColors, qVar, aVar, interfaceC3901q, Integer.valueOf((i12 << 9) & 7168));
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final void c(final ContextMenuColors contextMenuColors, InterfaceC3901q interfaceC3901q, final int i11) {
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-798501095);
        int i12 = (i11 & 6) == 0 ? (interfaceC3901qJ.X(contextMenuColors) ? 4 : 2) | i11 : i11;
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.X(this) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-798501095, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuScope.Content (ContextMenuUi.kt:255)");
            }
            SnapshotStateList<z30.q<ContextMenuColors, InterfaceC3901q, Integer, j0>> snapshotStateList = this.composables;
            int size = snapshotStateList.size();
            for (int i13 = 0; i13 < size; i13++) {
                snapshotStateList.get(i13).invoke(contextMenuColors, interfaceC3901qJ, Integer.valueOf(i12 & 14));
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: o2.q
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return r.d(this.f55487a, contextMenuColors, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void e() {
        this.composables.clear();
    }

    public final void f(final z30.p<? super InterfaceC3901q, ? super Integer, String> label, final o4.m modifier, final boolean enabled, final z30.q<? super r1, ? super InterfaceC3901q, ? super Integer, j0> leadingIcon, final z30.a<j0> onClick) {
        this.composables.add(h4.m.c(-1789283891, true, new z30.q() { // from class: o2.p
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return r.h(label, this, modifier, enabled, leadingIcon, onClick, (ContextMenuColors) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }));
    }

    public final void i() {
        this.composables.add(c.f55435a.c());
    }
}
