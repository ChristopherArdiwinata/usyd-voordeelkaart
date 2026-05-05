package bb0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import ee0.l0;
import kotlin.C3185w5;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.j;
import t2.q3;
import t2.t3;
import t2.u3;
import v4.r1;
import x5.TextStyle;

/* JADX INFO: compiled from: BabyClubEditorOptions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aE\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0001¢\u0006\u0004\b\t\u0010\n\u001a=\u0010\u0013\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016²\u0006\u000e\u0010\u0015\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "isEditable", "isOnlyChild", "Lkotlin/Function0;", "Ll30/j0;", "onDelete", "onEdit", "g", "(Lo4/m;ZZLz30/a;Lz30/a;Lz3/q;II)V", "Lz4/c;", "icon", "", "text", "Lv4/r1;", "color", "isEnabled", "onClick", "n", "(Lz4/c;Ljava/lang/String;JZLz30/a;Lz3/q;I)V", "showDeleteDialog", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e0 {
    public static final void g(o4.m mVar, final boolean z11, final boolean z12, final z30.a<l30.j0> onDelete, final z30.a<l30.j0> onEdit, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        InterfaceC3901q interfaceC3901q2;
        char c11;
        int i14;
        boolean z13;
        String strB;
        kotlin.jvm.internal.s.i(onDelete, "onDelete");
        kotlin.jvm.internal.s.i(onEdit, "onEdit");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(40698506);
        int i15 = i12 & 1;
        if (i15 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.b(z11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.b(z12) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onDelete) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onEdit) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            o4.m mVar4 = i15 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(40698506, i13, -1, "nl.kruidvat.customer.app.ui.babyclub.edit.BabyClubEditorOptions (BabyClubEditorOptions.kt:37)");
            }
            float f11 = 16;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f11));
            o4.m mVarR = e3.r(e3.p(mVar4, l6.i.j(f11), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, l6.i.j(f11), 7, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarR);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            if (z11) {
                interfaceC3901q2 = interfaceC3901qJ;
                c11 = 2048;
                i14 = 6;
                z13 = false;
                interfaceC3901q2.Y(737516194);
            } else {
                interfaceC3901qJ.Y(739275165);
                c11 = 2048;
                z13 = false;
                i14 = 6;
                C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_editor_warning, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
                interfaceC3901q2 = interfaceC3901qJ;
            }
            interfaceC3901q2.R();
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_edit, interfaceC3901q2, i14);
            String strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_edit, interfaceC3901q2, i14);
            long jU0 = ce0.a.u0();
            int i16 = z4.c.f91912g;
            int i17 = (i13 << 6) & 7168;
            int i18 = i13;
            interfaceC3901qJ = interfaceC3901q2;
            o4.m mVar5 = mVar4;
            n(cVarC, strB2, jU0, z11, onEdit, interfaceC3901qJ, i16 | 384 | i17 | (i13 & 57344));
            z4.c cVarC2 = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_delete, interfaceC3901qJ, 6);
            String strB3 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_delete, interfaceC3901qJ, 6);
            long jS0 = ce0.a.s0();
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion2.a()) {
                objE2 = new z30.a() { // from class: bb0.y
                    @Override // z30.a
                    public final Object invoke() {
                        return e0.j(interfaceC3848i2);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            n(cVarC2, strB3, jS0, z11, (z30.a) objE2, interfaceC3901qJ, i16 | 24960 | i17);
            if (h(interfaceC3848i2)) {
                interfaceC3901qJ.Y(740352601);
                String strB4 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_delete_title, interfaceC3901qJ, 6);
                if (z12) {
                    interfaceC3901qJ.Y(740500192);
                    strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_delete_only_child_subtitle, interfaceC3901qJ, 6);
                    interfaceC3901qJ.R();
                } else {
                    interfaceC3901qJ.Y(740634763);
                    strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.account_personal_detail_baby_club_delete_subtitle, interfaceC3901qJ, 6);
                    interfaceC3901qJ.R();
                }
                String strB5 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_delete_confirm, interfaceC3901qJ, 6);
                long jS02 = ce0.a.s0();
                String strB6 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.baby_club_delete_cancel, interfaceC3901qJ, 6);
                Object objE3 = interfaceC3901qJ.E();
                if (objE3 == companion2.a()) {
                    objE3 = new z30.a() { // from class: bb0.z
                        @Override // z30.a
                        public final Object invoke() {
                            return e0.k(interfaceC3848i2);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                z30.a aVar = (z30.a) objE3;
                boolean z14 = (i18 & 7168) != 2048 ? z13 : true;
                Object objE4 = interfaceC3901qJ.E();
                if (z14 || objE4 == companion2.a()) {
                    objE4 = new z30.a() { // from class: bb0.a0
                        @Override // z30.a
                        public final Object invoke() {
                            return e0.l(onDelete, interfaceC3848i2);
                        }
                    };
                    interfaceC3901qJ.w(objE4);
                }
                C3185w5.h(null, strB4, strB, strB5, strB6, 0L, 0L, jS02, 0L, 0L, aVar, (z30.a) objE4, interfaceC3901qJ, 12582912, 6, 865);
            } else {
                interfaceC3901qJ.Y(737516194);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: bb0.b0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e0.m(mVar3, z11, z12, onDelete, onEdit, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean h(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void i(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(InterfaceC3848i2 interfaceC3848i2) {
        i(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(InterfaceC3848i2 interfaceC3848i2) {
        i(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        aVar.invoke();
        i(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(o4.m mVar, boolean z11, boolean z12, z30.a aVar, z30.a aVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(mVar, z11, z12, aVar, aVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final void n(final z4.c cVar, final String str, final long j11, final boolean z11, final z30.a<l30.j0> aVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(814704823);
        if ((i11 & 6) == 0) {
            i12 = ((i11 & 8) == 0 ? interfaceC3901qJ.X(cVar) : interfaceC3901qJ.G(cVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.e(j11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.b(z11) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(aVar) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i12 & 9363) != 9362, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(814704823, i12, -1, "nl.kruidvat.customer.app.ui.babyclub.edit.ChildEditorItem (BabyClubEditorOptions.kt:103)");
            }
            j.f fVarR = t2.j.f70622a.r(l6.i.j(16));
            e.c cVarI = o4.e.INSTANCE.i();
            m.Companion companion = o4.m.INSTANCE;
            boolean z12 = (i12 & 57344) == 16384;
            Object objE = interfaceC3901qJ.E();
            if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: bb0.c0
                    @Override // z30.a
                    public final Object invoke() {
                        return e0.o(aVar);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarL = l0.l(companion, (z30.a) objE);
            if (!z11) {
                mVarL = null;
            }
            if (mVarL == null) {
                mVarL = companion;
            }
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR, cVarI, interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarL);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            u3 u3Var = u3.f70811a;
            int i13 = i12;
            C3559x2.e(cVar, null, null, z11 ? j11 : r1.n(j11, 0.5f, 0.0f, 0.0f, 0.0f, 14, null), interfaceC3901qJ, z4.c.f91912g | 48 | (i12 & 14), 4);
            interfaceC3901q2 = interfaceC3901qJ;
            long jG = l6.x.g(16);
            long jG2 = l6.x.g(20);
            C3423nc.o(str, t3.e(u3Var, companion, 1.0f, false, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(z11 ? j11 : r1.n(j11, 0.5f, 0.0f, 0.0f, 0.0f, 14, null), jG, new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, (i13 >> 3) & 14, 0, 131068);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: bb0.d0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e0.p(cVar, str, j11, z11, aVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(z4.c cVar, String str, long j11, boolean z11, z30.a aVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        n(cVar, str, j11, z11, aVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
