package h3;

import android.content.Context;
import android.os.Build;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import f3.TextContextMenuData;
import f3.TextContextMenuItem;
import f3.TextContextMenuRemoteActionItem;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3905q3;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import t2.x3;
import v4.r1;
import v4.s1;

/* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a!\u0010\u001a\u001a\u00020\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 ²\u0006\f\u0010\u0013\u001a\u00020\u00128\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "content", "z", "(Lo4/m;Lz30/p;Lz3/q;I)V", "Lj3/c;", m20.a.f49006c, "(Lz3/q;I)Lj3/c;", "Lf3/g;", "session", "Lj3/j;", "dataProvider", "Ll5/a0;", "anchorLayoutCoordinates", "t", "(Lf3/g;Lj3/j;Lz30/a;Lz3/q;I)V", "Lf3/c;", "data", "l", "(Lf3/g;Lf3/c;Lz3/q;I)V", "", "resId", "Lv4/r1;", "tint", "q", "(IJLz3/q;I)V", "Landroidx/compose/ui/window/v;", "a", "Landroidx/compose/ui/window/v;", "DefaultPopupProperties", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final androidx.compose.ui.window.v f34169a = new androidx.compose.ui.window.v(true, false, false, false, 14, (DefaultConstructorMarker) null);

    /* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.q<r1, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f3.b f34170a;

        a(f3.b bVar) {
            this.f34170a = bVar;
        }

        public final void a(long j11, InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 6) == 0) {
                i11 |= interfaceC3901q.e(j11) ? 4 : 2;
            }
            if (!interfaceC3901q.q((i11 & 19) != 18, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1930700965, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:150)");
            }
            j0.q(((TextContextMenuItem) this.f34170a).getLeadingIcon(), j11, interfaceC3901q, (i11 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ l30.j0 invoke(r1 r1Var, InterfaceC3901q interfaceC3901q, Integer num) {
            a(r1Var.getValue(), interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.a<TextContextMenuData> {
        b(Object obj) {
            super(0, obj, j3.j.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final TextContextMenuData invoke() {
            return ((j3.j) this.receiver).u0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(o4.m mVar, z30.p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        z(mVar, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    public static final j3.c D(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1197778906, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.defaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:98)");
        }
        j3.c cVarM = j3.i.m(x.f34234a.d(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return cVarM;
    }

    private static final void l(final f3.g gVar, final TextContextMenuData textContextMenuData, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        final Context context;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1904307118);
        if ((i11 & 6) == 0) {
            i12 = ((i11 & 8) == 0 ? interfaceC3901qJ.X(gVar) : interfaceC3901qJ.G(gVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(textContextMenuData) ? 32 : 16;
        }
        boolean z11 = false;
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1904307118, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:133)");
            }
            if (Build.VERSION.SDK_INT >= 28) {
                interfaceC3901qJ.Y(-1009482584);
                context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(-1009433480);
                interfaceC3901qJ.R();
                context = null;
            }
            boolean zG = interfaceC3901qJ.G(textContextMenuData);
            if ((i12 & 14) == 4 || ((i12 & 8) != 0 && interfaceC3901qJ.G(gVar))) {
                z11 = true;
            }
            boolean zG2 = zG | z11 | interfaceC3901qJ.G(context);
            Object objE = interfaceC3901qJ.E();
            if (zG2 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: h3.e0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return j0.m(textContextMenuData, context, gVar, (o2.r) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o2.d0.k(null, null, (z30.l) objE, interfaceC3901qJ, 0, 3);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: h3.f0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j0.p(gVar, textContextMenuData, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(TextContextMenuData textContextMenuData, Context context, final f3.g gVar, o2.r rVar) {
        o2.r rVar2;
        List<f3.b> listB = textContextMenuData.b();
        int size = listB.size();
        int i11 = 0;
        while (i11 < size) {
            final f3.b bVar = listB.get(i11);
            if (bVar instanceof TextContextMenuItem) {
                rVar2 = rVar;
                o2.r.g(rVar2, new z30.p() { // from class: h3.g0
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return j0.n(bVar, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }, null, false, ((TextContextMenuItem) bVar).getLeadingIcon() == 0 ? null : h4.m.c(-1930700965, true, new a(bVar)), new z30.a() { // from class: h3.h0
                    @Override // z30.a
                    public final Object invoke() {
                        return j0.o(bVar, gVar);
                    }
                }, 6, null);
            } else {
                rVar2 = rVar;
                if (bVar instanceof TextContextMenuRemoteActionItem) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        e1.f34144a.q(rVar2, context, (TextContextMenuRemoteActionItem) bVar);
                    }
                } else if (bVar instanceof f3.f) {
                    rVar2.i();
                }
            }
            i11++;
            rVar = rVar2;
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String n(f3.b bVar, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(666084174);
        if (C3804c0.m()) {
            C3804c0.q(666084174, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:145)");
        }
        String label = ((TextContextMenuItem) bVar).getLabel();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return label;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(f3.b bVar, f3.g gVar) {
        ((TextContextMenuItem) bVar).d().invoke(gVar);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(f3.g gVar, TextContextMenuData textContextMenuData, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        l(gVar, textContextMenuData, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(final int i11, final long j11, InterfaceC3901q interfaceC3901q, final int i12) {
        int i13;
        InterfaceC3878m4 interfaceC3878m4M;
        z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1240244237);
        if ((i12 & 6) == 0) {
            i13 = (interfaceC3901qJ.d(i11) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= interfaceC3901qJ.e(j11) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1240244237, i13, -1, "androidx.compose.foundation.text.contextmenu.internal.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:166)");
            }
            Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            boolean zX = ((i13 & 14) == 4) | interfaceC3901qJ.X(context);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = Integer.valueOf(context.obtainStyledAttributes(new int[]{i11}).getResourceId(0, -1));
                interfaceC3901qJ.w(objE);
            }
            int iIntValue = ((Number) objE).intValue();
            if (iIntValue == -1) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M != null) {
                    pVar = new z30.p() { // from class: h3.i0
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return j0.r(i11, j11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    };
                    interfaceC3878m4M.a(pVar);
                }
                return;
            }
            z4.c cVarC = s5.d.c(iIntValue, interfaceC3901qJ, 0);
            boolean z11 = (i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32;
            Object objE2 = interfaceC3901qJ.E();
            if (z11 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = j11 == 16 ? null : s1.Companion.b(s1.INSTANCE, j11, 0, 2, null);
                interfaceC3901qJ.w(objE2);
            }
            t2.s.b(s4.r.b(x3.r(o4.m.INSTANCE, o2.s.f55492a.g()), cVarC, false, null, InterfaceC2414l.INSTANCE.e(), 0.0f, (s1) objE2, 22, null), interfaceC3901qJ, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            pVar = new z30.p() { // from class: h3.z
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j0.s(i11, j11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            };
            interfaceC3878m4M.a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(int i11, long j11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        q(i11, j11, interfaceC3901q, C3905q3.a(i12 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(int i11, long j11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        q(i11, j11, interfaceC3901q, C3905q3.a(i12 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(final f3.g gVar, final j3.j jVar, final z30.a<? extends InterfaceC2371a0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-2040393164);
        if ((i11 & 6) == 0) {
            i12 = ((i11 & 8) == 0 ? interfaceC3901qJ.X(gVar) : interfaceC3901qJ.G(gVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= (i11 & 64) == 0 ? interfaceC3901qJ.X(jVar) : interfaceC3901qJ.G(jVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(aVar) ? 256 : 128;
        }
        boolean z11 = false;
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2040393164, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.OpenContextMenu (DefaultTextContextMenuDropdownProvider.android.kt:109)");
            }
            boolean z12 = (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32 || ((i12 & 64) != 0 && interfaceC3901qJ.X(jVar));
            Object objE = interfaceC3901qJ.E();
            if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l0(new o2.n(new z30.a() { // from class: h3.a0
                    @Override // z30.a
                    public final Object invoke() {
                        return j0.u(jVar, aVar);
                    }
                }, (z30.p) null, 2, (DefaultConstructorMarker) null));
                interfaceC3901qJ.w(objE);
            }
            l0 l0Var = (l0) objE;
            if ((i12 & 14) == 4 || ((i12 & 8) != 0 && interfaceC3901qJ.G(gVar))) {
                z11 = true;
            }
            Object objE2 = interfaceC3901qJ.E();
            if (z11 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: h3.b0
                    @Override // z30.a
                    public final Object invoke() {
                        return j0.v(gVar);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            androidx.compose.ui.window.c.a(l0Var, (z30.a) objE2, f34169a, h4.m.e(1315155414, true, new z30.p() { // from class: h3.c0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j0.w(jVar, gVar, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 3456, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: h3.d0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j0.y(gVar, jVar, aVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l6.o u(j3.j jVar, z30.a aVar) {
        return l6.o.c(l6.p.d(jVar.y1((InterfaceC2371a0) aVar.invoke())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(f3.g gVar) {
        gVar.close();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(j3.j jVar, f3.g gVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1315155414, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.OpenContextMenu.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:124)");
            }
            boolean zX = interfaceC3901q.X(jVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = C3837g5.e(new b(jVar));
                interfaceC3901q.w(objE);
            }
            l(gVar, x((InterfaceC3928t5) objE), interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    private static final TextContextMenuData x(InterfaceC3928t5<TextContextMenuData> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(f3.g gVar, j3.j jVar, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        t(gVar, jVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    public static final void z(o4.m mVar, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        final o4.m mVar2;
        final z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1392105195);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1392105195, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:85)");
            }
            mVar2 = mVar;
            pVar2 = pVar;
            j3.i.f(mVar2, j3.n.e(), x.f34234a.e(), pVar2, interfaceC3901qJ, (i12 & 14) | 432 | ((i12 << 6) & 7168));
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            mVar2 = mVar;
            pVar2 = pVar;
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: h3.y
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j0.A(mVar2, pVar2, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
